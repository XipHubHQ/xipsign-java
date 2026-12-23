package com.xiphub.xipsign.sdk;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.xiphub.xipsign.sdk.WebhookVerificationException.Reason;
import com.xiphub.xipsign.sdk.model.WebhookEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.junit.jupiter.api.Test;

/**
 * The webhook check: each case of testdata/webhooks.json, which XipSign's other SDKs read as they
 * are, is taken or refused for its reason, with the request's header names as written and with
 * capitals; a refusal says one thing and quotes nothing of the request; verifyWebhook reads now and
 * the tolerance it is given; what is given as nothing is refused for its reason; and a signed event
 * with a member of another JSON type than the document's, a member left out, a null where the
 * document takes none, or two events, is refused as a body that can't be read, while one with null
 * where the document takes null is taken. An event names the recipient whose turn it tells of, and
 * none where it tells of no one's, and one with a role or a status added later is taken.
 */
class WebhooksTest {

  private static final ObjectMapper JSON = new ObjectMapper();

  private static List<JsonNode> cases() throws IOException {
    List<JsonNode> cases = new ArrayList<>();
    JSON.readTree(Path.of("testdata", "webhooks.json").toFile()).path("cases").forEach(cases::add);
    assertFalse(cases.isEmpty(), "testdata/webhooks.json holds no case");
    return cases;
  }

  // A case's headers twice: by their names as written, and with each word of a name a capital's,
  // as a server may hand them.
  private static List<Map<String, List<String>>> headersOf(JsonNode test) {
    Map<String, List<String>> written = new LinkedHashMap<>();
    Map<String, List<String>> capitals = new LinkedHashMap<>();
    test.path("headers")
        .fields()
        .forEachRemaining(
            header -> {
              List<String> value = List.of(header.getValue().asText());
              written.put(header.getKey(), value);
              capitals.put(capitalized(header.getKey()), value);
            });
    return List.of(written, capitals);
  }

  private static String capitalized(String name) {
    StringBuilder out = new StringBuilder(name.length());
    boolean start = true;
    for (char c : name.toCharArray()) {
      out.append(start ? Character.toUpperCase(c) : c);
      start = c == '-';
    }
    return out.toString();
  }

  private static String[] secretsOf(JsonNode test) {
    List<String> secrets = new ArrayList<>();
    test.path("secrets").forEach(secret -> secrets.add(secret.asText()));
    return secrets.toArray(new String[0]);
  }

  private static WebhookEvent verify(JsonNode test, Map<String, List<String>> headers)
      throws WebhookVerificationException {
    Duration tolerance =
        test.has("tolerance_seconds")
            ? Duration.ofSeconds(test.path("tolerance_seconds").asLong())
            : Defaults.WEBHOOK_TOLERANCE;
    return Webhooks.verifyAt(
        Instant.ofEpochSecond(test.path("now").asLong()),
        test.path("body").asText().getBytes(StandardCharsets.UTF_8),
        headers,
        tolerance,
        secretsOf(test));
  }

  // A request's headers for body, signed under key as XipSign signs one, at the instant given.
  private static Map<String, List<String>> signedAt(Instant at, byte[] key, byte[] body)
      throws Exception {
    String id = "msg_stand-in";
    String timestamp = Long.toString(at.getEpochSecond());
    Mac mac = Mac.getInstance("HmacSHA256");
    mac.init(new SecretKeySpec(key, "HmacSHA256"));
    mac.update((id + "." + timestamp + ".").getBytes(StandardCharsets.UTF_8));
    mac.update(body);
    String signature = "v1," + Base64.getEncoder().encodeToString(mac.doFinal());
    return Map.of(
        "webhook-id", List.of(id),
        "webhook-timestamp", List.of(timestamp),
        "webhook-signature", List.of(signature));
  }

  // The body of the first case the check takes, an event as XipSign sends one.
  private static byte[] takenBody() throws IOException {
    for (JsonNode test : cases()) {
      if (test.has("event")) {
        return test.path("body").asText().getBytes(StandardCharsets.UTF_8);
      }
    }
    throw new AssertionError("testdata/webhooks.json holds no case the check takes");
  }

