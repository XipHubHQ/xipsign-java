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
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  CreateEnvelopeDocumentsInner.JSON_PROPERTY_NAME,
  CreateEnvelopeDocumentsInner.JSON_PROPERTY_CONTENT_TYPE,
  CreateEnvelopeDocumentsInner.JSON_PROPERTY_CONTENT_BASE64
})
public class CreateEnvelopeDocumentsInner {
  public static final String JSON_PROPERTY_NAME = "name";
  @jakarta.annotation.Nonnull
  private String name;

  public static final String JSON_PROPERTY_CONTENT_TYPE = "content_type";
  @jakarta.annotation.Nonnull
  private String contentType;

  public static final String JSON_PROPERTY_CONTENT_BASE64 = "content_base64";
  @jakarta.annotation.Nonnull
  private String contentBase64;

  public CreateEnvelopeDocumentsInner() { 
  }

  public CreateEnvelopeDocumentsInner name(@jakarta.annotation.Nonnull String name) {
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


  public CreateEnvelopeDocumentsInner contentType(@jakarta.annotation.Nonnull String contentType) {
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


  public CreateEnvelopeDocumentsInner contentBase64(@jakarta.annotation.Nonnull String contentBase64) {
    this.contentBase64 = contentBase64;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CONTENT_BASE64, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getContentBase64() {
    return contentBase64;
  }


  @JsonProperty(value = JSON_PROPERTY_CONTENT_BASE64, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setContentBase64(@jakarta.annotation.Nonnull String contentBase64) {
    this.contentBase64 = contentBase64;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateEnvelopeDocumentsInner createEnvelopeDocumentsInner = (CreateEnvelopeDocumentsInner) o;
    return Objects.equals(this.name, createEnvelopeDocumentsInner.name) &&
        Objects.equals(this.contentType, createEnvelopeDocumentsInner.contentType) &&
        Objects.equals(this.contentBase64, createEnvelopeDocumentsInner.contentBase64);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, contentType, contentBase64);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateEnvelopeDocumentsInner {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    contentType: ").append(toIndentedString(contentType)).append("\n");
    sb.append("    contentBase64: ").append(toIndentedString(contentBase64)).append("\n");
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

