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
import com.xiphub.xipsign.sdk.model.EnvelopeDocumentsInner;
import com.xiphub.xipsign.sdk.model.EnvelopeRecipientsInner;
import com.xiphub.xipsign.sdk.model.EnvelopeSealFailure;
import com.xiphub.xipsign.sdk.model.EnvelopeSealedCopy;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  Envelope.JSON_PROPERTY_ID,
  Envelope.JSON_PROPERTY_TITLE,
  Envelope.JSON_PROPERTY_STATUS,
  Envelope.JSON_PROPERTY_SEAL_FAILURE,
  Envelope.JSON_PROPERTY_SEALED_COPY,
  Envelope.JSON_PROPERTY_ROUTING,
  Envelope.JSON_PROPERTY_CREATED_AT,
  Envelope.JSON_PROPERTY_EXPIRES_AT,
  Envelope.JSON_PROPERTY_DOCUMENTS,
  Envelope.JSON_PROPERTY_RECIPIENTS
})
public class Envelope {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_TITLE = "title";
  @jakarta.annotation.Nonnull
  private String title;

  public static final String JSON_PROPERTY_STATUS = "status";
  @jakarta.annotation.Nonnull
  private String status;

  public static final String JSON_PROPERTY_SEAL_FAILURE = "seal_failure";
  @jakarta.annotation.Nullable
  private EnvelopeSealFailure sealFailure;

  public static final String JSON_PROPERTY_SEALED_COPY = "sealed_copy";
  @jakarta.annotation.Nullable
  private EnvelopeSealedCopy sealedCopy;

  public static final String JSON_PROPERTY_ROUTING = "routing";
  @jakarta.annotation.Nonnull
  private String routing;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime expiresAt;

  public static final String JSON_PROPERTY_DOCUMENTS = "documents";
  @jakarta.annotation.Nonnull
  private List<EnvelopeDocumentsInner> documents = new ArrayList<>();

  public static final String JSON_PROPERTY_RECIPIENTS = "recipients";
  @jakarta.annotation.Nonnull
  private List<EnvelopeRecipientsInner> recipients = new ArrayList<>();

  public Envelope() { 
  }

  public Envelope id(@jakarta.annotation.Nonnull String id) {
    this.id = id;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getId() {
    return id;
  }


  @JsonProperty(value = JSON_PROPERTY_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setId(@jakarta.annotation.Nonnull String id) {
    this.id = id;
  }


  public Envelope title(@jakarta.annotation.Nonnull String title) {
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


  public Envelope status(@jakarta.annotation.Nonnull String status) {
    this.status = status;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(@jakarta.annotation.Nonnull String status) {
    this.status = status;
  }


  public Envelope sealFailure(@jakarta.annotation.Nullable EnvelopeSealFailure sealFailure) {
    this.sealFailure = sealFailure;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SEAL_FAILURE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EnvelopeSealFailure getSealFailure() {
    return sealFailure;
  }


  @JsonProperty(value = JSON_PROPERTY_SEAL_FAILURE, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSealFailure(@jakarta.annotation.Nullable EnvelopeSealFailure sealFailure) {
    this.sealFailure = sealFailure;
  }


  public Envelope sealedCopy(@jakarta.annotation.Nullable EnvelopeSealedCopy sealedCopy) {
    this.sealedCopy = sealedCopy;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SEALED_COPY, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public EnvelopeSealedCopy getSealedCopy() {
    return sealedCopy;
  }


  @JsonProperty(value = JSON_PROPERTY_SEALED_COPY, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSealedCopy(@jakarta.annotation.Nullable EnvelopeSealedCopy sealedCopy) {
    this.sealedCopy = sealedCopy;
  }


  public Envelope routing(@jakarta.annotation.Nonnull String routing) {
    this.routing = routing;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ROUTING, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRouting() {
    return routing;
  }


  @JsonProperty(value = JSON_PROPERTY_ROUTING, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRouting(@jakarta.annotation.Nonnull String routing) {
    this.routing = routing;
  }


  public Envelope createdAt(@jakarta.annotation.Nonnull OffsetDateTime createdAt) {
    this.createdAt = createdAt;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CREATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getCreatedAt() {
    return createdAt;
  }


  @JsonProperty(value = JSON_PROPERTY_CREATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCreatedAt(@jakarta.annotation.Nonnull OffsetDateTime createdAt) {
    this.createdAt = createdAt;
  }


  public Envelope expiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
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


  public Envelope documents(@jakarta.annotation.Nonnull List<EnvelopeDocumentsInner> documents) {
    this.documents = documents;
    return this;
  }

  public Envelope addDocumentsItem(EnvelopeDocumentsInner documentsItem) {
    if (this.documents == null) {
      this.documents = new ArrayList<>();
    }
    this.documents.add(documentsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EnvelopeDocumentsInner> getDocuments() {
    return documents;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDocuments(@jakarta.annotation.Nonnull List<EnvelopeDocumentsInner> documents) {
    this.documents = documents;
  }


  public Envelope recipients(@jakarta.annotation.Nonnull List<EnvelopeRecipientsInner> recipients) {
    this.recipients = recipients;
    return this;
  }

  public Envelope addRecipientsItem(EnvelopeRecipientsInner recipientsItem) {
    if (this.recipients == null) {
      this.recipients = new ArrayList<>();
    }
    this.recipients.add(recipientsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EnvelopeRecipientsInner> getRecipients() {
    return recipients;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipients(@jakarta.annotation.Nonnull List<EnvelopeRecipientsInner> recipients) {
    this.recipients = recipients;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Envelope envelope = (Envelope) o;
    return Objects.equals(this.id, envelope.id) &&
        Objects.equals(this.title, envelope.title) &&
        Objects.equals(this.status, envelope.status) &&
        Objects.equals(this.sealFailure, envelope.sealFailure) &&
        Objects.equals(this.sealedCopy, envelope.sealedCopy) &&
        Objects.equals(this.routing, envelope.routing) &&
        Objects.equals(this.createdAt, envelope.createdAt) &&
        Objects.equals(this.expiresAt, envelope.expiresAt) &&
        Objects.equals(this.documents, envelope.documents) &&
        Objects.equals(this.recipients, envelope.recipients);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, status, sealFailure, sealedCopy, routing, createdAt, expiresAt, documents, recipients);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Envelope {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    sealFailure: ").append(toIndentedString(sealFailure)).append("\n");
    sb.append("    sealedCopy: ").append(toIndentedString(sealedCopy)).append("\n");
    sb.append("    routing: ").append(toIndentedString(routing)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    expiresAt: ").append(toIndentedString(expiresAt)).append("\n");
    sb.append("    documents: ").append(toIndentedString(documents)).append("\n");
    sb.append("    recipients: ").append(toIndentedString(recipients)).append("\n");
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