  private static byte[] key() {
    return "k".repeat(32).getBytes(StandardCharsets.US_ASCII);
  }

  private static String secret() {
    return "whsec_" + Base64.getEncoder().encodeToString(key());
  }

  // The event verifyWebhook hands back for a body signed now.
  static WebhookEvent taken(String body) throws Exception {
    byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
    return XipSign.verifyWebhook(bytes, signedAt(Instant.now(), key(), bytes), secret());
  }

  @Test
  void eachCaseIsTakenOrRefusedForItsReason() throws IOException {
    for (JsonNode test : cases()) {
      String name = test.path("name").asText();
      for (Map<String, List<String>> headers : headersOf(test)) {
        if (test.has("event")) {
          WebhookEvent event = assertDoesNotThrow(() -> verify(test, headers), name);

          assertEquals(test.path("event").path("id").asText(), event.getId(), name);
          assertEquals(test.path("event").path("type").asText(), event.getType(), name);
        } else {
          WebhookVerificationException refused =
              assertThrows(WebhookVerificationException.class, () -> verify(test, headers), name);

          assertEquals(
              Reason.valueOf(test.path("reason").asText().toUpperCase(Locale.ROOT)),
              refused.getReason(),
              name);
        }
      }
    }
  }

  @Test
  void aRefusalSaysOneThingAndQuotesNothingOfTheRequest() throws IOException {
    Set<String> said = new TreeSet<>();
    for (JsonNode test : cases()) {
      if (test.has("event")) {
        continue;
      }
      String name = test.path("name").asText();
      WebhookVerificationException refused =
          assertThrows(
              WebhookVerificationException.class,
              () -> verify(test, headersOf(test).get(0)),
              name);

      said.add(refused.getMessage());
      assertNull(refused.getCause(), name);
      List<String> quoted = new ArrayList<>(List.of(secretsOf(test)));
      quoted.add(test.path("body").asText());
      test.path("headers").forEach(value -> quoted.add(value.asText()));
      for (String value : quoted) {
        if (value.length() > 3) {
          assertFalse(refused.getMessage().contains(value), name + ": quotes " + value);
        }
      }
    }
    assertEquals(Set.of(Messages.WEBHOOK_UNVERIFIED), said);
  }

  @Test
  void verifyWebhookTakesARequestSignedNowAndNotOneSignedAnHourAgo() throws Exception {
    byte[] body = takenBody();
    Map<String, List<String>> now = signedAt(Instant.now(), key(), body);
    Map<String, List<String>> anHourAgo =
        signedAt(Instant.now().minus(Duration.ofHours(1)), key(), body);

    assertNotNull(XipSign.verifyWebhook(body, now, secret()));
    assertEquals(
        Reason.TIMESTAMP_OUTSIDE_TOLERANCE,
        assertThrows(
                WebhookVerificationException.class,
                () -> XipSign.verifyWebhook(body, anHourAgo, secret()))
            .getReason());
  }

  @Test
  void verifyWebhookTakesTheToleranceGiven() throws Exception {
    byte[] body = takenBody();
    Map<String, List<String>> headers =
        signedAt(Instant.now().minus(Duration.ofMinutes(10)), key(), body);

    assertEquals(
        Reason.TIMESTAMP_OUTSIDE_TOLERANCE,
        assertThrows(
                WebhookVerificationException.class,
                () -> XipSign.verifyWebhook(body, headers, secret()))
            .getReason());
    assertNotNull(XipSign.verifyWebhook(body, headers, Duration.ofMinutes(15), secret()));
    for (Duration tolerance : new Duration[] {Duration.ofSeconds(-1), null}) {
      assertEquals(
          Reason.TOLERANCE_INVALID,
          assertThrows(
                  WebhookVerificationException.class,
                  () -> XipSign.verifyWebhook(body, headers, tolerance, secret()))
              .getReason());
    }
  }

  @Test
  void signaturesGivenAsSeveralValuesOfTheHeaderAreEachRead() throws Exception {
    byte[] body = takenBody();
    Map<String, List<String>> signed = signedAt(Instant.now(), key(), body);
    Map<String, List<String>> headers = new LinkedHashMap<>(signed);
    String other = "v1," + Base64.getEncoder().encodeToString(new byte[32]);
    headers.put(
        "webhook-signature", List.of(other, signed.get("webhook-signature").get(0)));

    assertNotNull(XipSign.verifyWebhook(body, headers, secret()));
  }

