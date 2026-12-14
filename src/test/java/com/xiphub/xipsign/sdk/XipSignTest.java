package com.xiphub.xipsign.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.xiphub.xipsign.sdk.model.ApiErrorObject;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFromTemplate;
import com.xiphub.xipsign.sdk.model.CreateSigningSession;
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
import org.junit.jupiter.api.Test;

/**
 * The client: it starts only with a key a header can carry, naming the call it was given to; calls
 * https addresses and this machine's alone, and sends the key only there; names itself and the
 * version it is made from; prints no key; follows no redirect; stops a call at its time; reads a
 * refusal in the API's words and keeps nothing of any other answer; and refuses an id that would
 * name another path before anything is sent.
 */
class XipSignTest {

  private static final String KEY = "xipsign_key_test_" + "a".repeat(32);
  private static final String ID = "01JF8Q4ZK3M7T2V9W5X1YH0RAB";
  private static final String ENVELOPE =
      "{\"id\":\"" + ID + "\",\"title\":\"Closing agreement, 12 Alder Court\"}";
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
                      id, "template-1", new CreateEnvelopeFromTemplate()));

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

    clientOf(standIn)
        .getEnvelope(ID, Map.of("Authorization", "Bearer another", "Xip-Version", "2025-01-01"));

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
  void aCallWaitsAsLongAsTheDefaultUnlessToldAnotherTime() throws ApiException {
    StandIn usual = StandIn.answering(200, ENVELOPE);
    StandIn shorter = StandIn.answering(200, ENVELOPE);

    clientOf(usual).getEnvelope(ID);
    XipSign.builder(KEY).timeout(Duration.ofSeconds(5)).httpClient(shorter).build().getEnvelope(ID);

    assertEquals(Optional.of(Defaults.TIMEOUT), usual.requests.get(0).timeout());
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
  void anAnswerThatIsNoRefusalLeavesNothingButItsStatus() {
    String unreadable = unreadable();
    for (int status : new int[] {301, 307, 400, 401, 404, 429, 500, 502, 503}) {
      for (String body :
          new String[] {
            "",
            "null",
            "[]",
            "{}",
            "<html>signature=example</html>",
            "{\"message\":\"signature=example\"}",
            "{\"error\":{\"code\":\"signature=example\"}}",
            REFUSAL.replace("\"message\":\"stand-in\"", "\"message\":1"),
            REFUSAL + " signature=example"
          }) {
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
}
