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
  DraftCreated.JSON_PROPERTY_ID,
  DraftCreated.JSON_PROPERTY_PREPARE_URL,
  DraftCreated.JSON_PROPERTY_EXPIRES_AT
})
public class DraftCreated {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_PREPARE_URL = "prepare_url";
  @jakarta.annotation.Nullable
  private String prepareUrl;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime expiresAt;

  public DraftCreated() { 
  }

  public DraftCreated id(@jakarta.annotation.Nonnull String id) {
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


  public DraftCreated prepareUrl(@jakarta.annotation.Nullable String prepareUrl) {
    this.prepareUrl = prepareUrl;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PREPARE_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPrepareUrl() {
    return prepareUrl;
  }


  @JsonProperty(value = JSON_PROPERTY_PREPARE_URL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPrepareUrl(@jakarta.annotation.Nullable String prepareUrl) {
    this.prepareUrl = prepareUrl;
  }


  public DraftCreated expiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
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
    DraftCreated draftCreated = (DraftCreated) o;
    return Objects.equals(this.id, draftCreated.id) &&
        Objects.equals(this.prepareUrl, draftCreated.prepareUrl) &&
        Objects.equals(this.expiresAt, draftCreated.expiresAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, prepareUrl, expiresAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class DraftCreated {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    prepareUrl: ").append("*").append("\n");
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

