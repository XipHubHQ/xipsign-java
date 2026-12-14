package com.xiphub.xipsign.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xiphub.xipsign.sdk.model.CreateDraft;
import com.xiphub.xipsign.sdk.model.CreateEnvelope;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFieldsInner;
import com.xiphub.xipsign.sdk.model.CreateSigningSession;
import com.xiphub.xipsign.sdk.model.DraftCreated;
import com.xiphub.xipsign.sdk.model.Envelope;
import com.xiphub.xipsign.sdk.model.EnvelopePage;
import com.xiphub.xipsign.sdk.model.EnvelopeRecipientsInner;
import com.xiphub.xipsign.sdk.model.SealedCopyDownload;
import com.xiphub.xipsign.sdk.model.SigningSession;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * What is sent and what is read: a member the API sends as null is read as null, an answer that has
 * gained a member or a value is still read, a size past 32 bits is read whole, an expiry and a
 * field's value are sent as they are given, an address an answer holds is read but not printed, and
 * an answer that can't be read is quoted by no error.
 */
class AnswersTest {

  private static final String ID = "01JF8Q4ZK3M7T2V9W5X1YH0RAB";
  private static final String AT = "2026-12-10T21:12:16.000Z";
  private static final String HASH = "0".repeat(64);
  private static final ObjectMapper JSON = new ObjectMapper();

  // An envelope waiting on its signer, as the API answers one: no seal tried or made, and the
  // signer's signature, decline and reason all null.
  private static final String WAITING =
      "{\"id\":\"" + ID + "\",\"title\":\"Closing agreement, 12 Alder Court\","
          + "\"status\":\"sent\",\"seal_failure\":null,\"sealed_copy\":null,"
          + "\"routing\":\"in_order\",\"created_at\":\"" + AT + "\",\"expires_at\":\"" + AT + "\","
          + "\"documents\":[{\"id\":\"" + ID + "\",\"name\":\"Closing agreement.pdf\","
          + "\"content_type\":\"application/pdf\",\"size_bytes\":214310,"
          + "\"sha256\":\"" + HASH + "\"}],"
          + "\"recipients\":[{\"id\":\"" + ID + "\",\"order\":1,\"name\":\"Jordan Reyes\","
          + "\"email\":\"jordan.reyes@example.com\",\"role\":\"signer\",\"status\":\"opened\","
          + "\"signed_at\":null,\"declined_at\":null,\"decline_reason\":null}]}";

  private static final String CREATED =
      "{\"id\":\"" + ID + "\",\"status\":\"sent\",\"routing\":\"in_order\","
          + "\"expires_at\":\"" + AT + "\",\"documents\":[],\"recipients\":[]}";

  private static XipSign clientOf(StandIn standIn) {
    return XipSign.builder("xipsign_key_test_" + "a".repeat(32)).httpClient(standIn).build();
  }

  private static JsonNode sent(StandIn standIn, int index) throws JsonProcessingException {
    return JSON.readTree(StandIn.bodyOf(standIn.requests.get(index)));
  }

  private static CreateEnvelopeFieldsInner field(String kind) {
    return new CreateEnvelopeFieldsInner()
        .kind(kind)
        .recipient(1L)
        .document(1L)
        .page(1L)
        .x(72L)
        .y(640L)
        .width(216L)
        .height(48L);
  }

  @Test
  void anEnvelopeWhoseSealAndSignatureAreNullIsRead() throws ApiException {
    Envelope envelope = clientOf(StandIn.answering(200, WAITING)).getEnvelope(ID);

    EnvelopeRecipientsInner signer = envelope.getRecipients().get(0);
    assertEquals(ID, envelope.getId());
    assertNull(envelope.getSealFailure());
    assertNull(envelope.getSealedCopy());
    assertNull(signer.getSignedAt());
    assertNull(signer.getDeclinedAt());
    assertNull(signer.getDeclineReason());
  }

