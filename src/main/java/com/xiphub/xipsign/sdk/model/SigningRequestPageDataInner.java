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
import com.xiphub.xipsign.sdk.model.SigningRequestPageDataInnerSender;
import java.time.OffsetDateTime;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningRequestPageDataInner.JSON_PROPERTY_ID,
  SigningRequestPageDataInner.JSON_PROPERTY_TITLE,
  SigningRequestPageDataInner.JSON_PROPERTY_SENDER,
  SigningRequestPageDataInner.JSON_PROPERTY_EXPIRES_AT
})
public class SigningRequestPageDataInner {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_TITLE = "title";
  @jakarta.annotation.Nonnull
  private String title;

  public static final String JSON_PROPERTY_SENDER = "sender";
  @jakarta.annotation.Nonnull
  private SigningRequestPageDataInnerSender sender;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime expiresAt;

  public SigningRequestPageDataInner() { 
  }

  public SigningRequestPageDataInner id(@jakarta.annotation.Nonnull String id) {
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


  public SigningRequestPageDataInner title(@jakarta.annotation.Nonnull String title) {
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


  public SigningRequestPageDataInner sender(@jakarta.annotation.Nonnull SigningRequestPageDataInnerSender sender) {
    this.sender = sender;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SENDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestPageDataInnerSender getSender() {
    return sender;
  }


  @JsonProperty(value = JSON_PROPERTY_SENDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSender(@jakarta.annotation.Nonnull SigningRequestPageDataInnerSender sender) {
    this.sender = sender;
  }


  public SigningRequestPageDataInner expiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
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
    SigningRequestPageDataInner signingRequestPageDataInner = (SigningRequestPageDataInner) o;
    return Objects.equals(this.id, signingRequestPageDataInner.id) &&
        Objects.equals(this.title, signingRequestPageDataInner.title) &&
        Objects.equals(this.sender, signingRequestPageDataInner.sender) &&
        Objects.equals(this.expiresAt, signingRequestPageDataInner.expiresAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, sender, expiresAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestPageDataInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    sender: ").append(toIndentedString(sender)).append("\n");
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

