package com.xiphub.xipsign.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.xiphub.xipsign.sdk.model.CreateWebhook;
import com.xiphub.xipsign.sdk.model.SignSigningRequest;
import com.xiphub.xipsign.sdk.model.SignSigningRequestFieldsInner;
import com.xiphub.xipsign.sdk.model.Signed;
import com.xiphub.xipsign.sdk.model.SigningRequest;
import com.xiphub.xipsign.sdk.model.SigningRequestFieldsInner;
import com.xiphub.xipsign.sdk.model.SigningRequestFilledInnerValue;
import com.xiphub.xipsign.sdk.model.WebhookCreated;
import java.net.http.HttpClient;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * The calls a connected app makes: its access token goes out as an API key does and no print, error
 * or redirect gives it away; a signing request is read, each value a document was filled with held
 * to its kind's members, and a kind added later handed on as it came; it is signed with its texts,
 * its ticks and the signer's words; a signing request's document link and a new webhook's secret
 * are read but not printed; and a webhook is deleted by a 204 alone.
 */
class ConnectedAppTest {

  private static final String TOKEN = "stand-in-" + "t".repeat(40);
  private static final String ID = "01JF8Q4ZK3M7T2V9W5X1YH0RAB";
  private static final String HASH = "0".repeat(64);
  private static final ObjectMapper JSON = new ObjectMapper();

  private static XipSign clientOf(StandIn standIn) {
    return XipSign.builder(TOKEN).httpClient(standIn).build();
  }

  // The example the document gives of an operation's answer.
  private static String exampleOf(String id) {
    return Contract.load().offered().stream()
        .filter(operation -> operation.id.equals(id))
        .findFirst()
        .orElseThrow()
        .example;
  }

  // The signing request's example, the value of its one filled field replaced.
  private static String filledWith(String value) throws JsonProcessingException {
    ObjectNode request = (ObjectNode) JSON.readTree(exampleOf("getSigningRequest"));
    ((ObjectNode) request.at("/filled/0")).set("value", JSON.readTree(value));
    return JSON.writeValueAsString(request);
  }

  private static SigningRequestFilledInnerValue valueRead(String value)
      throws JsonProcessingException, ApiException {
    return clientOf(StandIn.answering(200, filledWith(value)))
        .getSigningRequest(ID)
        .getFilled()
        .get(0)
        .getValue();
  }

  // The client's one credential is an API key or a connected app's access token, and both go out as
  // a bearer token, so what keeps a key from logs, errors and other hosts holds for a token too.
  @Test
  void anAccessTokenIsSentAsAKeyIsAndNoPrintErrorOrRedirectGivesItAway() {
    StandIn standIn = StandIn.answering(302, "").with("Location", "https://files.example.com/a");
    XipSign client = clientOf(standIn);

    ApiException thrown = assertThrows(ApiException.class, () -> client.getConnection());

    assertEquals(HttpClient.Redirect.NEVER, standIn.redirect);
    assertEquals(1, standIn.requests.size());
    assertEquals("api.xipsign.com", standIn.requests.get(0).uri().getHost());
    assertEquals(
        List.of("Bearer " + TOKEN),
        standIn.requests.get(0).headers().allValues("Authorization"));
    for (Object printed : new Object[] {client, XipSign.builder(TOKEN), thrown}) {
      assertFalse(printed.toString().contains(TOKEN), printed.getClass().getName());
    }
    IllegalArgumentException unsendable =
        assertThrows(IllegalArgumentException.class, () -> XipSign.builder(TOKEN + "\n"));
    assertFalse(unsendable.toString().contains(TOKEN));
    IllegalArgumentException given =
        assertThrows(
            IllegalArgumentException.class,
            () -> client.getConnection(Map.of("Authorization", "Bearer " + TOKEN)));
    assertFalse(given.toString().contains(TOKEN));
    assertEquals(1, standIn.requests.size());
  }

  @Test
  void eachKindOfFilledValueIsReadWithItsMembers() throws Exception {
    SigningRequestFilledInnerValue text = valueRead("{\"kind\":\"text\",\"text\":\"$250,000\"}");
    SigningRequestFilledInnerValue day = valueRead("{\"kind\":\"day\",\"day\":\"2026-12-10\"}");
    SigningRequestFilledInnerValue box = valueRead("{\"kind\":\"checkbox\",\"checked\":true}");
    SigningRequestFilledInnerValue file =
        valueRead("{\"kind\":\"file\",\"name\":\"Proof of funds.pdf\"}");
    SigningRequestFilledInnerValue mark =
        valueRead(
            "{\"kind\":\"mark\",\"mark_sha256\":\"" + HASH + "\","
                + "\"signer\":{\"name\":\"Jordan Reyes\"}}");

    assertEquals("$250,000", text.getText());
    assertEquals(LocalDate.of(2026, 12, 10), day.getDay());
    assertEquals(Boolean.TRUE, box.getChecked());
    assertEquals("Proof of funds.pdf", file.getName());
    assertEquals(HASH, mark.getMarkSha256());
    assertEquals("Jordan Reyes", mark.getSigner().getName());
  }

