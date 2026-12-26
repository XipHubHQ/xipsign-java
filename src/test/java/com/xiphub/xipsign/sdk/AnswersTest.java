package com.xiphub.xipsign.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.StreamReadConstraints;
import com.fasterxml.jackson.core.StreamWriteConstraints;
import com.fasterxml.jackson.core.exc.StreamConstraintsException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.xiphub.xipsign.sdk.model.CreateDraft;
import com.xiphub.xipsign.sdk.model.CreateEnvelope;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFieldsInner;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFieldsInnerShownWhen;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFromTemplate;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFromTemplateRecipientsInner;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeRecipientsInner;
import com.xiphub.xipsign.sdk.model.CreateSigningSession;
import com.xiphub.xipsign.sdk.model.DraftCreated;
import com.xiphub.xipsign.sdk.model.Envelope;
import com.xiphub.xipsign.sdk.model.EnvelopePage;
import com.xiphub.xipsign.sdk.model.EnvelopeRecipientsInner;
import com.xiphub.xipsign.sdk.model.SealedCopyDownload;
import com.xiphub.xipsign.sdk.model.SigningSession;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

/**
 * What is sent and what is read: a member the API sends as null, where the document takes null, is
 * read as null, an answer that has gained a member or a value is still read, a size past 32 bits is
 * read whole, an expiry and a field's value are sent as they are given, an address an answer holds
 * is read but not printed, an answer that can't be read is quoted by no error, a member of another
 * JSON type than the document's, a date-time not in RFC 3339's form, a member left out, a null
 * where the document takes none, an empty object or another call's answer makes an answer one that
 * can't be read, a date-time in each of RFC 3339's forms is read as the instant it names, and a
 * limit a host sets for every JSON factory in its JVM reaches no call. A recipient's roles and a
 * host's address are sent and read, with fields shown only once a box is checked, and a role, a
 * status or an error code added later is read as it came.
 */
class AnswersTest {

  private static final String ID = "01JF8Q4ZK3M7T2V9W5X1YH0RAB";
  private static final String AT = "2026-12-10T21:12:16.000Z";
  private static final String HASH = "0".repeat(64);
  private static final ObjectMapper JSON = new ObjectMapper();

  // An envelope waiting on its signer, as the API answers one: no seal tried or made, and the
  // signer's host, signature, approval, decline, reason and hand-off all null.
  private static final String WAITING =
      "{\"id\":\"" + ID + "\",\"title\":\"Closing agreement, 12 Alder Court\","
          + "\"status\":\"sent\",\"seal_failure\":null,\"sealed_copy\":null,"
          + "\"routing\":\"in_order\",\"created_at\":\"" + AT + "\",\"expires_at\":\"" + AT + "\","
          + "\"documents\":[{\"id\":\"" + ID + "\",\"name\":\"Closing agreement.pdf\","
          + "\"content_type\":\"application/pdf\",\"size_bytes\":214310,"
          + "\"sha256\":\"" + HASH + "\"}],"
          + "\"recipients\":[{\"id\":\"" + ID + "\",\"order\":1,\"name\":\"Jordan Reyes\","
          + "\"email\":\"jordan.reyes@example.com\",\"role\":\"signer\",\"status\":\"opened\","
          + "\"host_email\":null,\"signed_at\":null,\"approved_at\":null,\"declined_at\":null,"
          + "\"decline_reason\":null,\"handed_off_at\":null,\"handed_off_to\":null}]}";

  private static final String CREATED =
      "{\"id\":\"" + ID + "\",\"status\":\"sent\",\"routing\":\"in_order\","
          + "\"expires_at\":\"" + AT + "\",\"documents\":[],\"recipients\":[]}";

  private static final String VOIDED =
      "{\"id\":\"" + ID + "\",\"status\":\"voided\",\"voided_at\":\"" + AT + "\"}";

