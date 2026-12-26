package com.xiphub.xipsign.sdk;

import static java.util.Map.entry;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import com.xiphub.xipsign.sdk.model.ApiErrorObject;
import com.xiphub.xipsign.sdk.model.ConvertDocument;
import com.xiphub.xipsign.sdk.model.CreateDraft;
import com.xiphub.xipsign.sdk.model.CreateEnvelope;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFromTemplate;
import com.xiphub.xipsign.sdk.model.CreateSigningSession;
import com.xiphub.xipsign.sdk.model.CreateWebhook;
import com.xiphub.xipsign.sdk.model.SearchEnvelopes;
import com.xiphub.xipsign.sdk.model.SignSigningRequest;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.ProxySelector;
import java.net.URI;
import java.net.URLDecoder;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

/**
 * The client: it starts only with a key a header can carry, naming the call it was given to; calls
 * https addresses and this machine's alone, and sends the key only there; calls this machine over
 * http through no proxy, the one the JVM gives every client among them, and https through the
 * client's own; names itself and the version it is made from; prints no key; follows no redirect;
 * stops a call at its time, one whose answer keeps coming among them, closing its connection, and
 * an interrupted one as an interrupt; reads a refusal in the API's words, with its headers, and
 * keeps nothing of any other answer, two objects, a look-alike or one that leaves out a member or
 * holds a null where the document takes none among them, nor reads one as a refusal itself;
 * refuses an id that would name another path, and an Authorization a call is given, in any case of
 * its name, before anything is sent; and sends every other header a call is given.
 */
class XipSignTest {

  private static final String KEY = "xipsign_key_test_" + "a".repeat(32);
  private static final String ID = "01JF8Q4ZK3M7T2V9W5X1YH0RAB";
  private static final String AT = "2026-12-10T21:12:16.000Z";

  // An envelope as the API answers one, with each member its schema requires: no seal tried or
  // made, and no document or recipient.
  private static final String ENVELOPE =
      "{\"id\":\"" + ID + "\",\"title\":\"Closing agreement, 12 Alder Court\","
          + "\"status\":\"sent\",\"seal_failure\":null,\"sealed_copy\":null,"
          + "\"routing\":\"in_order\",\"created_at\":\"" + AT + "\",\"expires_at\":\"" + AT + "\","
          + "\"documents\":[],\"recipients\":[]}";
  private static final String REFUSAL =
      "{\"error\":{\"code\":\"unauthorized\",\"message\":\"stand-in\","
          + "\"request_id\":\"" + ID + "\"}}";

  // A call of an operation that takes an id, with the id given.
  private interface Call {
    void make(XipSign client, String id) throws Exception;
  }

  private static final Map<String, Call> CALLS_WITH_AN_ID =
      Map.of(
          "getEnvelope", (client, id) -> client.getEnvelope(id),
          "getSealedCopy", (client, id) -> client.getSealedCopy(id),
          "voidEnvelope", (client, id) -> client.voidEnvelope(id, "void-1"),
          "createSigningSession",
              (client, id) ->
                  client.createSigningSession(id, "session-1", new CreateSigningSession()),
          "createEnvelopeFromTemplate",
              (client, id) ->
                  client.createEnvelopeFromTemplate(
                      id, "template-1", new CreateEnvelopeFromTemplate()),
          "getSigningRequest", (client, id) -> client.getSigningRequest(id),
          "signSigningRequest",
              (client, id) -> client.signSigningRequest(id, "sign-1", new SignSigningRequest()),
          "deleteWebhook", (client, id) -> client.deleteWebhook(id));

  // A call of each operation, given a map of headers of its own.
  private interface CallWithHeaders {
    void make(XipSign client, Map<String, String> headers) throws Exception;
  }

