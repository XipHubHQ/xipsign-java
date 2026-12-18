/*
 * XipSign API
 *
 * The version of the OpenAPI document: 2026-09-26
 */


package com.xiphub.xipsign.sdk.model;

import java.util.Objects;
import java.util.Map;
import java.util.HashMap;
import java.util.Locale;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonValue;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeDocumentsInner;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFieldsInner;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeRecipientsInner;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  CreateEnvelope.JSON_PROPERTY_TITLE,
  CreateEnvelope.JSON_PROPERTY_DOCUMENTS,
  CreateEnvelope.JSON_PROPERTY_RECIPIENTS,
  CreateEnvelope.JSON_PROPERTY_ROUTING,
  CreateEnvelope.JSON_PROPERTY_FIELDS,
  CreateEnvelope.JSON_PROPERTY_EXPIRES_AT
})
public class CreateEnvelope {
  public static final String JSON_PROPERTY_TITLE = "title";
  @jakarta.annotation.Nonnull
  private String title;

  public static final String JSON_PROPERTY_DOCUMENTS = "documents";
  @jakarta.annotation.Nonnull
  private List<CreateEnvelopeDocumentsInner> documents = new ArrayList<>();

  public static final String JSON_PROPERTY_RECIPIENTS = "recipients";
  @jakarta.annotation.Nonnull
  private List<CreateEnvelopeRecipientsInner> recipients = new ArrayList<>();

  public static final String JSON_PROPERTY_ROUTING = "routing";
  @jakarta.annotation.Nullable
  private String routing = "in_order";

  public static final String JSON_PROPERTY_FIELDS = "fields";
  @jakarta.annotation.Nullable
  private List<CreateEnvelopeFieldsInner> fields = new ArrayList<>();

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime expiresAt;

  public CreateEnvelope() { 
  }

  public CreateEnvelope title(@jakarta.annotation.Nonnull String title) {
    this.title = title;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_TITLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTitle() {
    return title;
  }


  @JsonProperty(value = JSON_PROPERTY_TITLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTitle(@jakarta.annotation.Nonnull String title) {
    this.title = title;
  }


  public CreateEnvelope documents(@jakarta.annotation.Nonnull List<CreateEnvelopeDocumentsInner> documents) {
    this.documents = documents;
    return this;
  }

  public CreateEnvelope addDocumentsItem(CreateEnvelopeDocumentsInner documentsItem) {
    if (this.documents == null) {
      this.documents = new ArrayList<>();
    }
    this.documents.add(documentsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<CreateEnvelopeDocumentsInner> getDocuments() {
    return documents;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDocuments(@jakarta.annotation.Nonnull List<CreateEnvelopeDocumentsInner> documents) {
    this.documents = documents;
  }


  public CreateEnvelope recipients(@jakarta.annotation.Nonnull List<CreateEnvelopeRecipientsInner> recipients) {
    this.recipients = recipients;
    return this;
  }

  public CreateEnvelope addRecipientsItem(CreateEnvelopeRecipientsInner recipientsItem) {
    if (this.recipients == null) {
      this.recipients = new ArrayList<>();
    }
    this.recipients.add(recipientsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<CreateEnvelopeRecipientsInner> getRecipients() {
    return recipients;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipients(@jakarta.annotation.Nonnull List<CreateEnvelopeRecipientsInner> recipients) {
    this.recipients = recipients;
  }


  public CreateEnvelope routing(@jakarta.annotation.Nullable String routing) {
    this.routing = routing;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ROUTING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRouting() {
    return routing;
  }


  @JsonProperty(value = JSON_PROPERTY_ROUTING, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRouting(@jakarta.annotation.Nullable String routing) {
    this.routing = routing;
  }


  public CreateEnvelope fields(@jakarta.annotation.Nullable List<CreateEnvelopeFieldsInner> fields) {
    this.fields = fields;
    return this;
  }

  public CreateEnvelope addFieldsItem(CreateEnvelopeFieldsInner fieldsItem) {
    if (this.fields == null) {
      this.fields = new ArrayList<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<CreateEnvelopeFieldsInner> getFields() {
    return fields;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFields(@jakarta.annotation.Nullable List<CreateEnvelopeFieldsInner> fields) {
    this.fields = fields;
  }


  public CreateEnvelope expiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_EXPIRES_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getExpiresAt() {
    return expiresAt;
  }


  @JsonProperty(value = JSON_PROPERTY_EXPIRES_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setExpiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
    this.expiresAt = expiresAt;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateEnvelope createEnvelope = (CreateEnvelope) o;
    return Objects.equals(this.title, createEnvelope.title) &&
        Objects.equals(this.documents, createEnvelope.documents) &&
        Objects.equals(this.recipients, createEnvelope.recipients) &&
        Objects.equals(this.routing, createEnvelope.routing) &&
        Objects.equals(this.fields, createEnvelope.fields) &&
        Objects.equals(this.expiresAt, createEnvelope.expiresAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(title, documents, recipients, routing, fields, expiresAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateEnvelope {\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    documents: ").append(toIndentedString(documents)).append("\n");
    sb.append("    recipients: ").append(toIndentedString(recipients)).append("\n");
    sb.append("    routing: ").append(toIndentedString(routing)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

