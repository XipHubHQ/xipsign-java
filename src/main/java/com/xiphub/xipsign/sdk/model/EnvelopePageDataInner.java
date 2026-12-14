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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  EnvelopePageDataInner.JSON_PROPERTY_ID,
  EnvelopePageDataInner.JSON_PROPERTY_TITLE,
  EnvelopePageDataInner.JSON_PROPERTY_STATUS,
  EnvelopePageDataInner.JSON_PROPERTY_RECIPIENTS,
  EnvelopePageDataInner.JSON_PROPERTY_WAITING_ON,
  EnvelopePageDataInner.JSON_PROPERTY_DECLINED_BY,
  EnvelopePageDataInner.JSON_PROPERTY_UPDATED_AT,
  EnvelopePageDataInner.JSON_PROPERTY_STATE
})
public class EnvelopePageDataInner {
  public static final String JSON_PROPERTY_ID = "id";
  @jakarta.annotation.Nonnull
  private String id;

  public static final String JSON_PROPERTY_TITLE = "title";
  @jakarta.annotation.Nonnull
  private String title;

  public static final String JSON_PROPERTY_STATUS = "status";
  @jakarta.annotation.Nonnull
  private String status;

  public static final String JSON_PROPERTY_RECIPIENTS = "recipients";
  @jakarta.annotation.Nonnull
  private List<String> recipients = new ArrayList<>();

  public static final String JSON_PROPERTY_WAITING_ON = "waiting_on";
  @jakarta.annotation.Nonnull
  private List<String> waitingOn = new ArrayList<>();

  public static final String JSON_PROPERTY_DECLINED_BY = "declined_by";
  @jakarta.annotation.Nullable
  private String declinedBy;

  public static final String JSON_PROPERTY_UPDATED_AT = "updated_at";
  @jakarta.annotation.Nonnull
  private OffsetDateTime updatedAt;

  public static final String JSON_PROPERTY_STATE = "state";
  @jakarta.annotation.Nonnull
  private String state;

  public EnvelopePageDataInner() { 
  }

  public EnvelopePageDataInner id(@jakarta.annotation.Nonnull String id) {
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


  public EnvelopePageDataInner title(@jakarta.annotation.Nonnull String title) {
    this.title = title;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_TITLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getTitle() {
    return title;
  }


  @JsonProperty(value = JSON_PROPERTY_TITLE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setTitle(@jakarta.annotation.Nonnull String title) {
    this.title = title;
  }


  public EnvelopePageDataInner status(@jakarta.annotation.Nonnull String status) {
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


  public EnvelopePageDataInner recipients(@jakarta.annotation.Nonnull List<String> recipients) {
    this.recipients = recipients;
    return this;
  }

  public EnvelopePageDataInner addRecipientsItem(String recipientsItem) {
    if (this.recipients == null) {
      this.recipients = new ArrayList<>();
    }
    this.recipients.add(recipientsItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getRecipients() {
    return recipients;
  }


  @JsonProperty(value = JSON_PROPERTY_RECIPIENTS, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setRecipients(@jakarta.annotation.Nonnull List<String> recipients) {
    this.recipients = recipients;
  }


  public EnvelopePageDataInner waitingOn(@jakarta.annotation.Nonnull List<String> waitingOn) {
    this.waitingOn = waitingOn;
    return this;
  }

  public EnvelopePageDataInner addWaitingOnItem(String waitingOnItem) {
    if (this.waitingOn == null) {
      this.waitingOn = new ArrayList<>();
    }
    this.waitingOn.add(waitingOnItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_WAITING_ON, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<String> getWaitingOn() {
    return waitingOn;
  }


  @JsonProperty(value = JSON_PROPERTY_WAITING_ON, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setWaitingOn(@jakarta.annotation.Nonnull List<String> waitingOn) {
    this.waitingOn = waitingOn;
  }


  public EnvelopePageDataInner declinedBy(@jakarta.annotation.Nullable String declinedBy) {
    this.declinedBy = declinedBy;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_DECLINED_BY, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getDeclinedBy() {
    return declinedBy;
  }


  @JsonProperty(value = JSON_PROPERTY_DECLINED_BY, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setDeclinedBy(@jakarta.annotation.Nullable String declinedBy) {
    this.declinedBy = declinedBy;
  }


  public EnvelopePageDataInner updatedAt(@jakarta.annotation.Nonnull OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_UPDATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public OffsetDateTime getUpdatedAt() {
    return updatedAt;
  }


  @JsonProperty(value = JSON_PROPERTY_UPDATED_AT, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setUpdatedAt(@jakarta.annotation.Nonnull OffsetDateTime updatedAt) {
    this.updatedAt = updatedAt;
  }


  public EnvelopePageDataInner state(@jakarta.annotation.Nonnull String state) {
    this.state = state;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_STATE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getState() {
    return state;
  }


  @JsonProperty(value = JSON_PROPERTY_STATE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setState(@jakarta.annotation.Nonnull String state) {
    this.state = state;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    EnvelopePageDataInner envelopePageDataInner = (EnvelopePageDataInner) o;
    return Objects.equals(this.id, envelopePageDataInner.id) &&
        Objects.equals(this.title, envelopePageDataInner.title) &&
        Objects.equals(this.status, envelopePageDataInner.status) &&
        Objects.equals(this.recipients, envelopePageDataInner.recipients) &&
        Objects.equals(this.waitingOn, envelopePageDataInner.waitingOn) &&
        Objects.equals(this.declinedBy, envelopePageDataInner.declinedBy) &&
        Objects.equals(this.updatedAt, envelopePageDataInner.updatedAt) &&
        Objects.equals(this.state, envelopePageDataInner.state);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, title, status, recipients, waitingOn, declinedBy, updatedAt, state);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class EnvelopePageDataInner {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    title: ").append(toIndentedString(title)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    recipients: ").append(toIndentedString(recipients)).append("\n");
    sb.append("    waitingOn: ").append(toIndentedString(waitingOn)).append("\n");
    sb.append("    declinedBy: ").append(toIndentedString(declinedBy)).append("\n");
    sb.append("    updatedAt: ").append(toIndentedString(updatedAt)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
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