  private static final Map<String, CallWithHeaders> CALLS_WITH_HEADERS =
      Map.ofEntries(
          entry(
              "convertDocument",
              (client, headers) -> client.convertDocument(new ConvertDocument(), headers)),
          entry(
              "createDraft",
              (client, headers) -> client.createDraft("draft-1", new CreateDraft(), headers)),
          entry(
              "createEnvelope",
              (client, headers) ->
                  client.createEnvelope("envelope-1", new CreateEnvelope(), headers)),
          entry(
              "createEnvelopeFromTemplate",
              (client, headers) ->
                  client.createEnvelopeFromTemplate(
                      ID, "template-1", new CreateEnvelopeFromTemplate(), headers)),
          entry(
              "createSigningSession",
              (client, headers) ->
                  client.createSigningSession(
                      ID, "session-1", new CreateSigningSession(), headers)),
          entry("getEnvelope", (client, headers) -> client.getEnvelope(ID, headers)),
          entry("getSealedCopy", (client, headers) -> client.getSealedCopy(ID, headers)),
          entry(
              "listEnvelopes",
              (client, headers) -> client.listEnvelopes(null, null, null, null, headers)),
          entry(
              "searchEnvelopes",
              (client, headers) -> client.searchEnvelopes(new SearchEnvelopes(), headers)),
          entry("voidEnvelope", (client, headers) -> client.voidEnvelope(ID, "void-1", headers)),
          entry("getConnection", (client, headers) -> client.getConnection(headers)),
          entry(
              "listSigningRequests",
              (client, headers) -> client.listSigningRequests(null, null, null, headers)),
          entry("getSigningRequest", (client, headers) -> client.getSigningRequest(ID, headers)),
          entry(
              "signSigningRequest",
              (client, headers) ->
                  client.signSigningRequest(ID, "sign-1", new SignSigningRequest(), headers)),
          entry(
              "createWebhook",
              (client, headers) ->
                  client.createWebhook("webhook-1", new CreateWebhook(), headers)),
          entry("deleteWebhook", (client, headers) -> client.deleteWebhook(ID, headers)));

  private static XipSign clientOf(StandIn standIn) {
    return XipSign.builder(KEY).httpClient(standIn).build();
  }

  // What a call throws where its answer can't be read, so that each such answer is held to it
  // without repeating its words.
  private static String unreadable() {
    return assertThrows(
            ApiException.class,
            () -> clientOf(StandIn.answering(200, "<html></html>")).getEnvelope(ID))
        .getMessage();
  }

  // A server on this machine's loopback address that answers each request by handler, on daemon
  // threads of its own, so that a handler still writing holds nothing up.
  private static HttpServer serving(HttpHandler handler) throws IOException {
    HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
    server.createContext("/", handler);
    server.setExecutor(
        Executors.newCachedThreadPool(
            run -> {
              Thread thread = new Thread(run, "stand-in server");
              thread.setDaemon(true);
              return thread;
            }));
    server.start();
    return server;
  }

  // Answers each request with the envelope, keeping the Authorization it carried.
  private static HttpHandler answeringTheEnvelope(List<String> authorizations) {
    return exchange -> {
      authorizations.add(String.valueOf(exchange.getRequestHeaders().getFirst("Authorization")));
      byte[] body = ENVELOPE.getBytes(StandardCharsets.UTF_8);
      exchange.getResponseHeaders().set("Content-Type", "application/json");
      exchange.sendResponseHeaders(200, body.length);
      try (OutputStream out = exchange.getResponseBody()) {
        out.write(body);
      }
    };
  }

  @Test
  void refusesToStartWithoutAKeyARequestCanCarryAndNamesTheCallItWasGivenTo() {
    for (String key :
        new String[] {null, "", "  ", "example-key\n", "example key", "example-kéy"}) {
      IllegalArgumentException made =
          assertThrows(IllegalArgumentException.class, () -> new XipSign(key));
      IllegalArgumentException built =
          assertThrows(IllegalArgumentException.class, () -> XipSign.builder(key));

      assertEquals(Messages.apiKeyMissing("new XipSign(apiKey)"), made.getMessage());
      assertEquals(Messages.apiKeyMissing("XipSign.builder(apiKey)"), built.getMessage());
      assertFalse(made.getMessage().contains("example"), key);
      assertFalse(built.getMessage().contains("example"), key);
    }
  }

  @Test
  void refusesABaseUrlThatIsNotHttps() {
    for (String url :
        new String[] {
          "http://api.xipsign.com",
          "ftp://api.xipsign.com",
          "http://localhost.example.com",
          "http://127.0.0.1.example.com",
          "https:api.xipsign.com",
          "api.xipsign.com",
          "not an address"
        }) {
      IllegalArgumentException refused =
          assertThrows(
              IllegalArgumentException.class, () -> XipSign.builder(KEY).baseUrl(url), url);

      assertEquals(Messages.NOT_HTTPS, refused.getMessage(), url);
    }
  }

