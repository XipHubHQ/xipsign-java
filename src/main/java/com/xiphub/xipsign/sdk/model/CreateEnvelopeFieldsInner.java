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
import com.xiphub.xipsign.sdk.model.CreateEnvelopeFieldsInnerShownWhen;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  CreateEnvelopeFieldsInner.JSON_PROPERTY_KIND,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_RECIPIENT,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_DOCUMENT,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_PAGE,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_X,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_Y,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_WIDTH,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_HEIGHT,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_SHOWN_WHEN,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_VALUE,
  CreateEnvelopeFieldsInner.JSON_PROPERTY_LABEL
})
public class CreateEnvelopeFieldsInner {
  public static final String JSON_PROPERTY_KIND = "kind";
  @jakarta.annotation.Nonnull
  private String kind;

  public static final String JSON_PROPERTY_RECIPIENT = "recipient";
  @jakarta.annotation.Nonnull
  private Long recipient;

  public static final String JSON_PROPERTY_DOCUMENT = "document";
  @jakarta.annotation.Nonnull
  private Long document;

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

  public static final String JSON_PROPERTY_SHOWN_WHEN = "shown_when";
  @jakarta.annotation.Nullable
  private CreateEnvelopeFieldsInnerShownWhen shownWhen;

  public static final String JSON_PROPERTY_VALUE = "value";
  @jakarta.annotation.Nullable
  private Object value = null;

  public static final String JSON_PROPERTY_LABEL = "label";
  @jakarta.annotation.Nullable
  private String label;

  public CreateEnvelopeFieldsInner() { 
  }

  public CreateEnvelopeFieldsInner kind(@jakarta.annotation.Nonnull String kind) {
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


  public CreateEnvelopeFieldsInner recipient(@jakarta.annotation.Nonnull Long recipient) {
    this.recipient = recipient;
    return this;
  }

  /**
   * minimum: -9007199254740991
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getRecipient() {
    return recipient;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipient(@jakarta.annotation.Nonnull Long recipient) {
    this.recipient = recipient;
  }


  public CreateEnvelopeFieldsInner document(@jakarta.annotation.Nonnull Long document) {
    this.document = document;
    return this;
  }

  /**
   * minimum: -9007199254740991
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DOCUMENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getDocument() {
    return document;
  }


  @JsonProperty(value = JSON_PROPERTY_DOCUMENT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDocument(@jakarta.annotation.Nonnull Long document) {
    this.document = document;
  }


  public CreateEnvelopeFieldsInner page(@jakarta.annotation.Nonnull Long page) {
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


  public CreateEnvelopeFieldsInner x(@jakarta.annotation.Nonnull Long x) {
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


  public CreateEnvelopeFieldsInner y(@jakarta.annotation.Nonnull Long y) {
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


  public CreateEnvelopeFieldsInner width(@jakarta.annotation.Nonnull Long width) {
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


  public CreateEnvelopeFieldsInner height(@jakarta.annotation.Nonnull Long height) {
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


  public CreateEnvelopeFieldsInner shownWhen(@jakarta.annotation.Nullable CreateEnvelopeFieldsInnerShownWhen shownWhen) {
    this.shownWhen = shownWhen;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SHOWN_WHEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public CreateEnvelopeFieldsInnerShownWhen getShownWhen() {
    return shownWhen;
  }


  @JsonProperty(value = JSON_PROPERTY_SHOWN_WHEN, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setShownWhen(@jakarta.annotation.Nullable CreateEnvelopeFieldsInnerShownWhen shownWhen) {
    this.shownWhen = shownWhen;
  }


  public CreateEnvelopeFieldsInner value(@jakarta.annotation.Nullable Object value) {
    this.value = value;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VALUE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getValue() {
    return value;
  }


  @JsonProperty(value = JSON_PROPERTY_VALUE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setValue(@jakarta.annotation.Nullable Object value) {
    this.value = value;
  }


  public CreateEnvelopeFieldsInner label(@jakarta.annotation.Nullable String label) {
    this.label = label;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LABEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getLabel() {
    return label;
  }


  @JsonProperty(value = JSON_PROPERTY_LABEL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLabel(@jakarta.annotation.Nullable String label) {
    this.label = label;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateEnvelopeFieldsInner createEnvelopeFieldsInner = (CreateEnvelopeFieldsInner) o;
    return Objects.equals(this.kind, createEnvelopeFieldsInner.kind) &&
        Objects.equals(this.recipient, createEnvelopeFieldsInner.recipient) &&
        Objects.equals(this.document, createEnvelopeFieldsInner.document) &&
        Objects.equals(this.page, createEnvelopeFieldsInner.page) &&
        Objects.equals(this.x, createEnvelopeFieldsInner.x) &&
        Objects.equals(this.y, createEnvelopeFieldsInner.y) &&
        Objects.equals(this.width, createEnvelopeFieldsInner.width) &&
        Objects.equals(this.height, createEnvelopeFieldsInner.height) &&
        Objects.equals(this.shownWhen, createEnvelopeFieldsInner.shownWhen) &&
        Objects.equals(this.value, createEnvelopeFieldsInner.value) &&
        Objects.equals(this.label, createEnvelopeFieldsInner.label);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, recipient, document, page, x, y, width, height, shownWhen, value, label);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateEnvelopeFieldsInner {\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    recipient: ").append(toIndentedString(recipient)).append("\n");
    sb.append("    document: ").append(toIndentedString(document)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    x: ").append(toIndentedString(x)).append("\n");
    sb.append("    y: ").append(toIndentedString(y)).append("\n");
    sb.append("    width: ").append(toIndentedString(width)).append("\n");
    sb.append("    height: ").append(toIndentedString(height)).append("\n");
    sb.append("    shownWhen: ").append(toIndentedString(shownWhen)).append("\n");
    sb.append("    value: ").append(toIndentedString(value)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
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