  // A kind added later may name a member as a known kind does and give it another type, so its
  // members are read into none of the known kinds'. Written again, a value is as it came.
  @Test
  void aKindOfValueAddedLaterAndAMemberAKnownKindGainsAreHandedOnAsTheyCame() throws Exception {
    String later = "{\"kind\":\"amount\",\"text\":250000,\"currency\":\"USD\"}";
    String gained = "{\"kind\":\"text\",\"text\":\"$250,000\",\"day\":\"soon\"}";

    SigningRequestFilledInnerValue amount = valueRead(later);
    SigningRequestFilledInnerValue text = valueRead(gained);

    assertEquals("amount", amount.getKind());
    assertNull(amount.getText());
    assertEquals(Map.of("text", 250000, "currency", "USD"), amount.getAdditionalProperties());
    assertEquals("$250,000", text.getText());
    assertNull(text.getDay());
    assertEquals(Map.of("day", "soon"), text.getAdditionalProperties());
    ObjectMapper mapper = ApiClient.createDefaultObjectMapper();
    assertEquals(JSON.readTree(later), JSON.readTree(mapper.writeValueAsString(amount)));
    assertEquals(JSON.readTree(gained), JSON.readTree(mapper.writeValueAsString(text)));
  }

  @Test
  void aFilledValueShortOfItsKindsMembersMakesTheAnswerOneThatCantBeRead() throws Exception {
    String mark = "{\"kind\":\"mark\",\"mark_sha256\":\"" + HASH + "\"";
    for (String value :
        new String[] {
          "null",
          "\"text\"",
          "{}",
          "{\"text\":\"$250,000\"}",
          "{\"kind\":null}",
          "{\"kind\":1}",
          "{\"kind\":\"text\"}",
          "{\"kind\":\"text\",\"text\":null}",
          "{\"kind\":\"text\",\"text\":1}",
          "{\"kind\":\"day\",\"day\":\"2026-02-30\"}",
          "{\"kind\":\"day\",\"day\":\"2026-12-10T00:00:00Z\"}",
          "{\"kind\":\"day\",\"day\":[2026,12,10]}",
          "{\"kind\":\"checkbox\",\"checked\":\"true\"}",
          "{\"kind\":\"file\"}",
          mark + "}",
          mark + ",\"signer\":{}}"
        }) {
      String body = filledWith(value);

      ApiException thrown =
          assertThrows(
              ApiException.class,
              () -> clientOf(StandIn.answering(200, body)).getSigningRequest(ID),
              value);

      assertEquals(200, thrown.getCode(), value);
      assertNull(thrown.getResponseBody(), value);
      assertNull(thrown.getCause(), value);
    }
  }

  @Test
  void noFilledValueIsReadIntoOneAlreadyHeld() {
    ObjectMapper mapper = new ObjectMapper(JsonTypes.factory());
    JsonTypes.hold(mapper);

    assertThrows(
        MismatchedInputException.class,
        () ->
            mapper
                .readerForUpdating(new SigningRequestFilledInnerValue())
                .readValue("{\"kind\":\"text\"}"));
  }

  @Test
  void anAttachmentFieldAndAKindAddedLaterAreRead() throws Exception {
    ObjectNode request = (ObjectNode) JSON.readTree(exampleOf("getSigningRequest"));
    ObjectNode attachment = (ObjectNode) request.at("/fields/0");
    attachment.put("kind", "attachment");
    attachment.put("label", "Proof of funds");
    attachment.put("max_bytes", 10_485_760);
    attachment.putObject("shown_when").put("field_id", ID).put("checked", true);
    attachment.putObject("attached").put("sha256", HASH).put("name", "Proof.pdf").put("pages", 2);
    ((ObjectNode) request.at("/filled/0")).put("kind", "stamp");

    SigningRequest read =
        clientOf(StandIn.answering(200, JSON.writeValueAsString(request))).getSigningRequest(ID);

    SigningRequestFieldsInner field = read.getFields().get(0);
    assertEquals("attachment", field.getKind());
    assertEquals("Proof of funds", field.getLabel());
    assertEquals(Long.valueOf(10_485_760), field.getMaxBytes());
    assertEquals(ID, field.getShownWhen().getFieldId());
    assertEquals(Boolean.TRUE, field.getShownWhen().getChecked());
    assertEquals("Proof.pdf", field.getAttached().getName());
    assertEquals(Long.valueOf(2), field.getAttached().getPages());
    assertEquals("stamp", read.getFilled().get(0).getKind());
  }