  @Test
  void callsTheApisOwnAddressUnlessGivenAnotherAndSendsTheKeyThere() throws ApiException {
    Map<String, String> expected =
        Map.of(
            "https://api.example.com/", "https://api.example.com/envelopes/" + ID,
            "http://localhost:8080", "http://localhost:8080/envelopes/" + ID,
            "http://127.0.0.1:3000", "http://127.0.0.1:3000/envelopes/" + ID,
            "http://[::1]:3000", "http://[::1]:3000/envelopes/" + ID);
    StandIn usual = StandIn.answering(200, ENVELOPE);

    clientOf(usual).getEnvelope(ID);

    assertEquals("https://api.xipsign.com/envelopes/" + ID, usual.requests.get(0).uri().toString());
    for (Map.Entry<String, String> each : expected.entrySet()) {
      StandIn other = StandIn.answering(200, ENVELOPE);
      XipSign.builder(KEY).baseUrl(each.getKey()).httpClient(other).build().getEnvelope(ID);

      HttpRequest sent = other.requests.get(0);
      assertEquals(each.getValue(), sent.uri().toString());
      assertEquals(List.of("Bearer " + KEY), sent.headers().allValues("Authorization"));
    }
  }

  @Test
  void eachRequestCarriesTheKeyTheVersionAndTheSdksName() throws ApiException {
    StandIn standIn = StandIn.answering(200, ENVELOPE);

    clientOf(standIn).getEnvelope(ID, Map.of("Xip-Version", "2025-01-01"));

    HttpHeaders sent = standIn.requests.get(0).headers();
    assertEquals(List.of("Bearer " + KEY), sent.allValues("Authorization"));
    assertEquals(List.of(XipSign.API_VERSION), sent.allValues("Xip-Version"));
    assertEquals(List.of("xipsign-java/" + Configuration.VERSION), sent.allValues("User-Agent"));
  }

  @Test
  void theKeyGoesNowhereButTheApi() {
    String api = "https://api.xipsign.com";
    Map<String, Optional<String>> expected =
        Map.of(
            api + "/envelopes/" + ID, Optional.of("Bearer " + KEY),
            "http://api.xipsign.com/envelopes", Optional.empty(),
            "https://api.xipsign.com.example.com/envelopes", Optional.empty(),
            "https://api.xipsign.com:8443/envelopes", Optional.empty(),
            "https://example.com/envelopes", Optional.empty());

    expected.forEach(
        (address, authorization) -> {
          HttpRequest.Builder request = HttpRequest.newBuilder(URI.create(address));
          XipSign.signing(api, sent -> sent.setHeader("Authorization", "Bearer " + KEY))
              .accept(request);

          assertEquals(authorization, request.build().headers().firstValue("Authorization"));
        });
  }

  @Test
  void followsNoRedirectWhateverTheHttpClientGivenSays() {
    StandIn standIn = StandIn.answering(200, ENVELOPE);
    standIn.followRedirects(HttpClient.Redirect.ALWAYS);

    clientOf(standIn);

    assertEquals(HttpClient.Redirect.NEVER, standIn.redirect);
  }

  @Test
  void anHttpAddressIsCalledThroughNoProxyAndAnHttpsOneThroughTheClientsOwn() {
    ProxySelector given =
        ProxySelector.of(InetSocketAddress.createUnresolved("proxy.example.com", 3128));
    for (String url :
        new String[] {
          "http://localhost:8080",
          "http://127.0.0.1:3000",
          "http://[::1]:3000",
          "HTTP://localhost:8080"
        }) {
      StandIn standIn = StandIn.answering(200, ENVELOPE);
      standIn.proxy(given);

      XipSign.builder(KEY).baseUrl(url).httpClient(standIn).build();

      assertSame(HttpClient.Builder.NO_PROXY, standIn.proxy, url);
    }
    StandIn kept = StandIn.answering(200, ENVELOPE);
    kept.proxy(given);
    StandIn unset = StandIn.answering(200, ENVELOPE);

    XipSign.builder(KEY).baseUrl("https://api.example.com").httpClient(kept).build();
    XipSign.builder(KEY).httpClient(unset).build();

    assertSame(given, kept.proxy);
    assertNull(unset.proxy);
  }

