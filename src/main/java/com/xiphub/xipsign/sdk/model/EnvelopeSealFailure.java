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
  EnvelopeSealFailure.JSON_PROPERTY_CODE,
  EnvelopeSealFailure.JSON_PROPERTY_FAILED_AT
})
public class EnvelopeSealFailure {
  public static final String JSON_PROPERTY_CODE = "code";
  @jakarta.annotation.Nonnull
  private String code;

  public static final String JSON_PROPERTY_FAILED_AT = "failed_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime failedAt;

  public EnvelopeSealFailure() { 
  }

  public EnvelopeSealFailure code(@jakarta.annotation.Nonnull String code) {
    this.code = code;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCode() {
    return code;
  }


  @JsonProperty(value = JSON_PROPERTY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCode(@jakarta.annotation.Nonnull String code) {
    this.code = code;
  }


  public EnvelopeSealFailure failedAt(@jakarta.annotation.Nonnull OffsetDateTime failedAt) {
    this.failedAt = failedAt;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_FAILED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getFailedAt() {
    return failedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_FAILED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFailedAt(@jakarta.annotation.Nonnull OffsetDateTime failedAt) {
    this.failedAt = failedAt;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EnvelopeSealFailure envelopeSealFailure = (EnvelopeSealFailure) o;
    return Objects.equals(this.code, envelopeSealFailure.code) &&
        Objects.equals(this.failedAt, envelopeSealFailure.failedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, failedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnvelopeSealFailure {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    failedAt: ").append(toIndentedString(failedAt)).append("\n");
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

