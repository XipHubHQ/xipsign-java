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
  EnvelopeSealedCopy.JSON_PROPERTY_SIZE_BYTES,
  EnvelopeSealedCopy.JSON_PROPERTY_SHA256,
  EnvelopeSealedCopy.JSON_PROPERTY_SEALED_AT
})
public class EnvelopeSealedCopy {
  public static final String JSON_PROPERTY_SIZE_BYTES = "size_bytes";
  @jakarta.annotation.Nonnull
  private Long sizeBytes;

  public static final String JSON_PROPERTY_SHA256 = "sha256";
  @jakarta.annotation.Nonnull
  private String sha256;

  public static final String JSON_PROPERTY_SEALED_AT = "sealed_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime sealedAt;

  public EnvelopeSealedCopy() { 
  }

  public EnvelopeSealedCopy sizeBytes(@jakarta.annotation.Nonnull Long sizeBytes) {
    this.sizeBytes = sizeBytes;
    return this;
  }

  /**
   * minimum: 0
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SIZE_BYTES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getSizeBytes() {
    return sizeBytes;
  }


  @JsonProperty(value = JSON_PROPERTY_SIZE_BYTES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSizeBytes(@jakarta.annotation.Nonnull Long sizeBytes) {
    this.sizeBytes = sizeBytes;
  }


  public EnvelopeSealedCopy sha256(@jakarta.annotation.Nonnull String sha256) {
    this.sha256 = sha256;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SHA256, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getSha256() {
    return sha256;
  }


  @JsonProperty(value = JSON_PROPERTY_SHA256, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSha256(@jakarta.annotation.Nonnull String sha256) {
    this.sha256 = sha256;
  }


  public EnvelopeSealedCopy sealedAt(@jakarta.annotation.Nonnull OffsetDateTime sealedAt) {
    this.sealedAt = sealedAt;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SEALED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getSealedAt() {
    return sealedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_SEALED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSealedAt(@jakarta.annotation.Nonnull OffsetDateTime sealedAt) {
    this.sealedAt = sealedAt;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EnvelopeSealedCopy envelopeSealedCopy = (EnvelopeSealedCopy) o;
    return Objects.equals(this.sizeBytes, envelopeSealedCopy.sizeBytes) &&
        Objects.equals(this.sha256, envelopeSealedCopy.sha256) &&
        Objects.equals(this.sealedAt, envelopeSealedCopy.sealedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sizeBytes, sha256, sealedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnvelopeSealedCopy {\n");
    sb.append("    sizeBytes: ").append(toIndentedString(sizeBytes)).append("\n");
    sb.append("    sha256: ").append(toIndentedString(sha256)).append("\n");
    sb.append("    sealedAt: ").append(toIndentedString(sealedAt)).append("\n");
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