  // A page of one envelope, with no page after it or before it.
  private static final String PAGE =
      "{\"data\":[{\"id\":\"" + ID + "\",\"title\":\"Closing agreement, 12 Alder Court\","
          + "\"status\":\"sent\",\"recipients\":[\"Jordan Reyes\"],"
          + "\"waiting_on\":[\"Jordan Reyes\"],\"declined_by\":null,"
          + "\"updated_at\":\"" + AT + "\",\"state\":\"waiting\"}],"
          + "\"has_more\":false,\"next_cursor\":null,\"previous_cursor\":null}";

  private static XipSign clientOf(StandIn standIn) {
    return XipSign.builder("xipsign_key_test_" + "a".repeat(32)).httpClient(standIn).build();
  }

  // What a call throws where its answer can't be read, so that each such answer is held to it
  // without repeating its words.
  private static String unreadable() {
    return assertThrows(
            ApiException.class,
            () -> clientOf(StandIn.answering(200, "<html></html>")).getEnvelope(ID))
        .getMessage();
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

  // A call a client makes, whose answer is read.
  private interface Call {
    Object make(XipSign client) throws ApiException;
  }

  // Holds call, answered with each body and status, to what a call throws where its answer can't be
  // read: the one thing it says, and no cause.
  private static void cantBeRead(int status, Call call, List<String> bodies) {
    String unreadable = unreadable();
    for (String body : bodies) {
      ApiException thrown =
          assertThrows(
              ApiException.class,
              () -> call.make(clientOf(StandIn.answering(status, body))),
              body);

      assertEquals(unreadable, thrown.getMessage(), body);
      assertNull(thrown.getCause(), body);
    }
  }

  // body broken one way at a time: each member of each object at objects, JSON Pointers into body,
  // left out, and null in place of each of them that isn't null; and a null item put first in each
  // list at lists.
  private static List<String> broken(String body, List<String> objects, List<String> lists)
      throws JsonProcessingException {
    List<String> each = new ArrayList<>();
    for (String at : objects) {
      for (Map.Entry<String, JsonNode> member : JSON.readTree(body).at(at).properties()) {
        JsonNode leftOut = JSON.readTree(body);
        ((ObjectNode) leftOut.at(at)).remove(member.getKey());
        each.add(JSON.writeValueAsString(leftOut));
        if (!member.getValue().isNull()) {
          JsonNode nulled = JSON.readTree(body);
          ((ObjectNode) nulled.at(at)).putNull(member.getKey());
          each.add(JSON.writeValueAsString(nulled));
        }
      }
    }
    for (String at : lists) {
      JsonNode nulled = JSON.readTree(body);
      ((ArrayNode) nulled.at(at)).insertNull(0);
      each.add(JSON.writeValueAsString(nulled));
    }
    return each;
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
    EnvelopePage read =
        clientOf(StandIn.answering(200, PAGE)).listEnvelopes(null, null, null, null);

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

  // A host can set, for its whole JVM, the limits each JSON factory made after it takes. The SDK's
  // mapper is made with Jackson's own limits, so a limit of the host's that would refuse what the API
  // answers, or what a call sends, reaches no call.
  @Test
  void aLimitAHostSetsForEveryJsonFactoryInItsJvmReachesNoCall() throws Exception {
    StandIn reading = StandIn.answering(200, WAITING);
    StandIn sending = StandIn.answering(201, CREATED);
    Envelope read;
    StreamReadConstraints.overrideDefaultStreamReadConstraints(
        StreamReadConstraints.builder().maxStringLength(1).build());
    StreamWriteConstraints.overrideDefaultStreamWriteConstraints(
        StreamWriteConstraints.builder().maxNestingDepth(1).build());
    try {
      assertThrows(StreamConstraintsException.class, () -> new ObjectMapper().readTree(WAITING));
      // Databind wraps what a write is refused with in its own exception.
      assertInstanceOf(
          StreamConstraintsException.class,
          assertThrows(
                  JsonMappingException.class,
                  () -> new ObjectMapper().writeValueAsString(List.of(List.of(1))))
              .getCause());

      read = clientOf(reading).getEnvelope(ID);
      clientOf(sending)
          .createEnvelope("create-1", new CreateEnvelope().addFieldsItem(field("signature")));
    } finally {
      StreamReadConstraints.overrideDefaultStreamReadConstraints(null);
      StreamWriteConstraints.overrideDefaultStreamWriteConstraints(null);
    }

    assertEquals(ID, read.getId());
    assertEquals("signature", sent(sending, 0).path("fields").path(0).path("kind").textValue());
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
    String trailed = WAITING + " signature=example";
    String two = WAITING + ",{\"id\":\"signature=example\"}";
    String twice = WAITING + "{\"id\":\"signature=example\"}";
    String said = null;
    for (String body :
        new String[] {
          "<html>signature=example</html>",
          trailed,
          two,
          twice,
          "",
          "null",
          "[\"signature=example\"]"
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

  // Jackson, as it comes, reads a number or a boolean as a string, a string, a blank or a fraction
  // as an integer, a string or a number as a boolean, and a number, a string of digits or a loose
  // form as a date-time. The SDK reads each member only as the JSON type the document gives it, and
  // a date-time only in RFC 3339's form.
  @Test
  void aMemberOfAnotherTypeThanTheDocumentsMakesTheAnswerOneThatCantBeRead() {
    String unreadable = unreadable();
    String size = "\"size_bytes\":214310";
    String title = "\"title\":\"Closing agreement, 12 Alder Court\"";
    String created = "\"created_at\":\"" + AT + "\"";
    String more = "\"has_more\":false";
    List<String> envelopes =
        List.of(
            WAITING.replace(size, "\"size_bytes\":\"214310\""),
            WAITING.replace(size, "\"size_bytes\":214310.5"),
            WAITING.replace(size, "\"size_bytes\":214310.0"),
            WAITING.replace(size, "\"size_bytes\":\"\""),
            WAITING.replace(size, "\"size_bytes\":\" \""),
            WAITING.replace(size, "\"size_bytes\":\"null\""),
            WAITING.replace(size, "\"size_bytes\":true"),
            WAITING.replace("\"order\":1", "\"order\":\"1\""),
            WAITING.replace(title, "\"title\":1"),
            WAITING.replace(title, "\"title\":1.5"),
            WAITING.replace(title, "\"title\":true"),
            WAITING.replace("\"name\":\"Jordan Reyes\"", "\"name\":false"),
            WAITING.replace(created, "\"created_at\":1765400000"),
            WAITING.replace(created, "\"created_at\":\"1765400000\""),
            WAITING.replace(created, "\"created_at\":\"1765400000.5\""),
            WAITING.replace(created, "\"created_at\":\"2026-12-10T21:12Z\""),
            WAITING.replace(created, "\"created_at\":\" 2026-12-10T21:12:16Z\""),
            WAITING.replace(created, "\"created_at\":\"2026-12-10 21:12:16Z\""),
            WAITING.replace(created, "\"created_at\":\"2026-12-10T21:12:16+0200\""),
            WAITING.replace(created, "\"created_at\":\"2026-12-10T21:12:16\""),
            WAITING.replace(created, "\"created_at\":\"2026-02-30T21:12:16Z\""),
            WAITING.replace(created, "\"created_at\":\"2026-12-10T21:12:16+19:00\""));
    List<String> pages =
        List.of(
            PAGE.replace(more, "\"has_more\":\"false\""),
            PAGE.replace(more, "\"has_more\":0"),
            PAGE.replace(more, "\"has_more\":\"\""),
            PAGE.replace("\"recipients\":[\"Jordan Reyes\"]", "\"recipients\":[1]"));

    for (String body : envelopes) {
      ApiException thrown =
          assertThrows(
              ApiException.class,
              () -> clientOf(StandIn.answering(200, body)).getEnvelope(ID),
              body);

      assertEquals(unreadable, thrown.getMessage(), body);
      assertNull(thrown.getCause(), body);
    }
    for (String body : pages) {
      ApiException thrown =
          assertThrows(
              ApiException.class,
              () -> clientOf(StandIn.answering(200, body)).listEnvelopes(null, null, null, null),
              body);

      assertEquals(unreadable, thrown.getMessage(), body);
      assertNull(thrown.getCause(), body);
    }
  }

  // Jackson, as it comes, reads a member left out as null, and takes null for any member and any
  // item of a list. WAITING, CREATED, VOIDED and PAGE hold each member of their objects' schemas,
  // each one the document requires, and null in each member whose schema takes null and in no
  // other, and the document takes no null item in any list they hold. So each member left out, null
  // in each other member and a null item in each list makes the answer one that can't be read.
  @Test
  void aMemberLeftOutOrANullWhereTheDocumentTakesNoneMakesTheAnswerOneThatCantBeRead()
      throws JsonProcessingException {
    cantBeRead(
        200,
        client -> client.getEnvelope(ID),
        broken(
            WAITING,
            List.of("", "/documents/0", "/recipients/0"),
            List.of("/documents", "/recipients")));
    cantBeRead(
        201,
        client -> client.createEnvelope("create-1", new CreateEnvelope()),
        broken(CREATED, List.of(""), List.of("/documents", "/recipients")));
    cantBeRead(
        200, client -> client.voidEnvelope(ID, "void-1"), broken(VOIDED, List.of(""), List.of()));
    cantBeRead(
        200,
        client -> client.listEnvelopes(null, null, null, null),
        broken(
            PAGE,
            List.of("", "/data/0"),
            List.of("/data", "/data/0/recipients", "/data/0/waiting_on")));
  }

  // An empty object, or the answer of another call, leaves out a member the call's own answer
  // requires, so the call can't read it.
  @Test
  void anEmptyObjectOrAnotherCallsAnswerCantBeRead() throws ApiException {
    cantBeRead(
        201,
        client -> client.createEnvelope("create-1", new CreateEnvelope()),
        List.of("{}", PAGE, VOIDED));
    cantBeRead(
        200, client -> client.voidEnvelope(ID, "void-1"), List.of("{}", WAITING, CREATED, PAGE));
    cantBeRead(
        200,
        client -> client.listEnvelopes(null, null, null, null),
        List.of("{}", WAITING, CREATED, VOIDED));
    cantBeRead(200, client -> client.getEnvelope(ID), List.of("{}", CREATED, VOIDED, PAGE));

    assertEquals(ID, clientOf(StandIn.answering(200, VOIDED)).voidEnvelope(ID, "void-1").getId());
  }

  @Test
  void aDateTimeInEachOfRfc3339sFormsIsReadAsTheInstantItNames() throws ApiException {
    Map<String, Instant> forms = new LinkedHashMap<>();
    forms.put("2026-12-10T21:12:16Z", Instant.parse("2026-12-10T21:12:16Z"));
    forms.put("2026-12-10t21:12:16z", Instant.parse("2026-12-10T21:12:16Z"));
    forms.put("2026-12-10T23:12:16.5+02:00", Instant.parse("2026-12-10T21:12:16.500Z"));
    forms.put(
        "2026-12-10T16:12:16.123456789-05:00", Instant.parse("2026-12-10T21:12:16.123456789Z"));

    for (Map.Entry<String, Instant> form : forms.entrySet()) {
      String body =
          WAITING.replace(
              "\"created_at\":\"" + AT + "\"", "\"created_at\":\"" + form.getKey() + "\"");

      Envelope envelope = clientOf(StandIn.answering(200, body)).getEnvelope(ID);

      assertEquals(form.getValue(), envelope.getCreatedAt().toInstant(), form.getKey());
    }
  }

  @Test
  void theNewRolesAndFieldsAreSentAsTheDocumentTakesThem() throws Exception {
    Contract document = Contract.load();
    Contract.Operation create =
        document.offered().stream()
            .filter(operation -> operation.id.equals("createEnvelope"))
            .findFirst()
            .orElseThrow();
    CreateEnvelope envelope =
        ApiClient.createDefaultObjectMapper()
            .readValue(create.requestExample, CreateEnvelope.class)
            .addRecipientsItem(
                new CreateEnvelopeRecipientsInner()
                    .name("Sam Okafor")
                    .email("sam.okafor@example.com")
                    .role("approver"))
            .addRecipientsItem(
                new CreateEnvelopeRecipientsInner()
                    .name("Lee Chen")
                    .email("lee.chen@example.com")
                    .hostEmail("maya@example.com"))
            .addFieldsItem(field("checkbox"))
            .addFieldsItem(
                field("attachment")
                    .label("Proof of funds")
                    .shownWhen(new CreateEnvelopeFieldsInnerShownWhen().field(2L).checked(true)));
    CreateEnvelopeFromTemplate fromTemplate =
        new CreateEnvelopeFromTemplate()
            .addRecipientsItem(
                new CreateEnvelopeFromTemplateRecipientsInner()
                    .name("Lee Chen")
                    .email("lee.chen@example.com")
                    .hostEmail("maya@example.com"));
    StandIn standIn = StandIn.answering(201, CREATED);

    clientOf(standIn).createEnvelope("create-1", envelope);
    clientOf(standIn).createEnvelopeFromTemplate(ID, "template-1", fromTemplate);

    JsonNode created = sent(standIn, 0);
    assertEquals("approver", created.at("/recipients/1/role").textValue());
    assertEquals("maya@example.com", created.at("/recipients/2/host_email").textValue());
    assertEquals("attachment", created.at("/fields/2/kind").textValue());
    assertEquals("Proof of funds", created.at("/fields/2/label").textValue());
    assertEquals(2, created.at("/fields/2/shown_when/field").intValue());
    assertTrue(created.at("/fields/2/shown_when/checked").booleanValue());
    assertEquals("maya@example.com", sent(standIn, 1).at("/recipients/0/host_email").textValue());
    assertEquals(
        List.of(),
        document.readRequest(standIn.requests.get(0), XipSign.API_VERSION).refused);
  }

  @Test
  void anApproverAHostAndAHandOffAreRead() throws ApiException {
    String body =
        WAITING
            .replace("\"role\":\"signer\"", "\"role\":\"approver\"")
            .replace("\"status\":\"opened\"", "\"status\":\"handed_off\"")
            .replace("\"host_email\":null", "\"host_email\":\"maya@example.com\"")
            .replace("\"approved_at\":null", "\"approved_at\":\"" + AT + "\"")
            .replace("\"handed_off_at\":null", "\"handed_off_at\":\"" + AT + "\"")
            .replace("\"handed_off_to\":null", "\"handed_off_to\":\"" + ID + "\"");

    EnvelopeRecipientsInner read =
        clientOf(StandIn.answering(200, body)).getEnvelope(ID).getRecipients().get(0);

    assertEquals("approver", read.getRole());
    assertEquals("handed_off", read.getStatus());
    assertEquals("maya@example.com", read.getHostEmail());
    assertEquals(Instant.parse(AT), read.getApprovedAt().toInstant());
    assertEquals(Instant.parse(AT), read.getHandedOffAt().toInstant());
    assertEquals(ID, read.getHandedOffTo());
  }

  @Test
  void aRoleARecipientsStatusAndAnErrorCodeAddedLaterAreRead() throws ApiException {
    String body =
        WAITING
            .replace("\"role\":\"signer\"", "\"role\":\"witness\"")
            .replace("\"status\":\"opened\"", "\"status\":\"delegated\"");
    String refusal =
        "{\"error\":{\"code\":\"recipient_moved\",\"message\":\"stand-in\","
            + "\"request_id\":\"" + ID + "\"}}";

    EnvelopeRecipientsInner read =
        clientOf(StandIn.answering(200, body)).getEnvelope(ID).getRecipients().get(0);
    ApiException thrown =
        assertThrows(
            ApiException.class, () -> clientOf(StandIn.answering(409, refusal)).getEnvelope(ID));

    assertEquals("witness", read.getRole());
    assertEquals("delegated", read.getStatus());
    assertEquals("recipient_moved", XipSign.refusal(thrown).orElseThrow().getError().getCode());
  }
}
