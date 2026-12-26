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
import com.xiphub.xipsign.sdk.model.SigningRequestDocumentsInner;
import com.xiphub.xipsign.sdk.model.SigningRequestEnvelope;
import com.xiphub.xipsign.sdk.model.SigningRequestFieldsInner;
import com.xiphub.xipsign.sdk.model.SigningRequestFilledInner;
import com.xiphub.xipsign.sdk.model.SigningRequestRecipient;
import com.xiphub.xipsign.sdk.model.SigningRequestSender;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningRequest.JSON_PROPERTY_ENVELOPE,
  SigningRequest.JSON_PROPERTY_SENDER,
  SigningRequest.JSON_PROPERTY_RECIPIENT,
  SigningRequest.JSON_PROPERTY_FIELDS,
  SigningRequest.JSON_PROPERTY_DOCUMENTS,
  SigningRequest.JSON_PROPERTY_FILLED
})
public class SigningRequest {
  public static final String JSON_PROPERTY_ENVELOPE = "envelope";
  @jakarta.annotation.Nonnull
  private SigningRequestEnvelope envelope;

  public static final String JSON_PROPERTY_SENDER = "sender";
  @jakarta.annotation.Nonnull
  private SigningRequestSender sender;

  public static final String JSON_PROPERTY_RECIPIENT = "recipient";
  @jakarta.annotation.Nonnull
  private SigningRequestRecipient recipient;

  public static final String JSON_PROPERTY_FIELDS = "fields";
  @jakarta.annotation.Nonnull
  private List<SigningRequestFieldsInner> fields = new ArrayList<>();

  public static final String JSON_PROPERTY_DOCUMENTS = "documents";
  @jakarta.annotation.Nonnull
  private List<SigningRequestDocumentsInner> documents = new ArrayList<>();

  public static final String JSON_PROPERTY_FILLED = "filled";
  @jakarta.annotation.Nonnull
  private List<SigningRequestFilledInner> filled = new ArrayList<>();

  public SigningRequest() { 
  }

  public SigningRequest envelope(@jakarta.annotation.Nonnull SigningRequestEnvelope envelope) {
    this.envelope = envelope;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ENVELOPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestEnvelope getEnvelope() {
    return envelope;
  }


  @JsonProperty(value = JSON_PROPERTY_ENVELOPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEnvelope(@jakarta.annotation.Nonnull SigningRequestEnvelope envelope) {
    this.envelope = envelope;
  }


  public SigningRequest sender(@jakarta.annotation.Nonnull SigningRequestSender sender) {
    this.sender = sender;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SENDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestSender getSender() {
    return sender;
  }


  @JsonProperty(value = JSON_PROPERTY_SENDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSender(@jakarta.annotation.Nonnull SigningRequestSender sender) {
    this.sender = sender;
  }


  public SigningRequest recipient(@jakarta.annotation.Nonnull SigningRequestRecipient recipient) {
    this.recipient = recipient;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestRecipient getRecipient() {
    return recipient;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipient(@jakarta.annotation.Nonnull SigningRequestRecipient recipient) {
    this.recipient = recipient;
  }


  public SigningRequest fields(@jakarta.annotation.Nonnull List<SigningRequestFieldsInner> fields) {
    this.fields = fields;
    return this;
  }

  public SigningRequest addFieldsItem(SigningRequestFieldsInner fieldsItem) {
    if (this.fields == null) {
      this.fields = new ArrayList<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SigningRequestFieldsInner> getFields() {
    return fields;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFields(@jakarta.annotation.Nonnull List<SigningRequestFieldsInner> fields) {
    this.fields = fields;
  }


  public SigningRequest documents(@jakarta.annotation.Nonnull List<SigningRequestDocumentsInner> documents) {
    this.documents = documents;
    return this;
  }

  public SigningRequest addDocumentsItem(SigningRequestDocumentsInner documentsItem) {
    if (this.documents == null) {
      this.documents = new ArrayList<>();
    }
    this.documents.add(documentsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SigningRequestDocumentsInner> getDocuments() {
    return documents;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDocuments(@jakarta.annotation.Nonnull List<SigningRequestDocumentsInner> documents) {
    this.documents = documents;
  }


  public SigningRequest filled(@jakarta.annotation.Nonnull List<SigningRequestFilledInner> filled) {
    this.filled = filled;
    return this;
  }

  public SigningRequest addFilledItem(SigningRequestFilledInner filledItem) {
    if (this.filled == null) {
      this.filled = new ArrayList<>();
    }
    this.filled.add(filledItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_FILLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SigningRequestFilledInner> getFilled() {
    return filled;
  }


  @JsonProperty(value = JSON_PROPERTY_FILLED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFilled(@jakarta.annotation.Nonnull List<SigningRequestFilledInner> filled) {
    this.filled = filled;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigningRequest signingRequest = (SigningRequest) o;
    return Objects.equals(this.envelope, signingRequest.envelope) &&
        Objects.equals(this.sender, signingRequest.sender) &&
        Objects.equals(this.recipient, signingRequest.recipient) &&
        Objects.equals(this.fields, signingRequest.fields) &&
        Objects.equals(this.documents, signingRequest.documents) &&
        Objects.equals(this.filled, signingRequest.filled);
  }

  @Override
  public int hashCode() {
    return Objects.hash(envelope, sender, recipient, fields, documents, filled);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequest {\n");
    sb.append("    envelope: ").append(toIndentedString(envelope)).append("\n");
    sb.append("    sender: ").append(toIndentedString(sender)).append("\n");
    sb.append("    recipient: ").append(toIndentedString(recipient)).append("\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    documents: ").append(toIndentedString(documents)).append("\n");
    sb.append("    filled: ").append(toIndentedString(filled)).append("\n");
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

