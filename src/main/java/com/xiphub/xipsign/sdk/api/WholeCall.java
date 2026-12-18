package com.xiphub.xipsign.sdk.api;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Flow;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Sends a call and holds the whole of it, the answer's body too, to the call's time. Java's own
 * request timeout ends once the answer's headers are in, on Java 11 and 21, so an answer that
 * stalls or keeps coming after them would be waited for without end. Where the time runs out, or
 * the calling thread is interrupted, the call stops reading the answer: on Java 11, cancelling the
 * call alone leaves the JDK reading on, so the subscription to the answer's body is cancelled too,
 * which closes the connection.
 */
final class WholeCall {

  private WholeCall() {}

  // The answer with its body read, within the time the request was given. A request given none
  // waits without a limit, as Java's own send does.
  static HttpResponse<InputStream> send(HttpClient client, HttpRequest request)
      throws IOException, InterruptedException {
    Optional<Duration> time = request.timeout();
    Body body = new Body();
    CompletableFuture<HttpResponse<InputStream>> sent = client.sendAsync(request, body);
    try {
      return time.isPresent() ? sent.get(time.get().toMillis(), TimeUnit.MILLISECONDS) : sent.get();
    } catch (TimeoutException late) {
      body.stop();
      sent.cancel(true);
      throw new HttpTimeoutException("request timed out");
    } catch (InterruptedException interrupted) {
      body.stop();
      sent.cancel(true);
      throw interrupted;
    } catch (ExecutionException failed) {
      Throwable why = failed.getCause();
      if (why instanceof IOException) {
        throw (IOException) why;
      }
      throw new IOException(why.getMessage(), why);
    }
  }

  // An answer's body, read whole into memory and given as a stream, until stop: then the JDK's
  // subscription to it is cancelled, at once or as soon as the JDK makes it, which closes the
  // connection.
  private static final class Body implements HttpResponse.BodyHandler<InputStream> {

    private static final Object STOPPED = new Object();

    // The subscription to the body, once the JDK makes it, and STOPPED once stop is called.
    private final AtomicReference<Object> held = new AtomicReference<>();

    @Override
    public HttpResponse.BodySubscriber<InputStream> apply(HttpResponse.ResponseInfo head) {
      HttpResponse.BodySubscriber<InputStream> whole =
          HttpResponse.BodySubscribers.mapping(
              HttpResponse.BodySubscribers.ofByteArray(), ByteArrayInputStream::new);
      return new HttpResponse.BodySubscriber<InputStream>() {
        @Override
        public CompletionStage<InputStream> getBody() {
          return whole.getBody();
        }

        @Override
        public void onSubscribe(Flow.Subscription subscription) {
          whole.onSubscribe(subscription);
          if (held.getAndUpdate(was -> was == STOPPED ? STOPPED : subscription) == STOPPED) {
            subscription.cancel();
          }
        }

        @Override
        public void onNext(List<ByteBuffer> item) {
          whole.onNext(item);
        }

        @Override
        public void onError(Throwable throwable) {
          whole.onError(throwable);
        }

        @Override
        public void onComplete() {
          whole.onComplete();
        }
      };
    }

    // Stops reading the body: the subscription to it is cancelled now where the JDK has made it,
    // and as soon as it makes it where it hasn't.
    void stop() {
      Object was = held.getAndSet(STOPPED);
      if (was instanceof Flow.Subscription) {
        ((Flow.Subscription) was).cancel();
      }
    }
  }
}
