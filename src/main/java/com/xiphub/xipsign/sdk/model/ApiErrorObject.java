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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  ApiErrorObject.JSON_PROPERTY_CODE,
  ApiErrorObject.JSON_PROPERTY_MESSAGE,
  ApiErrorObject.JSON_PROPERTY_DETAILS,
  ApiErrorObject.JSON_PROPERTY_REQUEST_ID,
  ApiErrorObject.JSON_PROPERTY_VALID_VERSIONS
})
public class ApiErrorObject {
  public static final String JSON_PROPERTY_CODE = "code";
  @jakarta.annotation.Nonnull
  private String code;

  public static final String JSON_PROPERTY_MESSAGE = "message";
  @jakarta.annotation.Nonnull
  private String message;

  public static final String JSON_PROPERTY_DETAILS = "details";
  @jakarta.annotation.Nullable
  private Object details = null;

  public static final String JSON_PROPERTY_REQUEST_ID = "request_id";
  @jakarta.annotation.Nonnull
  private String requestId;

  public static final String JSON_PROPERTY_VALID_VERSIONS = "valid_versions";
  @jakarta.annotation.Nullable
  private List<String> validVersions = new ArrayList<>();

  public ApiErrorObject() { 
  }

  public ApiErrorObject code(@jakarta.annotation.Nonnull String code) {
    this.code = code;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getCode() {
    return code;
  }


  @JsonProperty(value = JSON_PROPERTY_CODE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setCode(@jakarta.annotation.Nonnull String code) {
    this.code = code;
  }


  public ApiErrorObject message(@jakarta.annotation.Nonnull String message) {
    this.message = message;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getMessage() {
    return message;
  }


  @JsonProperty(value = JSON_PROPERTY_MESSAGE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setMessage(@jakarta.annotation.Nonnull String message) {
    this.message = message;
  }


  public ApiErrorObject details(@jakarta.annotation.Nullable Object details) {
    this.details = details;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DETAILS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Object getDetails() {
    return details;
  }


  @JsonProperty(value = JSON_PROPERTY_DETAILS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDetails(@jakarta.annotation.Nullable Object details) {
    this.details = details;
  }


  public ApiErrorObject requestId(@jakarta.annotation.Nonnull String requestId) {
    this.requestId = requestId;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_REQUEST_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRequestId() {
    return requestId;
  }


  @JsonProperty(value = JSON_PROPERTY_REQUEST_ID, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRequestId(@jakarta.annotation.Nonnull String requestId) {
    this.requestId = requestId;
  }


  public ApiErrorObject validVersions(@jakarta.annotation.Nullable List<String> validVersions) {
    this.validVersions = validVersions;
    return this;
  }

  public ApiErrorObject addValidVersionsItem(String validVersionsItem) {
    if (this.validVersions == null) {
      this.validVersions = new ArrayList<>();
    }
    this.validVersions.add(validVersionsItem);
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_VALID_VERSIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public List<String> getValidVersions() {
    return validVersions;
  }


  @JsonProperty(value = JSON_PROPERTY_VALID_VERSIONS, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setValidVersions(@jakarta.annotation.Nullable List<String> validVersions) {
    this.validVersions = validVersions;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ApiErrorObject apiErrorObject = (ApiErrorObject) o;
    return Objects.equals(this.code, apiErrorObject.code) &&
        Objects.equals(this.message, apiErrorObject.message) &&
        Objects.equals(this.details, apiErrorObject.details) &&
        Objects.equals(this.requestId, apiErrorObject.requestId) &&
        Objects.equals(this.validVersions, apiErrorObject.validVersions);
  }

  @Override
  public int hashCode() {
    return Objects.hash(code, message, details, requestId, validVersions);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ApiErrorObject {\n");
    sb.append("    code: ").append(toIndentedString(code)).append("\n");
    sb.append("    message: ").append(toIndentedString(message)).append("\n");
    sb.append("    details: ").append(toIndentedString(details)).append("\n");
    sb.append("    requestId: ").append(toIndentedString(requestId)).append("\n");
    sb.append("    validVersions: ").append(toIndentedString(validVersions)).append("\n");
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

