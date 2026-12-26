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
  CreateEnvelopeFromTemplateRecipientsInner.JSON_PROPERTY_NAME,
  CreateEnvelopeFromTemplateRecipientsInner.JSON_PROPERTY_EMAIL,
  CreateEnvelopeFromTemplateRecipientsInner.JSON_PROPERTY_HOST_EMAIL
})
public class CreateEnvelopeFromTemplateRecipientsInner {
  public static final String JSON_PROPERTY_NAME = "name";
  @jakarta.annotation.Nonnull
  private String name;

  public static final String JSON_PROPERTY_EMAIL = "email";
  @jakarta.annotation.Nonnull
  private String email;

  public static final String JSON_PROPERTY_HOST_EMAIL = "host_email";
  @jakarta.annotation.Nullable
  private String hostEmail;

  public CreateEnvelopeFromTemplateRecipientsInner() { 
  }

  public CreateEnvelopeFromTemplateRecipientsInner name(@jakarta.annotation.Nonnull String name) {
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


  public CreateEnvelopeFromTemplateRecipientsInner email(@jakarta.annotation.Nonnull String email) {
    this.email = email;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_EMAIL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEmail() {
    return email;
  }


  @JsonProperty(value = JSON_PROPERTY_EMAIL, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEmail(@jakarta.annotation.Nonnull String email) {
    this.email = email;
  }


  public CreateEnvelopeFromTemplateRecipientsInner hostEmail(@jakarta.annotation.Nullable String hostEmail) {
    this.hostEmail = hostEmail;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HOST_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getHostEmail() {
    return hostEmail;
  }


  @JsonProperty(value = JSON_PROPERTY_HOST_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setHostEmail(@jakarta.annotation.Nullable String hostEmail) {
    this.hostEmail = hostEmail;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreateEnvelopeFromTemplateRecipientsInner createEnvelopeFromTemplateRecipientsInner = (CreateEnvelopeFromTemplateRecipientsInner) o;
    return Objects.equals(this.name, createEnvelopeFromTemplateRecipientsInner.name) &&
        Objects.equals(this.email, createEnvelopeFromTemplateRecipientsInner.email) &&
        Objects.equals(this.hostEmail, createEnvelopeFromTemplateRecipientsInner.hostEmail);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, email, hostEmail);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreateEnvelopeFromTemplateRecipientsInner {\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    hostEmail: ").append(toIndentedString(hostEmail)).append("\n");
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

