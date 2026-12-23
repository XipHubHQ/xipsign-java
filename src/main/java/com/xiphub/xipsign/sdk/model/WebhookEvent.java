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
import com.xiphub.xipsign.sdk.model.Envelope;
import java.time.OffsetDateTime;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  WebhookEvent.JSON_PROPERTY_ID,
  WebhookEvent.JSON_PROPERTY_TYPE,
  WebhookEvent.JSON_PROPERTY_API_VERSION,
  WebhookEvent.JSON_PROPERTY_CREATED_AT,
  WebhookEvent.JSON_PROPERTY_DATA,
  WebhookEvent.JSON_PROPERTY_RECIPIENT_ID
})
public class WebhookEvent {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_TYPE = "type";
  @jakarta.annotation.Nonnull
  private String type;

  public static final String JSON_PROPERTY_API_VERSION = "api_version";
  @jakarta.annotation.Nonnull
  private String apiVersion;

  public static final String JSON_PROPERTY_CREATED_AT = "created_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime createdAt;

  public static final String JSON_PROPERTY_DATA = "data";
  @jakarta.annotation.Nonnull
  private Envelope data;

  public static final String JSON_PROPERTY_RECIPIENT_ID = "recipient_id";
  @jakarta.annotation.Nullable
  private String recipientId;

  public WebhookEvent() { 
  }

  public WebhookEvent id(@jakarta.annotation.Nonnull String id) {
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


  public WebhookEvent type(@jakarta.annotation.Nonnull String type) {
    this.type = type;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getType() {
    return type;
  }


  @JsonProperty(value = JSON_PROPERTY_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setType(@jakarta.annotation.Nonnull String type) {
    this.type = type;
  }


  public WebhookEvent apiVersion(@jakarta.annotation.Nonnull String apiVersion) {
    this.apiVersion = apiVersion;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_API_VERSION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getApiVersion() {
    return apiVersion;
  }


  @JsonProperty(value = JSON_PROPERTY_API_VERSION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setApiVersion(@jakarta.annotation.Nonnull String apiVersion) {
    this.apiVersion = apiVersion;
  }


  public WebhookEvent createdAt(@jakarta.annotation.Nonnull OffsetDateTime createdAt) {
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


  public WebhookEvent data(@jakarta.annotation.Nonnull Envelope data) {
    this.data = data;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DATA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Envelope getData() {
    return data;
  }


  @JsonProperty(value = JSON_PROPERTY_DATA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setData(@jakarta.annotation.Nonnull Envelope data) {
    this.data = data;
  }


  public WebhookEvent recipientId(@jakarta.annotation.Nullable String recipientId) {
    this.recipientId = recipientId;
    return this;
  }

  /**
   * The recipient whose turn the event tells of: recipient.signed, recipient.approved and recipient.handed_off each carry one, in their data. It is kept here, beside data, when the event is written out.
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_RECIPIENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getRecipientId() {
    return recipientId;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENT_ID, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setRecipientId(@jakarta.annotation.Nullable String recipientId) {
    this.recipientId = recipientId;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    WebhookEvent webhookEvent = (WebhookEvent) o;
    return Objects.equals(this.id, webhookEvent.id) &&
        Objects.equals(this.type, webhookEvent.type) &&
        Objects.equals(this.apiVersion, webhookEvent.apiVersion) &&
        Objects.equals(this.createdAt, webhookEvent.createdAt) &&
        Objects.equals(this.data, webhookEvent.data) &&
        Objects.equals(this.recipientId, webhookEvent.recipientId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, type, apiVersion, createdAt, data, recipientId);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class WebhookEvent {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
    sb.append("    apiVersion: ").append(toIndentedString(apiVersion)).append("\n");
    sb.append("    createdAt: ").append(toIndentedString(createdAt)).append("\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    recipientId: ").append(toIndentedString(recipientId)).append("\n");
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