  @Test
  void whatIsGivenAsNothingIsRefusedForItsReason() throws Exception {
    byte[] body = takenBody();
    Map<String, List<String>> headers = signedAt(Instant.now(), key(), body);
    Map<String, List<String>> ofNoBody = signedAt(Instant.now(), key(), new byte[0]);

    assertEquals(
        Reason.SECRET_INVALID,
        assertThrows(
                WebhookVerificationException.class,
                () -> XipSign.verifyWebhook(body, headers, (String[]) null))
            .getReason());
    assertEquals(
        Reason.SECRET_INVALID,
        assertThrows(
                WebhookVerificationException.class,
                () -> XipSign.verifyWebhook(body, headers, (String) null))
            .getReason());
    assertEquals(
        Reason.HEADERS_MISSING,
        assertThrows(
                WebhookVerificationException.class,
                () -> XipSign.verifyWebhook(body, null, secret()))
            .getReason());
    assertEquals(
        Reason.BODY_INVALID,
        assertThrows(
                WebhookVerificationException.class,
                () -> XipSign.verifyWebhook(null, ofNoBody, secret()))
            .getReason());
  }

  @Test
  void aSignedEventOfAnotherTypeOrTwoEventsIsRefusedAsABodyThatCantBeRead() throws Exception {
    String taken = new String(takenBody(), StandardCharsets.UTF_8);
    for (String body :
        new String[] {
          taken.replace("\"size_bytes\":214310", "\"size_bytes\":\"214310\""),
          taken.replace("\"type\":\"envelope.completed\"", "\"type\":1"),
          taken.replace(
              "\"created_at\":\"2026-12-10T21:12:16.000Z\"", "\"created_at\":1765400000"),
          taken + "," + taken
        }) {
      byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
      Map<String, List<String>> headers = signedAt(Instant.now(), key(), bytes);

      WebhookVerificationException refused =
          assertThrows(
              WebhookVerificationException.class,
              () -> XipSign.verifyWebhook(bytes, headers, secret()),
              body);

      assertFalse(body.equals(taken), body);
      assertEquals(Reason.BODY_INVALID, refused.getReason(), body);
    }
  }

  // Jackson, as it comes, reads a member left out as null, and takes null for any member and any
  // item of a list. The event the check takes holds each member of its schema and of its
  // envelope's, each one the document requires; the document takes null in the envelope's
  // seal_failure and sealed_copy and in a recipient's host_email, signed_at, approved_at,
  // declined_at, decline_reason, handed_off_at and handed_off_to, and in no other member and no
  // item of a list. So a signed event with a member left out, null in any other member or a null
  // item is refused as a body that can't be read, and one with null in those nine is taken.
  @Test
  void aSignedEventMissingAMemberOrHoldingANullWhereTheDocumentTakesNoneIsRefused()
      throws Exception {
    String taken = new String(takenBody(), StandardCharsets.UTF_8);
    Set<String> nullable =
        Set.of(
            "seal_failure",
            "sealed_copy",
            "host_email",
            "signed_at",
            "approved_at",
            "declined_at",
            "decline_reason",
            "handed_off_at",
            "handed_off_to");
    List<String> refusedBodies = new ArrayList<>();
    List<String> takenBodies = new ArrayList<>();
    String[] objects = {
      "", "/data", "/data/sealed_copy", "/data/documents/0", "/data/recipients/0"
    };
    for (String at : objects) {
      for (Map.Entry<String, JsonNode> member : JSON.readTree(taken).at(at).properties()) {
        JsonNode leftOut = JSON.readTree(taken);
        ((ObjectNode) leftOut.at(at)).remove(member.getKey());
        refusedBodies.add(JSON.writeValueAsString(leftOut));
        JsonNode nulled = JSON.readTree(taken);
        ((ObjectNode) nulled.at(at)).putNull(member.getKey());
        (nullable.contains(member.getKey()) ? takenBodies : refusedBodies)
            .add(JSON.writeValueAsString(nulled));
      }
    }
    for (String at : new String[] {"/data/documents", "/data/recipients"}) {
      JsonNode nulled = JSON.readTree(taken);
      ((ArrayNode) nulled.at(at)).insertNull(0);
      refusedBodies.add(JSON.writeValueAsString(nulled));
    }

    assertEquals(nullable.size(), takenBodies.size());
    for (String body : refusedBodies) {
      byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
      Map<String, List<String>> headers = signedAt(Instant.now(), key(), bytes);

      WebhookVerificationException refused =
          assertThrows(
              WebhookVerificationException.class,
              () -> XipSign.verifyWebhook(bytes, headers, secret()),
              body);

      assertEquals(Reason.BODY_INVALID, refused.getReason(), body);
    }
    for (String body : takenBodies) {
      byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
      Map<String, List<String>> headers = signedAt(Instant.now(), key(), bytes);

      assertNotNull(
          assertDoesNotThrow(() -> XipSign.verifyWebhook(bytes, headers, secret()), body), body);
    }
  }

