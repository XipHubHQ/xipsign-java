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
  EnvelopeCreatedRecipientsInner.JSON_PROPERTY_ID,
  EnvelopeCreatedRecipientsInner.JSON_PROPERTY_ORDER,
  EnvelopeCreatedRecipientsInner.JSON_PROPERTY_NAME,
  EnvelopeCreatedRecipientsInner.JSON_PROPERTY_EMAIL,
  EnvelopeCreatedRecipientsInner.JSON_PROPERTY_ROLE,
  EnvelopeCreatedRecipientsInner.JSON_PROPERTY_HOST_EMAIL
})
public class EnvelopeCreatedRecipientsInner {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_ORDER = "order";
  @jakarta.annotation.Nonnull
  private Long order;

  public static final String JSON_PROPERTY_NAME = "name";
  @jakarta.annotation.Nonnull
  private String name;

  public static final String JSON_PROPERTY_EMAIL = "email";
  @jakarta.annotation.Nonnull
  private String email;

  public static final String JSON_PROPERTY_ROLE = "role";
  @jakarta.annotation.Nonnull
  private String role;

  public static final String JSON_PROPERTY_HOST_EMAIL = "host_email";
  @jakarta.annotation.Nullable
  private String hostEmail;

  public EnvelopeCreatedRecipientsInner() { 
  }

  public EnvelopeCreatedRecipientsInner id(@jakarta.annotation.Nonnull String id) {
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


  public EnvelopeCreatedRecipientsInner order(@jakarta.annotation.Nonnull Long order) {
    this.order = order;
    return this;
  }

  /**
   * minimum: 1
   * maximum: 9007199254740991
   */
  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ORDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Long getOrder() {
    return order;
  }


  @JsonProperty(value = JSON_PROPERTY_ORDER, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOrder(@jakarta.annotation.Nonnull Long order) {
    this.order = order;
  }


  public EnvelopeCreatedRecipientsInner name(@jakarta.annotation.Nonnull String name) {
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


  public EnvelopeCreatedRecipientsInner email(@jakarta.annotation.Nonnull String email) {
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


  public EnvelopeCreatedRecipientsInner role(@jakarta.annotation.Nonnull String role) {
    this.role = role;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ROLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRole() {
    return role;
  }


  @JsonProperty(value = JSON_PROPERTY_ROLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRole(@jakarta.annotation.Nonnull String role) {
    this.role = role;
  }


  public EnvelopeCreatedRecipientsInner hostEmail(@jakarta.annotation.Nullable String hostEmail) {
    this.hostEmail = hostEmail;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HOST_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getHostEmail() {
    return hostEmail;
  }


  @JsonProperty(value = JSON_PROPERTY_HOST_EMAIL, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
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
    EnvelopeCreatedRecipientsInner envelopeCreatedRecipientsInner = (EnvelopeCreatedRecipientsInner) o;
    return Objects.equals(this.id, envelopeCreatedRecipientsInner.id) &&
        Objects.equals(this.order, envelopeCreatedRecipientsInner.order) &&
        Objects.equals(this.name, envelopeCreatedRecipientsInner.name) &&
        Objects.equals(this.email, envelopeCreatedRecipientsInner.email) &&
        Objects.equals(this.role, envelopeCreatedRecipientsInner.role) &&
        Objects.equals(this.hostEmail, envelopeCreatedRecipientsInner.hostEmail);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, order, name, email, role, hostEmail);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnvelopeCreatedRecipientsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    order: ").append(toIndentedString(order)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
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