  // The JDK's client takes the JVM's default proxy selector where its builder names none, and a
  // host app can set that default for every client in its JVM.
  @Test
  void aProxyTheJvmGivesEveryClientGetsNothingFromAnHttpAddress() throws Exception {
    List<String> atTheApi = new CopyOnWriteArrayList<>();
    List<String> atTheProxy = new CopyOnWriteArrayList<>();
    HttpServer api = serving(answeringTheEnvelope(atTheApi));
    HttpServer proxy = serving(answeringTheEnvelope(atTheProxy));
    ProxySelector before = ProxySelector.getDefault();
    try {
      ProxySelector.setDefault(ProxySelector.of(proxy.getAddress()));
      XipSign client =
          XipSign.builder(KEY)
              .baseUrl("http://127.0.0.1:" + api.getAddress().getPort())
              .timeout(Duration.ofSeconds(10))
              .build();

      client.getEnvelope(ID);

      assertEquals(List.of("Bearer " + KEY), atTheApi);
      assertEquals(List.of(), atTheProxy);
    } finally {
      ProxySelector.setDefault(before);
      api.stop(0);
      proxy.stop(0);
    }
  }

  // The API may take 115 seconds to answer a request whose file it turns into a PDF, and the
  // default wait is longer.
  @Test
  void aCallWaitsAsLongAsTheDefaultUnlessToldAnotherTime() throws ApiException {
    StandIn usual = StandIn.answering(200, ENVELOPE);
    StandIn shorter = StandIn.answering(200, ENVELOPE);

    clientOf(usual).getEnvelope(ID);
    XipSign.builder(KEY).timeout(Duration.ofSeconds(5)).httpClient(shorter).build().getEnvelope(ID);

    assertEquals(Optional.of(Duration.ofSeconds(120)), usual.requests.get(0).timeout());
    assertEquals(Optional.of(Duration.ofSeconds(5)), shorter.requests.get(0).timeout());
  }

  @Test
  void aCallWhoseAnswerNeverEndsStopsAtItsTime() {
    XipSign client =
        XipSign.builder(KEY)
            .timeout(Duration.ofMillis(50))
            .httpClient(StandIn.neverFinishing())
            .build();

    ApiException thrown = assertThrows(ApiException.class, () -> client.getEnvelope(ID));

    assertInstanceOf(HttpTimeoutException.class, thrown.getCause());
  }

  // The JDK's own request timeout ends once the answer's headers are in, on Java 11 and 21: a
  // server that sends them and then keeps sending the body is cut off at the call's time all the
  // same, and its connection is closed then, so that its writes soon fail, where on Java 11 the JDK
  // would read the answer on to its end, half a minute here.
  @Test
  void aCallWhoseAnswerKeepsComingStopsAtItsTimeAndClosesItsConnection() throws Exception {
    CountDownLatch closed = new CountDownLatch(1);
    HttpServer server =
        serving(
            exchange -> {
              exchange.getResponseHeaders().set("Content-Type", "application/json");
              exchange.sendResponseHeaders(200, 0);
              try (OutputStream out = exchange.getResponseBody()) {
                out.write("{\"title\":\"".getBytes(StandardCharsets.UTF_8));
                for (int sent = 0; sent < 3_000; sent++) {
                  out.write('a');
                  out.flush();
                  Thread.sleep(10);
                }
              } catch (IOException gone) {
                // The client closed the connection.
                closed.countDown();
              } catch (InterruptedException stopped) {
                Thread.currentThread().interrupt();
              }
            });
    try {
      XipSign client =
          XipSign.builder(KEY)
              .baseUrl("http://127.0.0.1:" + server.getAddress().getPort())
              .timeout(Duration.ofMillis(500))
              .build();
      long start = System.nanoTime();

      ApiException thrown = assertThrows(ApiException.class, () -> client.getEnvelope(ID));

      Duration took = Duration.ofNanos(System.nanoTime() - start);
      assertInstanceOf(HttpTimeoutException.class, thrown.getCause());
      assertTrue(took.compareTo(Duration.ofSeconds(10)) < 0, took.toString());
      assertTrue(
          closed.await(5, TimeUnit.SECONDS),
          "The server could still write 5 seconds after the call's time.");
    } finally {
      server.stop(0);
    }
  }

