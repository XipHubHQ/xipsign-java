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
  SearchEnvelopes.JSON_PROPERTY_Q,
  SearchEnvelopes.JSON_PROPERTY_STATE,
  SearchEnvelopes.JSON_PROPERTY_STARTING_AFTER,
  SearchEnvelopes.JSON_PROPERTY_ENDING_BEFORE,
  SearchEnvelopes.JSON_PROPERTY_LIMIT
})
public class SearchEnvelopes {
  public static final String JSON_PROPERTY_Q = "q";
  @jakarta.annotation.Nonnull
  private String q;

  public static final String JSON_PROPERTY_STATE = "state";
  @jakarta.annotation.Nullable
  private String state;

  public static final String JSON_PROPERTY_STARTING_AFTER = "starting_after";
  @jakarta.annotation.Nullable
  private String startingAfter;

  public static final String JSON_PROPERTY_ENDING_BEFORE = "ending_before";
  @jakarta.annotation.Nullable
  private String endingBefore;

  public static final String JSON_PROPERTY_LIMIT = "limit";
  @jakarta.annotation.Nullable
  private Integer limit = 20;

  public SearchEnvelopes() { 
  }

  public SearchEnvelopes q(@jakarta.annotation.Nonnull String q) {
    this.q = q;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_Q, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getQ() {
    return q;
  }


  @JsonProperty(value = JSON_PROPERTY_Q, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setQ(@jakarta.annotation.Nonnull String q) {
    this.q = q;
  }


  public SearchEnvelopes state(@jakarta.annotation.Nullable String state) {
    this.state = state;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getState() {
    return state;
  }


  @JsonProperty(value = JSON_PROPERTY_STATE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setState(@jakarta.annotation.Nullable String state) {
    this.state = state;
  }


  public SearchEnvelopes startingAfter(@jakarta.annotation.Nullable String startingAfter) {
    this.startingAfter = startingAfter;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_STARTING_AFTER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getStartingAfter() {
    return startingAfter;
  }


  @JsonProperty(value = JSON_PROPERTY_STARTING_AFTER, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setStartingAfter(@jakarta.annotation.Nullable String startingAfter) {
    this.startingAfter = startingAfter;
  }


  public SearchEnvelopes endingBefore(@jakarta.annotation.Nullable String endingBefore) {
    this.endingBefore = endingBefore;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_ENDING_BEFORE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public String getEndingBefore() {
    return endingBefore;
  }


  @JsonProperty(value = JSON_PROPERTY_ENDING_BEFORE, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setEndingBefore(@jakarta.annotation.Nullable String endingBefore) {
    this.endingBefore = endingBefore;
  }


  public SearchEnvelopes limit(@jakarta.annotation.Nullable Integer limit) {
    this.limit = limit;
    return this;
  }

  /**
   * minimum: 1
   * maximum: 100
   */
  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_LIMIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public Integer getLimit() {
    return limit;
  }


  @JsonProperty(value = JSON_PROPERTY_LIMIT, required = false)
  @JsonInclude(value = JsonInclude.Include.USE_DEFAULTS)
  public void setLimit(@jakarta.annotation.Nullable Integer limit) {
    this.limit = limit;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SearchEnvelopes searchEnvelopes = (SearchEnvelopes) o;
    return Objects.equals(this.q, searchEnvelopes.q) &&
        Objects.equals(this.state, searchEnvelopes.state) &&
        Objects.equals(this.startingAfter, searchEnvelopes.startingAfter) &&
        Objects.equals(this.endingBefore, searchEnvelopes.endingBefore) &&
        Objects.equals(this.limit, searchEnvelopes.limit);
  }

  @Override
  public int hashCode() {
    return Objects.hash(q, state, startingAfter, endingBefore, limit);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SearchEnvelopes {\n");
    sb.append("    q: ").append(toIndentedString(q)).append("\n");
    sb.append("    state: ").append(toIndentedString(state)).append("\n");
    sb.append("    startingAfter: ").append(toIndentedString(startingAfter)).append("\n");
    sb.append("    endingBefore: ").append(toIndentedString(endingBefore)).append("\n");
    sb.append("    limit: ").append(toIndentedString(limit)).append("\n");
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

