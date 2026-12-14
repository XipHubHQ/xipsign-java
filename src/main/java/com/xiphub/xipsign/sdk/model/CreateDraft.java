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
import com.xiphub.xipsign.sdk.model.CreateDraftDocumentsInner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  CreateDraft.JSON_PROPERTY_SENDER_EMAIL,
  CreateDraft.JSON_PROPERTY_DOCUMENTS
})
public class CreateDraft {
  public static final String JSON_PROPERTY_SENDER_EMAIL = "sender_email";
  @jakarta.annotation.Nonnull
  private String senderEmail;

  public static final String JSON_PROPERTY_DOCUMENTS = "documents";
  @jakarta.annotation.Nonnull
  private List<CreateDraftDocumentsInner> documents = new ArrayList<>();

  public CreateDraft() { 
  }

  public CreateDraft senderEmail(@jakarta.annotation.Nonnull String senderEmail) {
    this.senderEmail = senderEmail;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SENDER_EMAIL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSenderEmail() {
    return senderEmail;
  }


  @JsonProperty(value = JSON_PROPERTY_SENDER_EMAIL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSenderEmail(@jakarta.annotation.Nonnull String senderEmail) {
    this.senderEmail = senderEmail;
  }


  public CreateDraft documents(@jakarta.annotation.Nonnull List<CreateDraftDocumentsInner> documents) {
    this.documents = documents;
    return this;
  }

  public CreateDraft addDocumentsItem(CreateDraftDocumentsInner documentsItem) {
    if (this.documents == null) {
      this.documents = new ArrayList<>();
    }
    this.documents.add(documentsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<CreateDraftDocumentsInner> getDocuments() {
    return documents;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCUMENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDocuments(@jakarta.annotation.Nonnull List<CreateDraftDocumentsInner> documents) {
    this.documents = documents;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateDraft createDraft = (CreateDraft) o;
    return Objects.equals(this.senderEmail, createDraft.senderEmail) &&
        Objects.equals(this.documents, createDraft.documents);
  }

  @Override
  public int hashCode() {
    return Objects.hash(senderEmail, documents);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateDraft {\n");
    sb.append("    senderEmail: ").append(toIndentedString(senderEmail)).append("\n");
    sb.append("    documents: ").append(toIndentedString(documents)).append("\n");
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