  // recipient.signed, recipient.approved and recipient.handed_off each name, in their envelope,
  // the recipient whose turn they tell of; an event of a type added later may too.
  @Test
  void anEventNamesTheRecipientWhoseTurnItTellsOfAndOtherwiseNone() throws Exception {
    Map<String, String> examples = Contract.load().webhookExamples;
    Set<String> naming = new TreeSet<>();

    for (Map.Entry<String, String> example : examples.entrySet()) {
      String recipient = JSON.readTree(example.getValue()).at("/data/recipient_id").textValue();

      assertEquals(recipient, taken(example.getValue()).getRecipientId(), example.getKey());
      if (recipient != null) {
        naming.add(example.getKey());
      }
    }

    assertEquals(
        Set.of("recipient.approved", "recipient.handed_off", "recipient.signed"), naming);
    ObjectNode later = (ObjectNode) JSON.readTree(examples.get("recipient.signed"));
    later.put("type", "recipient.viewed");
    assertEquals(
        later.at("/data/recipient_id").textValue(),
        taken(JSON.writeValueAsString(later)).getRecipientId());
  }

  @Test
  void anEventWhoseRecipientIdIsLeftOutOrIsNoStringIsTakenAndNamesNone() throws Exception {
    String example = Contract.load().webhookExamples.get("recipient.signed");
    ObjectNode leftOut = (ObjectNode) JSON.readTree(example);
    ((ObjectNode) leftOut.at("/data")).remove("recipient_id");
    ObjectNode number = (ObjectNode) JSON.readTree(example);
    ((ObjectNode) number.at("/data")).put("recipient_id", 1);
    ObjectNode nothing = (ObjectNode) JSON.readTree(example);
    ((ObjectNode) nothing.at("/data")).putNull("recipient_id");

    for (ObjectNode body : List.of(leftOut, number, nothing)) {
      WebhookEvent event = taken(JSON.writeValueAsString(body));

      assertEquals("recipient.signed", event.getType());
      assertNull(event.getRecipientId(), body.toString());
    }
  }

  @Test
  void anEventWithARoleAndAStatusAddedLaterIsTaken() throws Exception {
    ObjectNode body = (ObjectNode) JSON.readTree(takenBody());
    ObjectNode recipient = (ObjectNode) body.at("/data/recipients/0");
    recipient.put("role", "witness").put("status", "delegated");

    WebhookEvent event = taken(JSON.writeValueAsString(body));

    assertEquals("witness", event.getData().getRecipients().get(0).getRole());
    assertEquals("delegated", event.getData().getRecipients().get(0).getStatus());
  }

  @Test
  void anEventWithAnErrorCodeAddedLaterIsTaken() throws Exception {
    ObjectNode body =
        (ObjectNode) JSON.readTree(Contract.load().webhookExamples.get("envelope.completed"));
    ((ObjectNode) body.at("/data"))
        .putObject("seal_failure")
        .put("code", "seal_moved")
        .put("failed_at", "2026-12-10T21:12:16.000Z");

    WebhookEvent event = taken(JSON.writeValueAsString(body));

    assertEquals("seal_moved", event.getData().getSealFailure().getCode());
  }
}
