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
import com.xiphub.xipsign.sdk.model.SigningRequestFieldsInnerAttached;
import com.xiphub.xipsign.sdk.model.SigningRequestFieldsInnerShownWhen;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningRequestFieldsInner.JSON_PROPERTY_ID,
  SigningRequestFieldsInner.JSON_PROPERTY_KIND,
  SigningRequestFieldsInner.JSON_PROPERTY_DOCUMENT_ID,
  SigningRequestFieldsInner.JSON_PROPERTY_PAGE,
  SigningRequestFieldsInner.JSON_PROPERTY_X,
  SigningRequestFieldsInner.JSON_PROPERTY_Y,
  SigningRequestFieldsInner.JSON_PROPERTY_WIDTH,
  SigningRequestFieldsInner.JSON_PROPERTY_HEIGHT,
  SigningRequestFieldsInner.JSON_PROPERTY_TEXT,
  SigningRequestFieldsInner.JSON_PROPERTY_CHECKED,
  SigningRequestFieldsInner.JSON_PROPERTY_SHOWN_WHEN,
  SigningRequestFieldsInner.JSON_PROPERTY_LABEL,
  SigningRequestFieldsInner.JSON_PROPERTY_ATTACHED,
  SigningRequestFieldsInner.JSON_PROPERTY_MAX_BYTES
})
public class SigningRequestFieldsInner {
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

  public static final String JSON_PROPERTY_TEXT = "text";
  @jakarta.annotation.Nullable
  private String text;

  public static final String JSON_PROPERTY_CHECKED = "checked";
  @jakarta.annotation.Nullable
  private Boolean checked;

  public static final String JSON_PROPERTY_SHOWN_WHEN = "shown_when";
  @jakarta.annotation.Nullable
  private SigningRequestFieldsInnerShownWhen shownWhen;

  public static final String JSON_PROPERTY_LABEL = "label";
  @jakarta.annotation.Nullable
  private String label;

  public static final String JSON_PROPERTY_ATTACHED = "attached";
  @jakarta.annotation.Nullable
  private SigningRequestFieldsInnerAttached attached;

  public static final String JSON_PROPERTY_MAX_BYTES = "max_bytes";
  @jakarta.annotation.Nullable
  private Long maxBytes;

  public SigningRequestFieldsInner() { 
  }

