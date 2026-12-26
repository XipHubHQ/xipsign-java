package com.xiphub.xipsign.sdk;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.xiphub.xipsign.sdk.api.XipSignApi;
import com.xiphub.xipsign.sdk.model.ApiError;
import com.xiphub.xipsign.sdk.model.WebhookEvent;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Calls XipSign's API. The client takes one credential, your API key or the access token of an app
 * a person connected to their organization, which the calls for connected apps take. Each request
 * to the API carries it as {@code Authorization}, and {@code Xip-Version} with the version of the
 * document. A call that makes something takes the caller's {@code Idempotency-Key}; the client
 * makes up none. Unless the builder is told another time, a call waits up to 120 seconds.
 *
 * <pre>{@code
 * XipSign client = new XipSign(System.getenv("XIPSIGN_KEY"));
 * }</pre>
 */
public final class XipSign extends XipSignApi {

  /** The version of XipSign's API this SDK was made for. */
  public static final String API_VERSION = ApiVersion.API_VERSION;

  /**
   * A client that calls https://api.xipsign.com, where a call waits up to 120 seconds.
   *
   * @param apiKey your API key, or a connected app's access token
   * @throws IllegalArgumentException when no key a request can carry is given
   */
  public XipSign(String apiKey) {
    this(new Builder(bearing(apiKey, "new XipSign(apiKey)")).configured());
  }

  private XipSign(ApiClient configured) {
    super(configured);
  }

  /**
   * Starts a client that needs more than your API key or access token.
   *
   * @param apiKey your API key, or a connected app's access token
   * @return a builder whose {@link Builder#build()} makes the client
   * @throws IllegalArgumentException when no key a request can carry is given
   */
  public static Builder builder(String apiKey) {
    return new Builder(bearing(apiKey, "XipSign.builder(apiKey)"));
  }

  /**
   * Reads what the API said when it refused a call: its code, message and details.
   *
   * @param error what a call threw
   * @return the refusal, or empty where the error is not one
   */
  public static Optional<ApiError> refusal(ApiException error) {
    String body = error.getResponseBody();
    if (body == null) {
      return Optional.empty();
    }
    try {
      return Optional.ofNullable(
          ApiClient.createDefaultObjectMapper().readValue(body, ApiError.class));
    } catch (JsonProcessingException e) {
      return Optional.empty();
    }
  }

  /**
   * Answers the event a webhook carries, once its signature is XipSign's under one of your secrets
   * and its {@code webhook-timestamp} is no further from now than five minutes, Standard Webhooks'
   * tolerance. Take each event once: XipSign sends one that isn't taken again, with the same
   * {@code webhook-id}.
   *
   * @param body the request's body as it came: a body read as JSON and written again isn't the one
   *     XipSign signed
   * @param headers the request's headers, their names in any case
   * @param secrets the webhook's signing secret, {@code whsec_} and the rest, or each of them while
   *     you hold two
   * @return the event the webhook carries
   * @throws WebhookVerificationException where the request isn't one XipSign signed with your
   *     secret, or its time is too far from now
   */
  public static WebhookEvent verifyWebhook(
      byte[] body, Map<String, List<String>> headers, String... secrets)
      throws WebhookVerificationException {
    return Webhooks.verifyAt(Instant.now(), body, headers, Defaults.WEBHOOK_TOLERANCE, secrets);
  }

  /**
   * Answers the event a webhook carries, as the other {@code verifyWebhook} does, with how far the
   * request's {@code webhook-timestamp} may be from now, either way, in place of five minutes.
   *
   * @param body the request's body as it came: a body read as JSON and written again isn't the one
   *     XipSign signed
   * @param headers the request's headers, their names in any case
   * @param tolerance how far the request's {@code webhook-timestamp} may be from now, either way,
   *     in whole seconds: 0 or more
   * @param secrets the webhook's signing secret, {@code whsec_} and the rest, or each of them while
   *     you hold two
   * @return the event the webhook carries
   * @throws WebhookVerificationException where the request isn't one XipSign signed with your
   *     secret, or its time is too far from now
   */
  public static WebhookEvent verifyWebhook(
      byte[] body, Map<String, List<String>> headers, Duration tolerance, String... secrets)
      throws WebhookVerificationException {
    return Webhooks.verifyAt(Instant.now(), body, headers, tolerance, secrets);
  }