  @Test
  void anInterruptedCallStopsAsAnInterruptAndNotAsATimeout() {
    XipSign client =
        XipSign.builder(KEY)
            .timeout(Duration.ofSeconds(30))
            .httpClient(StandIn.neverFinishing())
            .build();
    Thread.currentThread().interrupt();
    try {
      ApiException thrown = assertThrows(ApiException.class, () -> client.getEnvelope(ID));

      assertInstanceOf(InterruptedException.class, thrown.getCause());
      assertTrue(Thread.currentThread().isInterrupted());
    } finally {
      Thread.interrupted();
    }
  }

  @Test
  void printingTheClientShowsNoKey() {
    assertFalse(new XipSign(KEY).toString().contains(KEY));
    assertFalse(XipSign.builder(KEY).toString().contains(KEY));
  }

  @Test
  void aRefusalIsReadInTheApisWords() {
    StandIn standIn = StandIn.answering(401, REFUSAL);

    ApiException thrown =
        assertThrows(ApiException.class, () -> clientOf(standIn).getEnvelope(ID));

    ApiErrorObject error = XipSign.refusal(thrown).orElseThrow().getError();
    assertEquals(401, thrown.getCode());
    assertEquals("unauthorized", error.getCode());
    assertEquals(ID, error.getRequestId());
    assertTrue(thrown.getMessage().startsWith("getEnvelope "), thrown.getMessage());
    assertTrue(thrown.getMessage().endsWith("401"), thrown.getMessage());
  }

  @Test
  void aRefusalKeepsTheHeadersItCameWithRetryAfterAmongThem() {
    for (int status : new int[] {429, 503}) {
      StandIn standIn = StandIn.answering(status, REFUSAL).with("Retry-After", "30");

      ApiException thrown =
          assertThrows(ApiException.class, () -> clientOf(standIn).getEnvelope(ID));

      assertEquals(status, thrown.getCode());
      assertEquals(Optional.of("30"), thrown.getResponseHeaders().firstValue("Retry-After"));
      assertTrue(XipSign.refusal(thrown).isPresent());
    }
  }

  @Test
  void anAnswerThatIsNoRefusalLeavesNothingButItsStatus() {
    String unreadable = unreadable();
    String[] bodies = {
      "",
      "null",
      "[]",
      "{}",
      "<html>signature=example</html>",
      "{\"message\":\"signature=example\"}",
      "{\"error\":{\"code\":\"signature=example\"}}",
      "{\"error\":null}",
      REFUSAL.replace(",\"request_id\":\"" + ID + "\"", ""),
      REFUSAL.replace("\"message\":\"stand-in\"", "\"message\":null"),
      REFUSAL.replace("\"message\":\"stand-in\"", "\"message\":1"),
      "{\"error\":{\"code\":1,\"message\":true,\"request_id\":5}}",
      REFUSAL.replace("}}", ",\"valid_versions\":null}}"),
      REFUSAL.replace("}}", ",\"valid_versions\":[null]}}"),
      REFUSAL.replace("}}", ",\"valid_versions\":[1]}}"),
      REFUSAL.replace("}}", ",\"valid_versions\":\"signature=example\"}}"),
      REFUSAL + " signature=example",
      REFUSAL + "," + REFUSAL,
      REFUSAL + REFUSAL,
      "[" + REFUSAL + "]"
    };
    for (String body : bodies) {
      assertEquals(
          Optional.empty(), XipSign.refusal(new ApiException(400, "refused", null, body)), body);
    }
    for (int status : new int[] {301, 307, 400, 401, 404, 429, 500, 502, 503}) {
      for (String body : bodies) {
        StandIn standIn =
            StandIn.answering(status, body)
                .with("Location", "https://files.example.com/a?signature=example");

        ApiException thrown =
            assertThrows(ApiException.class, () -> clientOf(standIn).getEnvelope(ID));

        assertEquals(unreadable, thrown.getMessage(), body);
        assertEquals(status, thrown.getCode(), body);
        assertEquals(null, thrown.getResponseBody(), body);
        assertEquals(null, thrown.getResponseHeaders(), body);
        assertEquals(null, thrown.getCause(), body);
        assertEquals(Optional.empty(), XipSign.refusal(thrown), body);
      }
    }
  }

