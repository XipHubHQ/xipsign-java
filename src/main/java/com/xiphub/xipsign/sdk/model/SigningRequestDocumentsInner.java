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
import com.xiphub.xipsign.sdk.model.SigningRequestDocumentsInnerLink;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningRequestDocumentsInner.JSON_PROPERTY_ID,
  SigningRequestDocumentsInner.JSON_PROPERTY_NAME,
  SigningRequestDocumentsInner.JSON_PROPERTY_CONTENT_TYPE,
  SigningRequestDocumentsInner.JSON_PROPERTY_SIZE_BYTES,
  SigningRequestDocumentsInner.JSON_PROPERTY_SHA256,
  SigningRequestDocumentsInner.JSON_PROPERTY_LINK
})
public class SigningRequestDocumentsInner {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_NAME = "name";
  @jakarta.annotation.Nonnull
  private String name;

  public static final String JSON_PROPERTY_CONTENT_TYPE = "content_type";
  @jakarta.annotation.Nonnull
  private String contentType;

  public static final String JSON_PROPERTY_SIZE_BYTES = "size_bytes";
  @jakarta.annotation.Nonnull
  private Long sizeBytes;

  public static final String JSON_PROPERTY_SHA256 = "sha256";
  @jakarta.annotation.Nonnull
  private String sha256;

  public static final String JSON_PROPERTY_LINK = "link";
  @jakarta.annotation.Nonnull
  private SigningRequestDocumentsInnerLink link;

  public SigningRequestDocumentsInner() { 
  }

  public SigningRequestDocumentsInner id(@jakarta.annotation.Nonnull String id) {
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


  public SigningRequestDocumentsInner name(@jakarta.annotation.Nonnull String name) {
    this.name = name;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setName(@jakarta.annotation.Nonnull String name) {
    this.name = name;
  }


  public SigningRequestDocumentsInner contentType(@jakarta.annotation.Nonnull String contentType) {
    this.contentType = contentType;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CONTENT_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getContentType() {
    return contentType;
  }


  @JsonProperty(value = JSON_PROPERTY_CONTENT_TYPE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setContentType(@jakarta.annotation.Nonnull String contentType) {
    this.contentType = contentType;
  }


  public SigningRequestDocumentsInner sizeBytes(@jakarta.annotation.Nonnull Long sizeBytes) {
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


  public SigningRequestDocumentsInner sha256(@jakarta.annotation.Nonnull String sha256) {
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


  public SigningRequestDocumentsInner link(@jakarta.annotation.Nonnull SigningRequestDocumentsInnerLink link) {
    this.link = link;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_LINK, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestDocumentsInnerLink getLink() {
    return link;
  }


  @JsonProperty(value = JSON_PROPERTY_LINK, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLink(@jakarta.annotation.Nonnull SigningRequestDocumentsInnerLink link) {
    this.link = link;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigningRequestDocumentsInner signingRequestDocumentsInner = (SigningRequestDocumentsInner) o;
    return Objects.equals(this.id, signingRequestDocumentsInner.id) &&
        Objects.equals(this.name, signingRequestDocumentsInner.name) &&
        Objects.equals(this.contentType, signingRequestDocumentsInner.contentType) &&
        Objects.equals(this.sizeBytes, signingRequestDocumentsInner.sizeBytes) &&
        Objects.equals(this.sha256, signingRequestDocumentsInner.sha256) &&
        Objects.equals(this.link, signingRequestDocumentsInner.link);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, name, contentType, sizeBytes, sha256, link);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestDocumentsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    contentType: ").append(toIndentedString(contentType)).append("\n");
    sb.append("    sizeBytes: ").append(toIndentedString(sizeBytes)).append("\n");
    sb.append("    sha256: ").append(toIndentedString(sha256)).append("\n");
    sb.append("    link: ").append(toIndentedString(link)).append("\n");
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