  @Test
  void aPageWithNoCursorsIsRead() throws ApiException {
    String page =
        "{\"data\":[{\"id\":\"" + ID + "\",\"title\":\"Closing agreement, 12 Alder Court\","
            + "\"status\":\"sent\",\"recipients\":[\"Jordan Reyes\"],"
            + "\"waiting_on\":[\"Jordan Reyes\"],\"declined_by\":null,"
            + "\"updated_at\":\"" + AT + "\",\"state\":\"waiting\"}],"
            + "\"has_more\":false,\"next_cursor\":null,\"previous_cursor\":null}";

    EnvelopePage read =
        clientOf(StandIn.answering(200, page)).listEnvelopes(null, null, null, null);

    assertEquals(ID, read.getData().get(0).getId());
    assertNull(read.getData().get(0).getDeclinedBy());
    assertNull(read.getNextCursor());
    assertNull(read.getPreviousCursor());
  }

  @Test
  void aSessionAndADraftWithNoAddressAreRead() throws ApiException {
    String opened =
        "{\"id\":\"" + ID + "\",\"envelope_id\":\"" + ID + "\",\"recipient_id\":\"" + ID + "\","
            + "\"origin\":\"https://app.example-lender.com\",\"embed_url\":null,"
            + "\"expires_at\":\"" + AT + "\"}";
    String drafted = "{\"id\":\"" + ID + "\",\"prepare_url\":null,\"expires_at\":\"" + AT + "\"}";

    SigningSession session =
        clientOf(StandIn.answering(201, opened))
            .createSigningSession(ID, "session-1", new CreateSigningSession().recipientId(ID));
    DraftCreated draft =
        clientOf(StandIn.answering(201, drafted))
            .createDraft("draft-1", new CreateDraft().senderEmail("maya@example.com"));

    assertEquals(ID, session.getId());
    assertNull(session.getEmbedUrl());
    assertEquals(ID, draft.getId());
    assertNull(draft.getPrepareUrl());
  }

  @Test
  void anAnswerThatGainsAMemberAndAValueIsRead() throws ApiException {
    String body =
        WAITING.replace("\"status\":\"sent\"", "\"status\":\"archived\",\"starred\":true");

    Envelope envelope = clientOf(StandIn.answering(200, body)).getEnvelope(ID);

    assertEquals("archived", envelope.getStatus());
    assertEquals("Jordan Reyes", envelope.getRecipients().get(0).getName());
  }

  @Test
  void aSizePastThirtyTwoBitsIsRead() throws ApiException {
    long size = 3_000_000_000L;
    String body = WAITING.replace("\"size_bytes\":214310", "\"size_bytes\":" + size);

    Envelope envelope = clientOf(StandIn.answering(200, body)).getEnvelope(ID);

    assertEquals(Long.valueOf(size), envelope.getDocuments().get(0).getSizeBytes());
  }

  // An expiry is written as the instant it is, with its own offset, Z for UTC, and the fraction of
  // a second only where it has one: each form the document's date-time takes, the README's own
  // expiry among them, wherever it runs.
  @Test
  void anExpiryIsSentAsTheInstantItIsWithItsOffset() throws Exception {
    Contract document = Contract.load();
    Contract.Operation create =
        document.offered().stream()
            .filter(operation -> operation.id.equals("createEnvelope"))
            .findFirst()
            .orElseThrow();
    CreateEnvelope envelope =
        ApiClient.createDefaultObjectMapper()
            .readValue(create.requestExample, CreateEnvelope.class);
    OffsetDateTime utc = OffsetDateTime.of(2027, 1, 13, 7, 30, 12, 0, ZoneOffset.UTC);
    List<OffsetDateTime> expiries =
        List.of(
            utc,
            utc.withOffsetSameInstant(ZoneOffset.ofHours(2)),
            utc.plusNanos(123_000_000),
            OffsetDateTime.now().plusDays(30));
    StandIn standIn = StandIn.answering(201, CREATED);

    for (int index = 0; index < expiries.size(); index++) {
      clientOf(standIn).createEnvelope("create-" + index, envelope.expiresAt(expiries.get(index)));
    }

    assertEquals("2027-01-13T07:30:12Z", sent(standIn, 0).path("expires_at").textValue());
    assertEquals("2027-01-13T09:30:12+02:00", sent(standIn, 1).path("expires_at").textValue());
    assertEquals("2027-01-13T07:30:12.123Z", sent(standIn, 2).path("expires_at").textValue());
    for (int index = 0; index < expiries.size(); index++) {
      String written = sent(standIn, index).path("expires_at").textValue();
      assertEquals(
          expiries.get(index).toInstant(), OffsetDateTime.parse(written).toInstant(), written);
      assertEquals(
          List.of(),
          document.readRequest(standIn.requests.get(index), XipSign.API_VERSION).refused,
          written);
    }
  }

