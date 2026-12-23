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
import com.xiphub.xipsign.sdk.model.SigningRequestFilledInnerValue;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningRequestFilledInner.JSON_PROPERTY_ID,
  SigningRequestFilledInner.JSON_PROPERTY_KIND,
  SigningRequestFilledInner.JSON_PROPERTY_DOCUMENT_ID,
  SigningRequestFilledInner.JSON_PROPERTY_PAGE,
  SigningRequestFilledInner.JSON_PROPERTY_X,
  SigningRequestFilledInner.JSON_PROPERTY_Y,
  SigningRequestFilledInner.JSON_PROPERTY_WIDTH,
  SigningRequestFilledInner.JSON_PROPERTY_HEIGHT,
  SigningRequestFilledInner.JSON_PROPERTY_VALUE
})
public class SigningRequestFilledInner {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_KIND = "kind";
  @jakarta.annotation.Nonnull
  private String kind;

  public static final String JSON_PROPERTY_DOCUMENT_ID = "document_id";
  @jakarta.annotation.Nonnull
  private String documentId;

  public static final String JSON_PROPERTY_PAGE = "page";
  @jakarta.annotation.Nonnull
  private Long page;

  public static final String JSON_PROPERTY_X = "x";
  @jakarta.annotation.Nonnull
  private Long x;

  public static final String JSON_PROPERTY_Y = "y";
  @jakarta.annotation.Nonnull
  private Long y;

  public static final String JSON_PROPERTY_WIDTH = "width";
  @jakarta.annotation.Nonnull
  private Long width;

  public static final String JSON_PROPERTY_HEIGHT = "height";
  @jakarta.annotation.Nonnull
  private Long height;

  public static final String JSON_PROPERTY_VALUE = "value";
  @jakarta.annotation.Nonnull
  private SigningRequestFilledInnerValue value;

  public SigningRequestFilledInner() { 
  }

  public SigningRequestFilledInner id(@jakarta.annotation.Nonnull String id) {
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


  public SigningRequestFilledInner kind(@jakarta.annotation.Nonnull String kind) {
    this.kind = kind;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_KIND, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getKind() {
    return kind;
  }


  @JsonProperty(value = JSON_PROPERTY_KIND, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setKind(@jakarta.annotation.Nonnull String kind) {
    this.kind = kind;
  }


  public SigningRequestFilledInner documentId(@jakarta.annotation.Nonnull String documentId) {
    this.documentId = documentId;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DOCUMENT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDocumentId() {
    return documentId;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCUMENT_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDocumentId(@jakarta.annotation.Nonnull String documentId) {
    this.documentId = documentId;
  }


  public SigningRequestFilledInner page(@jakarta.annotation.Nonnull Long page) {
    this.page = page;
    return this;
  }

  /**
   * minimum: 1
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_PAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getPage() {
    return page;
  }


  @JsonProperty(value = JSON_PROPERTY_PAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPage(@jakarta.annotation.Nonnull Long page) {
    this.page = page;
  }


  public SigningRequestFilledInner x(@jakarta.annotation.Nonnull Long x) {
    this.x = x;
    return this;
  }

  /**
   * minimum: 0
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_X, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getX() {
    return x;
  }


  @JsonProperty(value = JSON_PROPERTY_X, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setX(@jakarta.annotation.Nonnull Long x) {
    this.x = x;
  }


  public SigningRequestFilledInner y(@jakarta.annotation.Nonnull Long y) {
    this.y = y;
    return this;
  }

  /**
   * minimum: 0
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_Y, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getY() {
    return y;
  }


  @JsonProperty(value = JSON_PROPERTY_Y, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setY(@jakarta.annotation.Nonnull Long y) {
    this.y = y;
  }


  public SigningRequestFilledInner width(@jakarta.annotation.Nonnull Long width) {
    this.width = width;
    return this;
  }

  /**
   * minimum: 1
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_WIDTH, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getWidth() {
    return width;
  }


  @JsonProperty(value = JSON_PROPERTY_WIDTH, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setWidth(@jakarta.annotation.Nonnull Long width) {
    this.width = width;
  }


  public SigningRequestFilledInner height(@jakarta.annotation.Nonnull Long height) {
    this.height = height;
    return this;
  }

  /**
   * minimum: 1
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_HEIGHT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getHeight() {
    return height;
  }


  @JsonProperty(value = JSON_PROPERTY_HEIGHT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHeight(@jakarta.annotation.Nonnull Long height) {
    this.height = height;
  }


  public SigningRequestFilledInner value(@jakarta.annotation.Nonnull SigningRequestFilledInnerValue value) {
    this.value = value;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestFilledInnerValue getValue() {
    return value;
  }


  @JsonProperty(value = JSON_PROPERTY_VALUE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setValue(@jakarta.annotation.Nonnull SigningRequestFilledInnerValue value) {
    this.value = value;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigningRequestFilledInner signingRequestFilledInner = (SigningRequestFilledInner) o;
    return Objects.equals(this.id, signingRequestFilledInner.id) &&
        Objects.equals(this.kind, signingRequestFilledInner.kind) &&
        Objects.equals(this.documentId, signingRequestFilledInner.documentId) &&
        Objects.equals(this.page, signingRequestFilledInner.page) &&
        Objects.equals(this.x, signingRequestFilledInner.x) &&
        Objects.equals(this.y, signingRequestFilledInner.y) &&
        Objects.equals(this.width, signingRequestFilledInner.width) &&
        Objects.equals(this.height, signingRequestFilledInner.height) &&
        Objects.equals(this.value, signingRequestFilledInner.value);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, kind, documentId, page, x, y, width, height, value);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestFilledInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    documentId: ").append(toIndentedString(documentId)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    x: ").append(toIndentedString(x)).append("\n");
    sb.append("    y: ").append(toIndentedString(y)).append("\n");
    sb.append("    width: ").append(toIndentedString(width)).append("\n");
    sb.append("    height: ").append(toIndentedString(height)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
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

