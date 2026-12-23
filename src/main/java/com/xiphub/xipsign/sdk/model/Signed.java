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
  Signed.JSON_PROPERTY_RECIPIENT_STATUS,
  Signed.JSON_PROPERTY_ENVELOPE_STATUS,
  Signed.JSON_PROPERTY_SIGNED_AT
})
public class Signed {
  public static final String JSON_PROPERTY_RECIPIENT_STATUS = "recipient_status";
  @jakarta.annotation.Nonnull
  private String recipientStatus;

  public static final String JSON_PROPERTY_ENVELOPE_STATUS = "envelope_status";
  @jakarta.annotation.Nonnull
  private String envelopeStatus;

  public static final String JSON_PROPERTY_SIGNED_AT = "signed_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime signedAt;

  public Signed() { 
  }

  public Signed recipientStatus(@jakarta.annotation.Nonnull String recipientStatus) {
    this.recipientStatus = recipientStatus;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENT_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getRecipientStatus() {
    return recipientStatus;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENT_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipientStatus(@jakarta.annotation.Nonnull String recipientStatus) {
    this.recipientStatus = recipientStatus;
  }


  public Signed envelopeStatus(@jakarta.annotation.Nonnull String envelopeStatus) {
    this.envelopeStatus = envelopeStatus;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ENVELOPE_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getEnvelopeStatus() {
    return envelopeStatus;
  }


  @JsonProperty(value = JSON_PROPERTY_ENVELOPE_STATUS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setEnvelopeStatus(@jakarta.annotation.Nonnull String envelopeStatus) {
    this.envelopeStatus = envelopeStatus;
  }


  public Signed signedAt(@jakarta.annotation.Nonnull OffsetDateTime signedAt) {
    this.signedAt = signedAt;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_SIGNED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getSignedAt() {
    return signedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_SIGNED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setSignedAt(@jakarta.annotation.Nonnull OffsetDateTime signedAt) {
    this.signedAt = signedAt;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Signed signed = (Signed) o;
    return Objects.equals(this.recipientStatus, signed.recipientStatus) &&
        Objects.equals(this.envelopeStatus, signed.envelopeStatus) &&
        Objects.equals(this.signedAt, signed.signedAt);
  }

  @Override
  public int hashCode() {
    return Objects.hash(recipientStatus, envelopeStatus, signedAt);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Signed {\n");
    sb.append("    recipientStatus: ").append(toIndentedString(recipientStatus)).append("\n");
    sb.append("    envelopeStatus: ").append(toIndentedString(envelopeStatus)).append("\n");
    sb.append("    signedAt: ").append(toIndentedString(signedAt)).append("\n");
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

