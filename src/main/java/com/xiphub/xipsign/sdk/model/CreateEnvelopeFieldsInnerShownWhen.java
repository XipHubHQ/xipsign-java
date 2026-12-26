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
  CreateEnvelopeFieldsInnerShownWhen.JSON_PROPERTY_FIELD,
  CreateEnvelopeFieldsInnerShownWhen.JSON_PROPERTY_CHECKED
})
public class CreateEnvelopeFieldsInnerShownWhen {
  public static final String JSON_PROPERTY_FIELD = "field";
  @jakarta.annotation.Nonnull
  private Long field;

  public static final String JSON_PROPERTY_CHECKED = "checked";
  @jakarta.annotation.Nonnull
  private Boolean checked;

  public CreateEnvelopeFieldsInnerShownWhen() { 
  }

  public CreateEnvelopeFieldsInnerShownWhen field(@jakarta.annotation.Nonnull Long field) {
    this.field = field;
    return this;
  }

  /**
   * minimum: -9007199254740991
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_FIELD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getField() {
    return field;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELD, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setField(@jakarta.annotation.Nonnull Long field) {
    this.field = field;
  }


  public CreateEnvelopeFieldsInnerShownWhen checked(@jakarta.annotation.Nonnull Boolean checked) {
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
    CreateEnvelopeFieldsInnerShownWhen createEnvelopeFieldsInnerShownWhen = (CreateEnvelopeFieldsInnerShownWhen) o;
    return Objects.equals(this.field, createEnvelopeFieldsInnerShownWhen.field) &&
        Objects.equals(this.checked, createEnvelopeFieldsInnerShownWhen.checked);
  }

  @Override
  public int hashCode() {
    return Objects.hash(field, checked);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateEnvelopeFieldsInnerShownWhen {\n");
    sb.append("    field: ").append(toIndentedString(field)).append("\n");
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

