package com.xiphub.xipsign.sdk;

import static java.util.Map.entry;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.node.TextNode;
import com.xiphub.xipsign.sdk.api.XipSignApi;
import com.xiphub.xipsign.sdk.model.ConvertDocument;
import com.xiphub.xipsign.sdk.model.CreateDraft;
import com.xiphub.xipsign.sdk.model.CreateEnvelope;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFromTemplate;
import com.xiphub.xipsign.sdk.model.CreateSigningSession;
import com.xiphub.xipsign.sdk.model.CreateWebhook;
import com.xiphub.xipsign.sdk.model.SearchEnvelopes;
import com.xiphub.xipsign.sdk.model.SignSigningRequest;
import com.xiphub.xipsign.sdk.model.WebhookEvent;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URI;
import java.net.http.HttpRequest;
import java.time.OffsetDateTime;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.junit.jupiter.api.Test;

/**
 * Each of the SDK's calls sends the request the API's document asks for: its method and path on the
 * document's server, the key or access token as a bearer token, the version, and every parameter
 * and body as the document's schemas take them. The calls are typed by the SDK, so they compile
 * only as the generated code allows, and each request they send is read against the document
 * itself. The stand-in answers each with the document's own example, which the SDK reads.
 */
class ContractTest {

  private static final String ID = "01JF8Q4ZK3M7T2V9W5X1YH0RAB";
  private static final String KEY = "xipsign_key_test_" + "a".repeat(32);
  // A stand-in for the access token of a connected app, made by repetition.
  private static final String TOKEN = "stand-in-" + "t".repeat(40);

  // One request of an operation, with arguments the document takes and, where it takes a body, the
  // document's example of it.
  private interface Call {
    void make(XipSign client, String example) throws Exception;
  }

  private static <T> T body(String example, Class<T> type) throws Exception {
    return ApiClient.createDefaultObjectMapper().readValue(example, type);
  }

  private static final Map<String, Call> CALLS =
      Map.ofEntries(
          entry(
              "createEnvelope",
              (client, example) ->
                  client.createEnvelope("create-1", body(example, CreateEnvelope.class))),
          entry(
              "listEnvelopes",
              (client, example) -> client.listEnvelopes("completed", "cursor", null, 20)),
          entry(
              "searchEnvelopes",
              (client, example) -> client.searchEnvelopes(body(example, SearchEnvelopes.class))),
          entry("getEnvelope", (client, example) -> client.getEnvelope(ID)),
          entry("getSealedCopy", (client, example) -> client.getSealedCopy(ID)),
          entry("voidEnvelope", (client, example) -> client.voidEnvelope(ID, "void-1")),
          entry(
              "convertDocument",
              (client, example) -> client.convertDocument(body(example, ConvertDocument.class))),
          entry(
              "createSigningSession",
              (client, example) ->
                  client.createSigningSession(
                      ID, "session-1", body(example, CreateSigningSession.class))),
          entry(
              "createEnvelopeFromTemplate",
              (client, example) ->
                  client.createEnvelopeFromTemplate(
                      ID, "template-1", body(example, CreateEnvelopeFromTemplate.class))),
          entry(
              "createDraft",
              (client, example) ->
                  client.createDraft("draft-1", body(example, CreateDraft.class))),
          entry("getConnection", (client, example) -> client.getConnection()),
          entry(
              "listSigningRequests",
              (client, example) -> client.listSigningRequests("cursor", null, 20)),
          entry("getSigningRequest", (client, example) -> client.getSigningRequest(ID)),
          entry(
              "signSigningRequest",
              (client, example) ->
                  client.signSigningRequest(
                      ID, "sign-1", body(example, SignSigningRequest.class))),
          entry(
              "createWebhook",
              (client, example) ->
                  client.createWebhook("webhook-1", body(example, CreateWebhook.class))),
          entry("deleteWebhook", (client, example) -> client.deleteWebhook(ID)));

  private static XipSign clientOf(StandIn standIn, String credential) {
    return XipSign.builder(credential).httpClient(standIn).build();
  }

  @Test
  void theSdkHasACallForEveryOperationItOffersAndNoOther() {
    Set<String> offered = new TreeSet<>();
    Contract.load().offered().forEach(operation -> offered.add(operation.id));
    Set<String> made = new TreeSet<>(CALLS.keySet());

    assertEquals(offered, made);

    Set<String> generated = new TreeSet<>();
    for (Method method : XipSignApi.class.getDeclaredMethods()) {
      if (Modifier.isPublic(method.getModifiers()) && method.getName().endsWith("WithHttpInfo")) {
        generated.add(method.getName().replace("WithHttpInfo", ""));
      }
    }
    assertEquals(offered, generated);
  }

  @Test
  void theSdkNamesTheVersionTheDocumentIsTheOneXipVersionTakes() {
    Contract document = Contract.load();

    assertEquals(document.version, XipSign.API_VERSION);
    for (Contract.Operation operation : document.offered()) {
      assertEquals(
          List.of(), document.versionRefused(operation, XipSign.API_VERSION), operation.id);
    }
  }

