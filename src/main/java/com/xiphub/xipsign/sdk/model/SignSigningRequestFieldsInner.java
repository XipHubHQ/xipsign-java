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
  SignSigningRequestFieldsInner.JSON_PROPERTY_FIELD,
  SignSigningRequestFieldsInner.JSON_PROPERTY_TEXT,
  SignSigningRequestFieldsInner.JSON_PROPERTY_CHECKED
})
public class SignSigningRequestFieldsInner {
  public static final String JSON_PROPERTY_FIELD = "field";
  @jakarta.annotation.Nonnull
  private String field;

  public static final String JSON_PROPERTY_TEXT = "text";
  @jakarta.annotation.Nullable
  private String text;

  public static final String JSON_PROPERTY_CHECKED = "checked";
  @jakarta.annotation.Nullable
  private Boolean checked;

  public SignSigningRequestFieldsInner() { 
  }

  public SignSigningRequestFieldsInner field(@jakarta.annotation.Nonnull String field) {
    this.field = field;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_FIELD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getField() {
    return field;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setField(@jakarta.annotation.Nonnull String field) {
    this.field = field;
  }


  public SignSigningRequestFieldsInner text(@jakarta.annotation.Nullable String text) {
    this.text = text;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getText() {
    return text;
  }


  @JsonProperty(value = JSON_PROPERTY_TEXT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setText(@jakarta.annotation.Nullable String text) {
    this.text = text;
  }


  public SignSigningRequestFieldsInner checked(@jakarta.annotation.Nullable Boolean checked) {
    this.checked = checked;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_CHECKED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Boolean getChecked() {
    return checked;
  }


  @JsonProperty(value = JSON_PROPERTY_CHECKED, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setChecked(@jakarta.annotation.Nullable Boolean checked) {
    this.checked = checked;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignSigningRequestFieldsInner signSigningRequestFieldsInner = (SignSigningRequestFieldsInner) o;
    return Objects.equals(this.field, signSigningRequestFieldsInner.field) &&
        Objects.equals(this.text, signSigningRequestFieldsInner.text) &&
        Objects.equals(this.checked, signSigningRequestFieldsInner.checked);
  }

  @Override
  public int hashCode() {
    return Objects.hash(field, text, checked);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignSigningRequestFieldsInner {\n");
    sb.append("    field: ").append(toIndentedString(field)).append("\n");
    sb.append("    text: ").append(toIndentedString(text)).append("\n");
    sb.append("    checked: ").append(toIndentedString(checked)).append("\n");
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

