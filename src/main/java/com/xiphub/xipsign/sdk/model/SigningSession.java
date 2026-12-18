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
import java.time.OffsetDateTime;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningSession.JSON_PROPERTY_ID,
  SigningSession.JSON_PROPERTY_ENVELOPE_ID,
  SigningSession.JSON_PROPERTY_RECIPIENT_ID,
  SigningSession.JSON_PROPERTY_ORIGIN,
  SigningSession.JSON_PROPERTY_EMBED_URL,
  SigningSession.JSON_PROPERTY_EXPIRES_AT
})
public class SigningSession {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_ENVELOPE_ID = "envelope_id";
  @jakarta.annotation.Nonnull
  private String envelopeId;

  public static final String JSON_PROPERTY_RECIPIENT_ID = "recipient_id";
  @jakarta.annotation.Nonnull
  private String recipientId;

  public static final String JSON_PROPERTY_ORIGIN = "origin";
  @jakarta.annotation.Nonnull
  private String origin;

  public static final String JSON_PROPERTY_EMBED_URL = "embed_url";
  @jakarta.annotation.Nullable
  private String embedUrl;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime expiresAt;

  public SigningSession() { 
  }

  public SigningSession id(@jakarta.annotation.Nonnull String id) {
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


  public SigningSession envelopeId(@jakarta.annotation.Nonnull String envelopeId) {
    this.envelopeId = envelopeId;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ENVELOPE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEnvelopeId() {
    return envelopeId;
  }


  @JsonProperty(value = JSON_PROPERTY_ENVELOPE_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEnvelopeId(@jakarta.annotation.Nonnull String envelopeId) {
    this.envelopeId = envelopeId;
  }


  public SigningSession recipientId(@jakarta.annotation.Nonnull String recipientId) {
    this.recipientId = recipientId;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRecipientId() {
    return recipientId;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipientId(@jakarta.annotation.Nonnull String recipientId) {
    this.recipientId = recipientId;
  }


  public SigningSession origin(@jakarta.annotation.Nonnull String origin) {
    this.origin = origin;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ORIGIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getOrigin() {
    return origin;
  }


  @JsonProperty(value = JSON_PROPERTY_ORIGIN, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOrigin(@jakarta.annotation.Nonnull String origin) {
    this.origin = origin;
  }


  public SigningSession embedUrl(@jakarta.annotation.Nullable String embedUrl) {
    this.embedUrl = embedUrl;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_EMBED_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEmbedUrl() {
    return embedUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_EMBED_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEmbedUrl(@jakarta.annotation.Nullable String embedUrl) {
    this.embedUrl = embedUrl;
  }


  public SigningSession expiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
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
    SigningSession signingSession = (SigningSession) o;
    return Objects.equals(this.id, signingSession.id) &&
        Objects.equals(this.envelopeId, signingSession.envelopeId) &&
        Objects.equals(this.recipientId, signingSession.recipientId) &&
        Objects.equals(this.origin, signingSession.origin) &&
        Objects.equals(this.embedUrl, signingSession.embedUrl) &&
        Objects.equals(this.expiresAt, signingSession.expiresAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, envelopeId, recipientId, origin, embedUrl, expiresAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningSession {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    envelopeId: ").append(toIndentedString(envelopeId)).append("\n");
    sb.append("    recipientId: ").append(toIndentedString(recipientId)).append("\n");
    sb.append("    origin: ").append(toIndentedString(origin)).append("\n");
    sb.append("    embedUrl: ").append("*").append("\n");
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

