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
import com.xiphub.xipsign.sdk.model.SigningRequestFilledInnerValueSigner;
import java.time.LocalDate;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningRequestFilledInnerValue.JSON_PROPERTY_KIND,
  SigningRequestFilledInnerValue.JSON_PROPERTY_TEXT,
  SigningRequestFilledInnerValue.JSON_PROPERTY_DAY,
  SigningRequestFilledInnerValue.JSON_PROPERTY_CHECKED,
  SigningRequestFilledInnerValue.JSON_PROPERTY_NAME,
  SigningRequestFilledInnerValue.JSON_PROPERTY_MARK_SHA256,
  SigningRequestFilledInnerValue.JSON_PROPERTY_SIGNER
})
public class SigningRequestFilledInnerValue {
  private final java.util.Map<String, Object> additionalProperties = new java.util.LinkedHashMap<>();

  /** The members the kind of value does not name, as they came. */
  @com.fasterxml.jackson.annotation.JsonAnyGetter
  public java.util.Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  /** Keeps a member the kind of value does not name. */
  public void putAdditionalProperty(String name, Object value) {
    additionalProperties.put(name, value);
  }

  public static final String JSON_PROPERTY_KIND = "kind";
  @jakarta.annotation.Nonnull
  private String kind;

  public static final String JSON_PROPERTY_TEXT = "text";
  @jakarta.annotation.Nullable
  private String text;

  public static final String JSON_PROPERTY_DAY = "day";
  @jakarta.annotation.Nullable
  private LocalDate day;

  public static final String JSON_PROPERTY_CHECKED = "checked";
  @jakarta.annotation.Nullable
  private Boolean checked;

  public static final String JSON_PROPERTY_NAME = "name";
  @jakarta.annotation.Nullable
  private String name;

  public static final String JSON_PROPERTY_MARK_SHA256 = "mark_sha256";
  @jakarta.annotation.Nullable
  private String markSha256;

  public static final String JSON_PROPERTY_SIGNER = "signer";
  @jakarta.annotation.Nullable
  private SigningRequestFilledInnerValueSigner signer;

  public SigningRequestFilledInnerValue() { 
  }

  public SigningRequestFilledInnerValue kind(@jakarta.annotation.Nonnull String kind) {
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


  public SigningRequestFilledInnerValue text(@jakarta.annotation.Nullable String text) {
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


  public SigningRequestFilledInnerValue day(@jakarta.annotation.Nullable LocalDate day) {
    this.day = day;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DAY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public LocalDate getDay() {
    return day;
  }


  @JsonProperty(value = JSON_PROPERTY_DAY, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setDay(@jakarta.annotation.Nullable LocalDate day) {
    this.day = day;
  }


  public SigningRequestFilledInnerValue checked(@jakarta.annotation.Nullable Boolean checked) {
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


  public SigningRequestFilledInnerValue name(@jakarta.annotation.Nullable String name) {
    this.name = name;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getName() {
    return name;
  }


  @JsonProperty(value = JSON_PROPERTY_NAME, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setName(@jakarta.annotation.Nullable String name) {
    this.name = name;
  }


  public SigningRequestFilledInnerValue markSha256(@jakarta.annotation.Nullable String markSha256) {
    this.markSha256 = markSha256;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_MARK_SHA256, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getMarkSha256() {
    return markSha256;
  }


  @JsonProperty(value = JSON_PROPERTY_MARK_SHA256, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setMarkSha256(@jakarta.annotation.Nullable String markSha256) {
    this.markSha256 = markSha256;
  }


  public SigningRequestFilledInnerValue signer(@jakarta.annotation.Nullable SigningRequestFilledInnerValueSigner signer) {
    this.signer = signer;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SIGNER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public SigningRequestFilledInnerValueSigner getSigner() {
    return signer;
  }


  @JsonProperty(value = JSON_PROPERTY_SIGNER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setSigner(@jakarta.annotation.Nullable SigningRequestFilledInnerValueSigner signer) {
    this.signer = signer;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigningRequestFilledInnerValue signingRequestFilledInnerValue = (SigningRequestFilledInnerValue) o;
    return Objects.equals(this.additionalProperties, signingRequestFilledInnerValue.additionalProperties) &&
        Objects.equals(this.kind, signingRequestFilledInnerValue.kind) &&
        Objects.equals(this.text, signingRequestFilledInnerValue.text) &&
        Objects.equals(this.day, signingRequestFilledInnerValue.day) &&
        Objects.equals(this.checked, signingRequestFilledInnerValue.checked) &&
        Objects.equals(this.name, signingRequestFilledInnerValue.name) &&
        Objects.equals(this.markSha256, signingRequestFilledInnerValue.markSha256) &&
        Objects.equals(this.signer, signingRequestFilledInnerValue.signer);
  }

  @Override
  public int hashCode() {
    return Objects.hash(kind, text, day, checked, name, markSha256, signer, additionalProperties);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestFilledInnerValue {\n");
    sb.append("    kind: ").append(toIndentedString(kind)).append("\n");
    sb.append("    text: ").append(toIndentedString(text)).append("\n");
    sb.append("    day: ").append(toIndentedString(day)).append("\n");
    sb.append("    checked: ").append(toIndentedString(checked)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    markSha256: ").append(toIndentedString(markSha256)).append("\n");
    sb.append("    signer: ").append(toIndentedString(signer)).append("\n");
    sb.append("    additionalProperties: ").append(toIndentedString(additionalProperties)).append("\n");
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

