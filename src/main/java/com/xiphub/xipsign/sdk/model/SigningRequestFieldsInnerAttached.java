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
  SigningRequestFieldsInnerAttached.JSON_PROPERTY_SHA256,
  SigningRequestFieldsInnerAttached.JSON_PROPERTY_NAME,
  SigningRequestFieldsInnerAttached.JSON_PROPERTY_PAGES
})
public class SigningRequestFieldsInnerAttached {
  public static final String JSON_PROPERTY_SHA256 = "sha256";
  @jakarta.annotation.Nonnull
  private String sha256;

  public static final String JSON_PROPERTY_NAME = "name";
  @jakarta.annotation.Nonnull
  private String name;

  public static final String JSON_PROPERTY_PAGES = "pages";
  @jakarta.annotation.Nonnull
  private Long pages;

  public SigningRequestFieldsInnerAttached() { 
  }

  public SigningRequestFieldsInnerAttached sha256(@jakarta.annotation.Nonnull String sha256) {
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


  public SigningRequestFieldsInnerAttached name(@jakarta.annotation.Nonnull String name) {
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


  public SigningRequestFieldsInnerAttached pages(@jakarta.annotation.Nonnull Long pages) {
    this.pages = pages;
    return this;
  }

  /**
   * minimum: 1
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_PAGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getPages() {
    return pages;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGES, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPages(@jakarta.annotation.Nonnull Long pages) {
    this.pages = pages;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigningRequestFieldsInnerAttached signingRequestFieldsInnerAttached = (SigningRequestFieldsInnerAttached) o;
    return Objects.equals(this.sha256, signingRequestFieldsInnerAttached.sha256) &&
        Objects.equals(this.name, signingRequestFieldsInnerAttached.name) &&
        Objects.equals(this.pages, signingRequestFieldsInnerAttached.pages);
  }

  @Override
  public int hashCode() {
    return Objects.hash(sha256, name, pages);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestFieldsInnerAttached {\n");
    sb.append("    sha256: ").append(toIndentedString(sha256)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    pages: ").append(toIndentedString(pages)).append("\n");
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

