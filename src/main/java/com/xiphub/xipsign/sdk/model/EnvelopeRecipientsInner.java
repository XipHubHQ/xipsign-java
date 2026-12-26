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
import java.time.OffsetDateTime;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  EnvelopeRecipientsInner.JSON_PROPERTY_ID,
  EnvelopeRecipientsInner.JSON_PROPERTY_ORDER,
  EnvelopeRecipientsInner.JSON_PROPERTY_NAME,
  EnvelopeRecipientsInner.JSON_PROPERTY_EMAIL,
  EnvelopeRecipientsInner.JSON_PROPERTY_ROLE,
  EnvelopeRecipientsInner.JSON_PROPERTY_HOST_EMAIL,
  EnvelopeRecipientsInner.JSON_PROPERTY_STATUS,
  EnvelopeRecipientsInner.JSON_PROPERTY_SIGNED_AT,
  EnvelopeRecipientsInner.JSON_PROPERTY_APPROVED_AT,
  EnvelopeRecipientsInner.JSON_PROPERTY_DECLINED_AT,
  EnvelopeRecipientsInner.JSON_PROPERTY_DECLINE_REASON,
  EnvelopeRecipientsInner.JSON_PROPERTY_HANDED_OFF_AT,
  EnvelopeRecipientsInner.JSON_PROPERTY_HANDED_OFF_TO
})
public class EnvelopeRecipientsInner {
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

  public static final String JSON_PROPERTY_STATUS = "status";
  @jakarta.annotation.Nonnull
  private String status;

  public static final String JSON_PROPERTY_SIGNED_AT = "signed_at";
  @jakarta.annotation.Nullable
  private OffsetDateTime signedAt;

  public static final String JSON_PROPERTY_APPROVED_AT = "approved_at";
  @jakarta.annotation.Nullable
  private OffsetDateTime approvedAt;

  public static final String JSON_PROPERTY_DECLINED_AT = "declined_at";
  @jakarta.annotation.Nullable
  private OffsetDateTime declinedAt;

  public static final String JSON_PROPERTY_DECLINE_REASON = "decline_reason";
  @jakarta.annotation.Nullable
  private String declineReason;

  public static final String JSON_PROPERTY_HANDED_OFF_AT = "handed_off_at";
  @jakarta.annotation.Nullable
  private OffsetDateTime handedOffAt;

  public static final String JSON_PROPERTY_HANDED_OFF_TO = "handed_off_to";
  @jakarta.annotation.Nullable
  private String handedOffTo;

  public EnvelopeRecipientsInner() { 
  }

