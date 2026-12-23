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
import com.xiphub.xipsign.sdk.model.SignSigningRequestFieldsInner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SignSigningRequest.JSON_PROPERTY_FIELDS,
  SignSigningRequest.JSON_PROPERTY_TIME_ZONE,
  SignSigningRequest.JSON_PROPERTY_INSTRUCTION,
  SignSigningRequest.JSON_PROPERTY_REFERENCE
})
public class SignSigningRequest {
  public static final String JSON_PROPERTY_FIELDS = "fields";
  @jakarta.annotation.Nullable
  private List<SignSigningRequestFieldsInner> fields = new ArrayList<>();

  public static final String JSON_PROPERTY_TIME_ZONE = "time_zone";
  @jakarta.annotation.Nullable
  private String timeZone;

  public static final String JSON_PROPERTY_INSTRUCTION = "instruction";
  @jakarta.annotation.Nullable
  private String instruction;

  public static final String JSON_PROPERTY_REFERENCE = "reference";
  @jakarta.annotation.Nullable
  private String reference;

  public SignSigningRequest() { 
  }

  public SignSigningRequest fields(@jakarta.annotation.Nullable List<SignSigningRequestFieldsInner> fields) {
    this.fields = fields;
    return this;
  }

  public SignSigningRequest addFieldsItem(SignSigningRequestFieldsInner fieldsItem) {
    if (this.fields == null) {
      this.fields = new ArrayList<>();
    }
    this.fields.add(fieldsItem);
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<SignSigningRequestFieldsInner> getFields() {
    return fields;
  }


  @JsonProperty(value = JSON_PROPERTY_FIELDS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setFields(@jakarta.annotation.Nullable List<SignSigningRequestFieldsInner> fields) {
    this.fields = fields;
  }


  public SignSigningRequest timeZone(@jakarta.annotation.Nullable String timeZone) {
    this.timeZone = timeZone;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getTimeZone() {
    return timeZone;
  }


  @JsonProperty(value = JSON_PROPERTY_TIME_ZONE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setTimeZone(@jakarta.annotation.Nullable String timeZone) {
    this.timeZone = timeZone;
  }


  public SignSigningRequest instruction(@jakarta.annotation.Nullable String instruction) {
    this.instruction = instruction;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_INSTRUCTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getInstruction() {
    return instruction;
  }


  @JsonProperty(value = JSON_PROPERTY_INSTRUCTION, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setInstruction(@jakarta.annotation.Nullable String instruction) {
    this.instruction = instruction;
  }


  public SignSigningRequest reference(@jakarta.annotation.Nullable String reference) {
    this.reference = reference;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_REFERENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getReference() {
    return reference;
  }


  @JsonProperty(value = JSON_PROPERTY_REFERENCE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setReference(@jakarta.annotation.Nullable String reference) {
    this.reference = reference;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SignSigningRequest signSigningRequest = (SignSigningRequest) o;
    return Objects.equals(this.fields, signSigningRequest.fields) &&
        Objects.equals(this.timeZone, signSigningRequest.timeZone) &&
        Objects.equals(this.instruction, signSigningRequest.instruction) &&
        Objects.equals(this.reference, signSigningRequest.reference);
  }

  @Override
  public int hashCode() {
    return Objects.hash(fields, timeZone, instruction, reference);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SignSigningRequest {\n");
    sb.append("    fields: ").append(toIndentedString(fields)).append("\n");
    sb.append("    timeZone: ").append(toIndentedString(timeZone)).append("\n");
    sb.append("    instruction: ").append(toIndentedString(instruction)).append("\n");
    sb.append("    reference: ").append(toIndentedString(reference)).append("\n");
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

