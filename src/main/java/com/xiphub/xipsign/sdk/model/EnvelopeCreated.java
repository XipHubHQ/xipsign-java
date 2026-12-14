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
import com.xiphub.xipsign.sdk.model.EnvelopeCreatedDocumentsInner;
import com.xiphub.xipsign.sdk.model.EnvelopeCreatedRecipientsInner;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  EnvelopeCreated.JSON_PROPERTY_ID,
  EnvelopeCreated.JSON_PROPERTY_STATUS,
  EnvelopeCreated.JSON_PROPERTY_ROUTING,
  EnvelopeCreated.JSON_PROPERTY_EXPIRES_AT,
  EnvelopeCreated.JSON_PROPERTY_DOCUMENTS,
  EnvelopeCreated.JSON_PROPERTY_RECIPIENTS
})
public class EnvelopeCreated {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_STATUS = "status";
  @jakarta.annotation.Nonnull
  private String status;

  public static final String JSON_PROPERTY_ROUTING = "routing";
  @jakarta.annotation.Nonnull
  private String routing;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime expiresAt;

  public static final String JSON_PROPERTY_DOCUMENTS = "documents";
  @jakarta.annotation.Nonnull
  private List<EnvelopeCreatedDocumentsInner> documents = new ArrayList<>();

  public static final String JSON_PROPERTY_RECIPIENTS = "recipients";
  @jakarta.annotation.Nonnull
  private List<EnvelopeCreatedRecipientsInner> recipients = new ArrayList<>();

  public EnvelopeCreated() { 
  }

  public EnvelopeCreated id(@jakarta.annotation.Nonnull String id) {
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


  public EnvelopeCreated status(@jakarta.annotation.Nonnull String status) {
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


  public EnvelopeCreated routing(@jakarta.annotation.Nonnull String routing) {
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


  public EnvelopeCreated expiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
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


  public EnvelopeCreated documents(@jakarta.annotation.Nonnull List<EnvelopeCreatedDocumentsInner> documents) {
    this.documents = documents;
    return this;
  }

  public EnvelopeCreated addDocumentsItem(EnvelopeCreatedDocumentsInner documentsItem) {
    if (this.documents == null) {
      this.documents = new ArrayList<>();
    }
    this.documents.add(documentsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EnvelopeCreatedDocumentsInner> getDocuments() {
    return documents;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDocuments(@jakarta.annotation.Nonnull List<EnvelopeCreatedDocumentsInner> documents) {
    this.documents = documents;
  }


  public EnvelopeCreated recipients(@jakarta.annotation.Nonnull List<EnvelopeCreatedRecipientsInner> recipients) {
    this.recipients = recipients;
    return this;
  }

  public EnvelopeCreated addRecipientsItem(EnvelopeCreatedRecipientsInner recipientsItem) {
    if (this.recipients == null) {
      this.recipients = new ArrayList<>();
    }
    this.recipients.add(recipientsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<EnvelopeCreatedRecipientsInner> getRecipients() {
    return recipients;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipients(@jakarta.annotation.Nonnull List<EnvelopeCreatedRecipientsInner> recipients) {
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
    EnvelopeCreated envelopeCreated = (EnvelopeCreated) o;
    return Objects.equals(this.id, envelopeCreated.id) &&
        Objects.equals(this.status, envelopeCreated.status) &&
        Objects.equals(this.routing, envelopeCreated.routing) &&
        Objects.equals(this.expiresAt, envelopeCreated.expiresAt) &&
        Objects.equals(this.documents, envelopeCreated.documents) &&
        Objects.equals(this.recipients, envelopeCreated.recipients);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, status, routing, expiresAt, documents, recipients);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnvelopeCreated {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    routing: ").append(toIndentedString(routing)).append("\n");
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