  public EnvelopeRecipientsInner id(@jakarta.annotation.Nonnull String id) {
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


  public EnvelopeRecipientsInner order(@jakarta.annotation.Nonnull Long order) {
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


  public EnvelopeRecipientsInner name(@jakarta.annotation.Nonnull String name) {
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


  public EnvelopeRecipientsInner email(@jakarta.annotation.Nonnull String email) {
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


  public EnvelopeRecipientsInner role(@jakarta.annotation.Nonnull String role) {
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


  public EnvelopeRecipientsInner hostEmail(@jakarta.annotation.Nullable String hostEmail) {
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


  public EnvelopeRecipientsInner status(@jakarta.annotation.Nonnull String status) {
    this.status = status;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getStatus() {
    return status;
  }


  @JsonProperty(value = JSON_PROPERTY_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setStatus(@jakarta.annotation.Nonnull String status) {
    this.status = status;
  }


  public EnvelopeRecipientsInner signedAt(@jakarta.annotation.Nullable OffsetDateTime signedAt) {
    this.signedAt = signedAt;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_SIGNED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getSignedAt() {
    return signedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_SIGNED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSignedAt(@jakarta.annotation.Nullable OffsetDateTime signedAt) {
    this.signedAt = signedAt;
  }


  public EnvelopeRecipientsInner approvedAt(@jakarta.annotation.Nullable OffsetDateTime approvedAt) {
    this.approvedAt = approvedAt;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_APPROVED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getApprovedAt() {
    return approvedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_APPROVED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setApprovedAt(@jakarta.annotation.Nullable OffsetDateTime approvedAt) {
    this.approvedAt = approvedAt;
  }


  public EnvelopeRecipientsInner declinedAt(@jakarta.annotation.Nullable OffsetDateTime declinedAt) {
    this.declinedAt = declinedAt;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DECLINED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getDeclinedAt() {
    return declinedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_DECLINED_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDeclinedAt(@jakarta.annotation.Nullable OffsetDateTime declinedAt) {
    this.declinedAt = declinedAt;
  }


  public EnvelopeRecipientsInner declineReason(@jakarta.annotation.Nullable String declineReason) {
    this.declineReason = declineReason;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DECLINE_REASON, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDeclineReason() {
    return declineReason;
  }


  @JsonProperty(value = JSON_PROPERTY_DECLINE_REASON, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDeclineReason(@jakarta.annotation.Nullable String declineReason) {
    this.declineReason = declineReason;
  }


  public EnvelopeRecipientsInner handedOffAt(@jakarta.annotation.Nullable OffsetDateTime handedOffAt) {
    this.handedOffAt = handedOffAt;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HANDED_OFF_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getHandedOffAt() {
    return handedOffAt;
  }


  @JsonProperty(value = JSON_PROPERTY_HANDED_OFF_AT, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHandedOffAt(@jakarta.annotation.Nullable OffsetDateTime handedOffAt) {
    this.handedOffAt = handedOffAt;
  }


  public EnvelopeRecipientsInner handedOffTo(@jakarta.annotation.Nullable String handedOffTo) {
    this.handedOffTo = handedOffTo;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_HANDED_OFF_TO, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getHandedOffTo() {
    return handedOffTo;
  }


  @JsonProperty(value = JSON_PROPERTY_HANDED_OFF_TO, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHandedOffTo(@jakarta.annotation.Nullable String handedOffTo) {
    this.handedOffTo = handedOffTo;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EnvelopeRecipientsInner envelopeRecipientsInner = (EnvelopeRecipientsInner) o;
    return Objects.equals(this.id, envelopeRecipientsInner.id) &&
        Objects.equals(this.order, envelopeRecipientsInner.order) &&
        Objects.equals(this.name, envelopeRecipientsInner.name) &&
        Objects.equals(this.email, envelopeRecipientsInner.email) &&
        Objects.equals(this.role, envelopeRecipientsInner.role) &&
        Objects.equals(this.hostEmail, envelopeRecipientsInner.hostEmail) &&
        Objects.equals(this.status, envelopeRecipientsInner.status) &&
        Objects.equals(this.signedAt, envelopeRecipientsInner.signedAt) &&
        Objects.equals(this.approvedAt, envelopeRecipientsInner.approvedAt) &&
        Objects.equals(this.declinedAt, envelopeRecipientsInner.declinedAt) &&
        Objects.equals(this.declineReason, envelopeRecipientsInner.declineReason) &&
        Objects.equals(this.handedOffAt, envelopeRecipientsInner.handedOffAt) &&
        Objects.equals(this.handedOffTo, envelopeRecipientsInner.handedOffTo);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, order, name, email, role, hostEmail, status, signedAt, approvedAt, declinedAt, declineReason, handedOffAt, handedOffTo);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnvelopeRecipientsInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    order: ").append(toIndentedString(order)).append("\n");
    sb.append("    name: ").append(toIndentedString(name)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    role: ").append(toIndentedString(role)).append("\n");
    sb.append("    hostEmail: ").append(toIndentedString(hostEmail)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    signedAt: ").append(toIndentedString(signedAt)).append("\n");
    sb.append("    approvedAt: ").append(toIndentedString(approvedAt)).append("\n");
    sb.append("    declinedAt: ").append(toIndentedString(declinedAt)).append("\n");
    sb.append("    declineReason: ").append(toIndentedString(declineReason)).append("\n");
    sb.append("    handedOffAt: ").append(toIndentedString(handedOffAt)).append("\n");
    sb.append("    handedOffTo: ").append(toIndentedString(handedOffTo)).append("\n");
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

