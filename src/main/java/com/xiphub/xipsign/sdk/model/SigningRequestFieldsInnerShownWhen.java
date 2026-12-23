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
  SigningRequestFieldsInnerShownWhen.JSON_PROPERTY_FIELD_ID,
  SigningRequestFieldsInnerShownWhen.JSON_PROPERTY_CHECKED
})
public class SigningRequestFieldsInnerShownWhen {
  public static final String JSON_PROPERTY_FIELD_ID = "field_id";
  @jakarta.annotation.Nonnull
  private String fieldId;

  public static final String JSON_PROPERTY_CHECKED = "checked";
  @jakarta.annotation.Nonnull
  private Boolean checked;

  public SigningRequestFieldsInnerShownWhen() { 
  }

  public SigningRequestFieldsInnerShownWhen fieldId(@jakarta.annotation.Nonnull String fieldId) {
    this.fieldId = fieldId;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_FIELD_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getFieldId() {
    return fieldId;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELD_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setFieldId(@jakarta.annotation.Nonnull String fieldId) {
    this.fieldId = fieldId;
  }


  public SigningRequestFieldsInnerShownWhen checked(@jakarta.annotation.Nonnull Boolean checked) {
    this.checked = checked;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CHECKED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getChecked() {
    return checked;
  }


  @JsonProperty(value = JSON_PROPERTY_CHECKED, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setChecked(@jakarta.annotation.Nonnull Boolean checked) {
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
    SigningRequestFieldsInnerShownWhen signingRequestFieldsInnerShownWhen = (SigningRequestFieldsInnerShownWhen) o;
    return Objects.equals(this.fieldId, signingRequestFieldsInnerShownWhen.fieldId) &&
        Objects.equals(this.checked, signingRequestFieldsInnerShownWhen.checked);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fieldId, checked);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestFieldsInnerShownWhen {\n");
    sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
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