  public SigningRequestFieldsInner id(@jakarta.annotation.Nonnull String id) {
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


  public SigningRequestFieldsInner kind(@jakarta.annotation.Nonnull String kind) {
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


  public SigningRequestFieldsInner documentId(@jakarta.annotation.Nonnull String documentId) {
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


  public SigningRequestFieldsInner page(@jakarta.annotation.Nonnull Long page) {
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


  public SigningRequestFieldsInner x(@jakarta.annotation.Nonnull Long x) {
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


  public SigningRequestFieldsInner y(@jakarta.annotation.Nonnull Long y) {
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


  public SigningRequestFieldsInner width(@jakarta.annotation.Nonnull Long width) {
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


  public SigningRequestFieldsInner height(@jakarta.annotation.Nonnull Long height) {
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


  public SigningRequestFieldsInner text(@jakarta.annotation.Nullable String text) {
    this.text = text;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getText() {
    return text;
  }


  @JsonProperty(value = JSON_PROPERTY_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setText(@jakarta.annotation.Nullable String text) {
    this.text = text;
  }


  public SigningRequestFieldsInner checked(@jakarta.annotation.Nullable Boolean checked) {
    this.checked = checked;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CHECKED, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getChecked() {
    return checked;
  }


  @JsonProperty(value = JSON_PROPERTY_CHECKED, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setChecked(@jakarta.annotation.Nullable Boolean checked) {
    this.checked = checked;
  }


  public SigningRequestFieldsInner shownWhen(@jakarta.annotation.Nullable SigningRequestFieldsInnerShownWhen shownWhen) {
    this.shownWhen = shownWhen;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SHOWN_WHEN, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestFieldsInnerShownWhen getShownWhen() {
    return shownWhen;
  }


  @JsonProperty(value = JSON_PROPERTY_SHOWN_WHEN, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setShownWhen(@jakarta.annotation.Nullable SigningRequestFieldsInnerShownWhen shownWhen) {
    this.shownWhen = shownWhen;
  }


  public SigningRequestFieldsInner label(@jakarta.annotation.Nullable String label) {
    this.label = label;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LABEL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getLabel() {
    return label;
  }


  @JsonProperty(value = JSON_PROPERTY_LABEL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setLabel(@jakarta.annotation.Nullable String label) {
    this.label = label;
  }


  public SigningRequestFieldsInner attached(@jakarta.annotation.Nullable SigningRequestFieldsInnerAttached attached) {
    this.attached = attached;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ATTACHED, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public SigningRequestFieldsInnerAttached getAttached() {
    return attached;
  }


  @JsonProperty(value = JSON_PROPERTY_ATTACHED, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setAttached(@jakarta.annotation.Nullable SigningRequestFieldsInnerAttached attached) {
    this.attached = attached;
  }


  public SigningRequestFieldsInner maxBytes(@jakarta.annotation.Nullable Long maxBytes) {
    this.maxBytes = maxBytes;
    return this;
  }

  /**
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MAX_BYTES, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getMaxBytes() {
    return maxBytes;
  }


  @JsonProperty(value = JSON_PROPERTY_MAX_BYTES, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMaxBytes(@jakarta.annotation.Nullable Long maxBytes) {
    this.maxBytes = maxBytes;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigningRequestFieldsInner signingRequestFieldsInner = (SigningRequestFieldsInner) o;
    return Objects.equals(this.id, signingRequestFieldsInner.id) &&
        Objects.equals(this.kind, signingRequestFieldsInner.kind) &&
        Objects.equals(this.documentId, signingRequestFieldsInner.documentId) &&
        Objects.equals(this.page, signingRequestFieldsInner.page) &&
        Objects.equals(this.x, signingRequestFieldsInner.x) &&
        Objects.equals(this.y, signingRequestFieldsInner.y) &&
        Objects.equals(this.width, signingRequestFieldsInner.width) &&
        Objects.equals(this.height, signingRequestFieldsInner.height) &&
        Objects.equals(this.text, signingRequestFieldsInner.text) &&
        Objects.equals(this.checked, signingRequestFieldsInner.checked) &&
        Objects.equals(this.shownWhen, signingRequestFieldsInner.shownWhen) &&
        Objects.equals(this.label, signingRequestFieldsInner.label) &&
        Objects.equals(this.attached, signingRequestFieldsInner.attached) &&
        Objects.equals(this.maxBytes, signingRequestFieldsInner.maxBytes);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, kind, documentId, page, x, y, width, height, text, checked, shownWhen, label, attached, maxBytes);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestFieldsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    documentId: ").append(toIndentedString(documentId)).append("\n");
    sb.append("    page: ").append(toIndentedString(page)).append("\n");
    sb.append("    x: ").append(toIndentedString(x)).append("\n");
    sb.append("    y: ").append(toIndentedString(y)).append("\n");
    sb.append("    width: ").append(toIndentedString(width)).append("\n");
    sb.append("    height: ").append(toIndentedString(height)).append("\n");
    sb.append("    text: ").append(toIndentedString(text)).append("\n");
    sb.append("    checked: ").append(toIndentedString(checked)).append("\n");
    sb.append("    shownWhen: ").append(toIndentedString(shownWhen)).append("\n");
    sb.append("    label: ").append(toIndentedString(label)).append("\n");
    sb.append("    attached: ").append(toIndentedString(attached)).append("\n");
    sb.append("    maxBytes: ").append(toIndentedString(maxBytes)).append("\n");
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