  @Test
  void aCallRefusesAnIdThatWouldNameAnotherPathAndSendsNothing() {
    for (Map.Entry<String, Call> each : CALLS_WITH_AN_ID.entrySet()) {
      Set<String> said = new TreeSet<>();
      for (String id : new String[] {null, "", ".", ".."}) {
        StandIn standIn = StandIn.answering(200, ENVELOPE);

        IllegalArgumentException refused =
            assertThrows(
                IllegalArgumentException.class,
                () -> each.getValue().make(clientOf(standIn), id),
                each.getKey() + " " + id);

        assertEquals(List.of(), standIn.requests, each.getKey() + " " + id);
        assertTrue(refused.getMessage().startsWith(each.getKey() + " "), refused.getMessage());
        said.add(refused.getMessage());
      }
      assertEquals(1, said.size(), each.getKey());
    }
  }

  @Test
  void anyOtherIdIsSentAsOneSegmentOfThePath() throws ApiException {
    for (String id : new String[] {"...", "a/..", "%2E", " ", ID}) {
      StandIn standIn = StandIn.answering(200, ENVELOPE);

      clientOf(standIn).getEnvelope(id);

      String path = standIn.requests.get(0).uri().getRawPath();
      assertTrue(path.startsWith("/envelopes/"), path);
      String segment = path.substring("/envelopes/".length());
      assertFalse(segment.contains("/"), path);
      assertEquals(id, URLDecoder.decode(segment, StandardCharsets.UTF_8), path);
    }
  }

  @Test
  void aCallRefusesAnAuthorizationOfItsOwnAndSendsNothing() {
    String another = "xipsign_key_live_" + "b".repeat(32);
    Set<String> said = new TreeSet<>();
    for (Map.Entry<String, CallWithHeaders> each : CALLS_WITH_HEADERS.entrySet()) {
      for (String name : new String[] {"Authorization", "authorization", "AUTHORIZATION"}) {
        // The key alone, the key as a value the JDK won't set, and the key beside a header the
        // JDK won't set: the JDK's own refusal would quote the value.
        for (Map<String, String> headers :
            List.of(
                Map.of(name, "Bearer " + another),
                Map.of(name, "Bearer " + another + "\r\n", "X-Example", "kept"),
                Map.of(name, "Bearer " + another, "X-Example", "kept\r\n"))) {
          StandIn standIn = StandIn.answering(200, ENVELOPE);
          String what = each.getKey() + " " + headers.keySet();

          IllegalArgumentException refused =
              assertThrows(
                  IllegalArgumentException.class,
                  () -> each.getValue().make(clientOf(standIn), headers),
                  what);

          assertEquals(List.of(), standIn.requests, what);
          assertNull(refused.getCause(), what);
          assertFalse(refused.toString().contains(KEY), what);
          assertFalse(refused.toString().contains(another), what);
          said.add(refused.getMessage());
        }
      }
    }
    assertEquals(1, said.size(), said.toString());
    assertTrue(said.iterator().next().contains("XipSign.builder(apiKey)"), said.toString());
  }

  @Test
  void aCallSendsEveryOtherHeaderItIsGivenUnderTheClientsKey() {
    Map<String, String> headers = Map.of("X-Example", "kept", "X-Another", "also kept");
    for (Map.Entry<String, CallWithHeaders> each : CALLS_WITH_HEADERS.entrySet()) {
      StandIn standIn = StandIn.answering(400, REFUSAL);

      assertThrows(
          ApiException.class,
          () -> each.getValue().make(clientOf(standIn), headers),
          each.getKey());

      HttpHeaders sent = standIn.requests.get(0).headers();
      assertEquals(List.of("kept"), sent.allValues("X-Example"), each.getKey());
      assertEquals(List.of("also kept"), sent.allValues("X-Another"), each.getKey());
      assertEquals(List.of("Bearer " + KEY), sent.allValues("Authorization"), each.getKey());
    }
  }
}