  @Test
  void eachCallSendsItsRequestAsTheDocumentAsksAndReadsItsExample() throws Exception {
    Contract document = Contract.load();
    for (Contract.Operation operation : document.offered()) {
      StandIn standIn = StandIn.answering(operation.success, operation.example);
      String credential = operation.takesKey ? KEY : TOKEN;

      CALLS.get(operation.id).make(clientOf(standIn, credential), operation.requestExample);

      assertEquals(1, standIn.requests.size(), operation.id);
      HttpRequest request = standIn.requests.get(0);
      assertEquals(
          List.of("Bearer " + credential),
          request.headers().allValues("Authorization"),
          operation.id);
      Contract.Reading read = document.readRequest(request, XipSign.API_VERSION);
      assertEquals(operation.id, read.id, request.uri().toString());
      assertEquals(List.of(), read.refused, operation.id);
      assertEquals(
          List.of(),
          document.readAnswer(operation, operation.success, operation.example),
          operation.id);
    }
  }

  @Test
  void eachBodyTheWebhooksPostIsTypedByTheSdk() throws Exception {
    Contract document = Contract.load();
    assertEquals(
        Set.of(
            "envelope.completed",
            "envelope.declined",
            "envelope.expired",
            "envelope.voided",
            "recipient.approved",
            "recipient.handed_off",
            "recipient.signed"),
        document.webhooks.keySet());
    ObjectMapper json = ApiClient.createDefaultObjectMapper();

    for (String name : document.webhooks.keySet()) {
      String example = document.webhookExamples.get(name);
      WebhookEvent event = WebhooksTest.taken(example);
      JsonNode written = inItsEnvelope(json.readTree(json.writeValueAsString(event)));

      assertEquals(
          List.of(),
          document.check(
              document.webhooks.get(name), asInstants(written, json.readTree(example)), name),
          name);
      assertEquals(name, event.getType());
    }
  }

  // An event answers the recipient whose turn it tells of itself, where the wire holds them in its
  // envelope, so what is written is put back where the wire has it.
  private static JsonNode inItsEnvelope(JsonNode written) {
    JsonNode recipient = ((ObjectNode) written).remove("recipient_id");
    if (recipient != null) {
      ((ObjectNode) written.get("data")).set("recipient_id", recipient);
    }
    return written;
  }

  // Java writes a time with no more decimals than it needs, so each time written is held to the
  // example's at its place as an instant, and the example's own string takes its place.
  private static JsonNode asInstants(JsonNode written, JsonNode example) {
    if (written.isObject()) {
      ObjectNode members = (ObjectNode) written;
      written
          .fieldNames()
          .forEachRemaining(
              name -> members.set(name, asInstants(members.get(name), example.path(name))));
    } else if (written.isArray()) {
      ArrayNode items = (ArrayNode) written;
      for (int index = 0; index < items.size(); index++) {
        items.set(index, asInstants(items.get(index), example.path(index)));
      }
    } else if (written.isTextual()) {
      try {
        OffsetDateTime at = OffsetDateTime.parse(written.asText());
        assertEquals(at.toInstant(), OffsetDateTime.parse(example.asText()).toInstant());
        return TextNode.valueOf(example.asText());
      } catch (DateTimeParseException notATime) {
        return written;
      }
    }
    return written;
  }

  // The reader is held to failing too: each thing the document refuses in a request or an answer is
  // refused, by name, so that a spec reading the SDK's requests as fitting can fail.

  @Test
  void theReaderRefusesWhatARequestGetsWrong() {
    Contract document = Contract.load();
    String envelopes = "https://api.xipsign.com/envelopes";

    Contract.Reading read =
        document.readRequest(
            HttpRequest.newBuilder(URI.create(envelopes + "?limit=101&sort=name"))
                .header("Xip-Version", "2025-01-01")
                .build(),
            XipSign.API_VERSION);

    assertEquals("listEnvelopes", read.id);
    assertEquals(
        List.of(
            "Authorization is not one bearer key",
            "Xip-Version is not " + XipSign.API_VERSION,
            "query limit is past its maximum of 100",
            "header Xip-Version is \"2025-01-01\", none of [\"" + XipSign.API_VERSION + "\"]",
            "query sort is no parameter of listEnvelopes"),
        read.refused);
  }

  @Test
  void theReaderRefusesWhatAnAnswerGetsWrong() {
    Contract document = Contract.load();
    Contract.Operation getEnvelope =
        document.offered().stream()
            .filter(operation -> operation.id.equals("getEnvelope"))
            .findFirst()
            .orElseThrow();

    List<String> refused =
        document.readAnswer(getEnvelope, 200, "{\"id\":\"" + ID + "\",\"x\":1}");

    assertFalse(refused.isEmpty());
    assertEquals(
        true, refused.contains("answer.title is missing"), () -> String.join("; ", refused));
    assertEquals(
        true, refused.contains("answer.x is no member it takes"), () -> String.join("; ", refused));
  }

  @Test
  void theReaderRefusesASchemaKeywordItDoesNotRead() throws Exception {
    Contract document = Contract.load();
    ObjectMapper json = new ObjectMapper();

    assertEquals(
        List.of("value: the contract reads no multipleOf, which its schema gives"),
        document.check(json.readTree("{\"multipleOf\":2}"), json.readTree("4"), "value"));
  }
}
