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
  EnvelopeVoided.JSON_PROPERTY_ID,
  EnvelopeVoided.JSON_PROPERTY_STATUS,
  EnvelopeVoided.JSON_PROPERTY_VOIDED_AT
})
public class EnvelopeVoided {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_STATUS = "status";
  @jakarta.annotation.Nonnull
  private String status;

  public static final String JSON_PROPERTY_VOIDED_AT = "voided_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime voidedAt;

  public EnvelopeVoided() { 
  }

  public EnvelopeVoided id(@jakarta.annotation.Nonnull String id) {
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


  public EnvelopeVoided status(@jakarta.annotation.Nonnull String status) {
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


  public EnvelopeVoided voidedAt(@jakarta.annotation.Nonnull OffsetDateTime voidedAt) {
    this.voidedAt = voidedAt;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_VOIDED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getVoidedAt() {
    return voidedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_VOIDED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setVoidedAt(@jakarta.annotation.Nonnull OffsetDateTime voidedAt) {
    this.voidedAt = voidedAt;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EnvelopeVoided envelopeVoided = (EnvelopeVoided) o;
    return Objects.equals(this.id, envelopeVoided.id) &&
        Objects.equals(this.status, envelopeVoided.status) &&
        Objects.equals(this.voidedAt, envelopeVoided.voidedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, status, voidedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnvelopeVoided {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    voidedAt: ").append(toIndentedString(voidedAt)).append("\n");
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