  @Test
  void aFieldsValueIsSentAsItIsGivenAndLeftOutWhereNoneIs() throws Exception {
    StandIn standIn = StandIn.answering(201, CREATED);

    clientOf(standIn)
        .createEnvelope(
            "create-1",
            new CreateEnvelope()
                .addFieldsItem(field("signature"))
                .addFieldsItem(field("text").value("12 Alder Court"))
                .addFieldsItem(field("checkbox").value(true)));

    JsonNode fields = sent(standIn, 0).path("fields");
    assertFalse(fields.path(0).has("value"));
    assertEquals("12 Alder Court", fields.path(1).path("value").textValue());
    assertTrue(fields.path(2).path("value").isBoolean());
    assertTrue(fields.path(2).path("value").booleanValue());
  }

  @Test
  void anAddressAnAnswerHoldsIsReadButNotPrinted() throws ApiException {
    String copy =
        "{\"size_bytes\":268944,\"sha256\":\"" + HASH + "\",\"sealed_at\":\"" + AT + "\","
            + "\"url\":\"https://files.example.com/d/1?signature=example\","
            + "\"expires_at\":\"" + AT + "\"}";
    String session =
        "{\"id\":\"" + ID + "\",\"envelope_id\":\"" + ID + "\",\"recipient_id\":\"" + ID + "\","
            + "\"origin\":\"https://app.example-lender.com\","
            + "\"embed_url\":\"https://backend.example.com/sign/embed/1#signature=example\","
            + "\"expires_at\":\"" + AT + "\"}";
    String draft =
        "{\"id\":\"" + ID + "\","
            + "\"prepare_url\":\"https://app.example.com/drafts/open#signature=example\","
            + "\"expires_at\":\"" + AT + "\"}";

    SealedCopyDownload download = clientOf(StandIn.answering(200, copy)).getSealedCopy(ID);
    SigningSession opened =
        clientOf(StandIn.answering(201, session))
            .createSigningSession(ID, "session-1", new CreateSigningSession().recipientId(ID));
    DraftCreated drafted =
        clientOf(StandIn.answering(201, draft))
            .createDraft("draft-1", new CreateDraft().senderEmail("maya@example.com"));

    assertTrue(download.getUrl().endsWith("signature=example"));
    assertTrue(opened.getEmbedUrl().endsWith("signature=example"));
    assertTrue(drafted.getPrepareUrl().endsWith("signature=example"));
    for (Object answer : new Object[] {download, opened, drafted}) {
      assertFalse(answer.toString().contains("signature=example"), answer.getClass().getName());
    }
  }

  @Test
  void anAnswerThatCannotBeReadIsQuotedByNoErrorAndSaysOneThing() {
    String trailed = "{\"id\":\"" + ID + "\"} signature=example";
    String said = null;
    for (String body :
        new String[] {
          "<html>signature=example</html>", trailed, "", "null", "[\"signature=example\"]"
        }) {
      ApiException thrown =
          assertThrows(
              ApiException.class, () -> clientOf(StandIn.answering(200, body)).getEnvelope(ID));

      assertFalse(thrown.getMessage().contains("signature=example"), body);
      assertEquals(200, thrown.getCode(), body);
      assertNull(thrown.getResponseBody(), body);
      assertNull(thrown.getResponseHeaders(), body);
      assertNull(thrown.getCause(), body);
      if (said == null) {
        said = thrown.getMessage();
      }
      assertEquals(said, thrown.getMessage(), body);
    }
  }
}