  @Test
  void aSigningRequestIsSignedWithItsTextsItsTicksAndAReference() throws Exception {
    StandIn standIn = StandIn.answering(200, exampleOf("signSigningRequest"));

    Signed signed =
        clientOf(standIn)
            .signSigningRequest(
                ID,
                "sign-1",
                new SignSigningRequest()
                    .addFieldsItem(
                        new SignSigningRequestFieldsInner().field(ID).text("12 Alder Court"))
                    .addFieldsItem(new SignSigningRequestFieldsInner().field(ID).checked(false))
                    .timeZone("America/New_York")
                    .reference("closing-12"));

    JsonNode sent = JSON.readTree(StandIn.bodyOf(standIn.requests.get(0)));
    assertEquals("12 Alder Court", sent.at("/fields/0/text").textValue());
    assertFalse(sent.at("/fields/0").has("checked"));
    assertEquals(
        JSON.readTree("{\"field\":\"" + ID + "\",\"checked\":false}"), sent.at("/fields/1"));
    assertEquals("closing-12", sent.path("reference").textValue());
    assertFalse(sent.has("instruction"));
    assertEquals(
        List.of(),
        Contract.load().readRequest(standIn.requests.get(0), XipSign.API_VERSION).refused);
    assertEquals("signed", signed.getRecipientStatus());
    assertEquals("sent", signed.getEnvelopeStatus());
  }

  @Test
  void aSigningRequestCanBeSignedOnTheSignersWordsInPlaceOfAReference() throws Exception {
    StandIn standIn = StandIn.answering(200, exampleOf("signSigningRequest"));

    clientOf(standIn)
        .signSigningRequest(
            ID,
            "sign-2",
            new SignSigningRequest()
                .timeZone("America/New_York")
                .instruction("Sign the closing agreement."));

    JsonNode sent = JSON.readTree(StandIn.bodyOf(standIn.requests.get(0)));
    assertEquals("Sign the closing agreement.", sent.path("instruction").textValue());
    assertFalse(sent.has("reference"));
    assertEquals(
        List.of(),
        Contract.load().readRequest(standIn.requests.get(0), XipSign.API_VERSION).refused);
  }

  @Test
  void aDocumentsLinkAndANewWebhooksSecretAreReadButNotPrinted() throws Exception {
    SigningRequest request =
        clientOf(StandIn.answering(200, exampleOf("getSigningRequest"))).getSigningRequest(ID);
    WebhookCreated webhook =
        clientOf(StandIn.answering(201, exampleOf("createWebhook")))
            .createWebhook("webhook-1", new CreateWebhook());

    String link = request.getDocuments().get(0).getLink().getUrl();
    assertTrue(link.startsWith("https://"), link);
    assertTrue(webhook.getSecret().startsWith("whsec_"));
    assertFalse(request.toString().contains(link));
    assertTrue(request.getDocuments().get(0).getLink().toString().contains("url: *"));
    assertFalse(webhook.toString().contains(webhook.getSecret()));
    assertTrue(webhook.toString().contains("secret: *"));
  }

  @Test
  void anEventTypeAddedLaterIsReadInAnAnswer() throws Exception {
    ObjectNode body = (ObjectNode) JSON.readTree(exampleOf("createWebhook"));
    body.putArray("events").add("recipient.viewed");

    WebhookCreated webhook =
        clientOf(StandIn.answering(201, JSON.writeValueAsString(body)))
            .createWebhook("webhook-1", new CreateWebhook());

    assertEquals(List.of("recipient.viewed"), webhook.getEvents());
  }

  @Test
  void aFieldKindAddedLaterIsReadInASigningRequest() throws Exception {
    ObjectNode body = (ObjectNode) JSON.readTree(exampleOf("getSigningRequest"));
    ((ObjectNode) body.at("/fields/0")).put("kind", "dropdown");
    ((ObjectNode) body.at("/filled/0")).put("kind", "dropdown");

    SigningRequest request =
        clientOf(StandIn.answering(200, JSON.writeValueAsString(body))).getSigningRequest(ID);

    assertEquals("dropdown", request.getFields().get(0).getKind());
    assertEquals("dropdown", request.getFilled().get(0).getKind());
  }

  // The API answers 204, so a 200, as a gateway's own page answers, deleted nothing that the SDK
  // can tell of.
  @Test
  void aWebhookIsDeletedByA204AloneAndNoAnswerAt200IsTakenForOne() throws ApiException {
    StandIn deleted = StandIn.answering(204, "");

    clientOf(deleted).deleteWebhook(ID);

    assertEquals("DELETE", deleted.requests.get(0).method());
    assertEquals("/webhooks/" + ID, deleted.requests.get(0).uri().getPath());
    for (String body : new String[] {"", "{}", "<html>Sign in to this network</html>"}) {
      ApiException thrown =
          assertThrows(
              ApiException.class,
              () -> clientOf(StandIn.answering(200, body)).deleteWebhook(ID),
              body);

      assertEquals(200, thrown.getCode(), body);
      assertNull(thrown.getResponseBody(), body);
      assertNull(thrown.getCause(), body);
    }
  }
}