  // The one place the API key or access token is kept: inside the function that puts it on a
  // request. No field is declared for it. call is how it was given, which the refusal names.
  private static Consumer<HttpRequest.Builder> bearing(String apiKey, String call) {
    // A key is printable ASCII with no space, whole: the JDK's own refusal of a header would quote
    // the value, the key with it.
    if (apiKey == null || apiKey.isEmpty() || !apiKey.chars().allMatch(c -> c >= '!' && c <= '~')) {
      throw new IllegalArgumentException(Messages.apiKeyMissing(call));
    }
    return request -> request.setHeader("Authorization", "Bearer " + apiKey);
  }

  // What each request gets as it leaves: the SDK's name and the version, and the key only where it
  // goes to the API.
  static Consumer<HttpRequest.Builder> signing(String origin, Consumer<HttpRequest.Builder> sign) {
    return request -> {
      request.setHeader("User-Agent", "xipsign-java/" + Configuration.VERSION);
      request.setHeader("Xip-Version", API_VERSION);
      URI to = request.copy().build().uri();
      if (origin.equals(to.getScheme() + "://" + to.getRawAuthority())) {
        sign.accept(request);
      }
    };
  }

  // Where a client calls, one slash at its end gone: https, or http on this machine, by its name or
  // a loopback address written out, so that no name is looked up.
  private static URI address(String baseUrl) {
    URI uri;
    try {
      uri = new URI(baseUrl.endsWith("/") ? baseUrl.substring(0, baseUrl.length() - 1) : baseUrl);
    } catch (URISyntaxException e) {
      throw new IllegalArgumentException(Messages.NOT_HTTPS);
    }
    String host = uri.getHost();
    if (host == null) {
      throw new IllegalArgumentException(Messages.NOT_HTTPS);
    }
    boolean local =
        host.equals("localhost")
            || host.equals("[::1]")
            || host.matches("127(\\.[0-9]{1,3}){3}");
    if (!"https".equalsIgnoreCase(uri.getScheme())
        && !(local && "http".equalsIgnoreCase(uri.getScheme()))) {
      throw new IllegalArgumentException(Messages.NOT_HTTPS);
    }
    return uri;
  }

  /** What a client takes beside your API key or access token. */
  public static final class Builder {

    private final Consumer<HttpRequest.Builder> sign;
    private URI baseUrl = URI.create(ApiVersion.ORIGIN);
    private HttpClient.Builder httpClient = HttpClient.newBuilder();
    private Duration timeout = Defaults.TIMEOUT;

    private Builder(Consumer<HttpRequest.Builder> sign) {
      this.sign = sign;
    }

    /**
     * Names where the API answers: https://api.xipsign.com unless you name another. Your key is
     * sent to that address alone, over https, or over http on this machine.
     *
     * @param baseUrl where the API answers
     * @return this builder
     * @throws IllegalArgumentException where the address is neither https nor http on this machine
     */
    public Builder baseUrl(String baseUrl) {
      this.baseUrl = address(Objects.requireNonNull(baseUrl, "baseUrl"));
      return this;
    }

    /**
     * Sends each call with an HTTP client of your own making. It is set to follow no redirect, and
     * to use no proxy where the base URL is http.
     *
     * @param httpClient the builder of your HTTP client
     * @return this builder
     */
    public Builder httpClient(HttpClient.Builder httpClient) {
      this.httpClient = Objects.requireNonNull(httpClient, "httpClient");
      return this;
    }

    /**
     * Sets how long a call waits for its answer: 120 seconds unless you say.
     *
     * @param timeout the longest wait
     * @return this builder
     */
    public Builder timeout(Duration timeout) {
      this.timeout = Objects.requireNonNull(timeout, "timeout");
      return this;
    }

    /**
     * Makes the client.
     *
     * @return the client
     */
    public XipSign build() {
      return new XipSign(configured());
    }

    private ApiClient configured() {
      httpClient.followRedirects(HttpClient.Redirect.NEVER);
      // Over http, a proxy would read the key as written: a call over http goes straight to this
      // machine, whatever proxy the HTTP client given or the JVM's default selector names, which
      // the JDK's client takes where its builder names none. Over https, the key crosses a proxy
      // sealed by TLS, and the client keeps the proxy it has.
      if ("http".equalsIgnoreCase(baseUrl.getScheme())) {
        httpClient.proxy(HttpClient.Builder.NO_PROXY);
      }
      ApiClient client =
          new ApiClient(httpClient, ApiClient.createDefaultObjectMapper(), baseUrl.toString());
      int port = baseUrl.getPort();
      String origin =
          baseUrl.getScheme() + "://" + baseUrl.getHost() + (port == -1 ? "" : ":" + port);
      client.setRequestInterceptor(signing(origin, sign));
      client.setReadTimeout(timeout);
      return client;
    }
  }
}
