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
  SealedCopyDownload.JSON_PROPERTY_SIZE_BYTES,
  SealedCopyDownload.JSON_PROPERTY_SHA256,
  SealedCopyDownload.JSON_PROPERTY_SEALED_AT,
  SealedCopyDownload.JSON_PROPERTY_URL,
  SealedCopyDownload.JSON_PROPERTY_EXPIRES_AT
})
public class SealedCopyDownload {
  public static final String JSON_PROPERTY_SIZE_BYTES = "size_bytes";
  @jakarta.annotation.Nonnull
  private Long sizeBytes;

  public static final String JSON_PROPERTY_SHA256 = "sha256";
  @jakarta.annotation.Nonnull
  private String sha256;

  public static final String JSON_PROPERTY_SEALED_AT = "sealed_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime sealedAt;

  public static final String JSON_PROPERTY_URL = "url";
  @jakarta.annotation.Nonnull
  private String url;

  public static final String JSON_PROPERTY_EXPIRES_AT = "expires_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime expiresAt;

  public SealedCopyDownload() { 
  }

  public SealedCopyDownload sizeBytes(@jakarta.annotation.Nonnull Long sizeBytes) {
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


  public SealedCopyDownload sha256(@jakarta.annotation.Nonnull String sha256) {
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


  public SealedCopyDownload sealedAt(@jakarta.annotation.Nonnull OffsetDateTime sealedAt) {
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


  public SealedCopyDownload url(@jakarta.annotation.Nonnull String url) {
    this.url = url;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_URL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getUrl() {
    return url;
  }


  @JsonProperty(value = JSON_PROPERTY_URL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setUrl(@jakarta.annotation.Nonnull String url) {
    this.url = url;
  }


  public SealedCopyDownload expiresAt(@jakarta.annotation.Nonnull OffsetDateTime expiresAt) {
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
    SealedCopyDownload sealedCopyDownload = (SealedCopyDownload) o;
    return Objects.equals(this.sizeBytes, sealedCopyDownload.sizeBytes) &&
        Objects.equals(this.sha256, sealedCopyDownload.sha256) &&
        Objects.equals(this.sealedAt, sealedCopyDownload.sealedAt) &&
        Objects.equals(this.url, sealedCopyDownload.url) &&
        Objects.equals(this.expiresAt, sealedCopyDownload.expiresAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sizeBytes, sha256, sealedAt, url, expiresAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SealedCopyDownload {\n");
    sb.append("    sizeBytes: ").append(toIndentedString(sizeBytes)).append("\n");
    sb.append("    sha256: ").append(toIndentedString(sha256)).append("\n");
    sb.append("    sealedAt: ").append(toIndentedString(sealedAt)).append("\n");
    sb.append("    url: ").append("*").append("\n");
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

