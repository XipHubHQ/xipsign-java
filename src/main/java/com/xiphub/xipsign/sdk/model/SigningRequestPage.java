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
import com.xiphub.xipsign.sdk.model.SigningRequestPageDataInner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  SigningRequestPage.JSON_PROPERTY_DATA,
  SigningRequestPage.JSON_PROPERTY_HAS_MORE,
  SigningRequestPage.JSON_PROPERTY_NEXT_CURSOR,
  SigningRequestPage.JSON_PROPERTY_PREVIOUS_CURSOR
})
public class SigningRequestPage {
  public static final String JSON_PROPERTY_DATA = "data";
  @jakarta.annotation.Nonnull
  private List<SigningRequestPageDataInner> data = new ArrayList<>();

  public static final String JSON_PROPERTY_HAS_MORE = "has_more";
  @jakarta.annotation.Nonnull
  private Boolean hasMore;

  public static final String JSON_PROPERTY_NEXT_CURSOR = "next_cursor";
  @jakarta.annotation.Nullable
  private String nextCursor;

  public static final String JSON_PROPERTY_PREVIOUS_CURSOR = "previous_cursor";
  @jakarta.annotation.Nullable
  private String previousCursor;

  public SigningRequestPage() { 
  }

  public SigningRequestPage data(@jakarta.annotation.Nonnull List<SigningRequestPageDataInner> data) {
    this.data = data;
    return this;
  }

  public SigningRequestPage addDataItem(SigningRequestPageDataInner dataItem) {
    if (this.data == null) {
      this.data = new ArrayList<>();
    }
    this.data.add(dataItem);
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_DATA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public List<SigningRequestPageDataInner> getData() {
    return data;
  }


  @JsonProperty(value = JSON_PROPERTY_DATA, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setData(@jakarta.annotation.Nonnull List<SigningRequestPageDataInner> data) {
    this.data = data;
  }


  public SigningRequestPage hasMore(@jakarta.annotation.Nonnull Boolean hasMore) {
    this.hasMore = hasMore;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_HAS_MORE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public Boolean getHasMore() {
    return hasMore;
  }


  @JsonProperty(value = JSON_PROPERTY_HAS_MORE, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setHasMore(@jakarta.annotation.Nonnull Boolean hasMore) {
    this.hasMore = hasMore;
  }


  public SigningRequestPage nextCursor(@jakarta.annotation.Nullable String nextCursor) {
    this.nextCursor = nextCursor;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_NEXT_CURSOR, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getNextCursor() {
    return nextCursor;
  }


  @JsonProperty(value = JSON_PROPERTY_NEXT_CURSOR, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setNextCursor(@jakarta.annotation.Nullable String nextCursor) {
    this.nextCursor = nextCursor;
  }


  public SigningRequestPage previousCursor(@jakarta.annotation.Nullable String previousCursor) {
    this.previousCursor = previousCursor;
    return this;
  }

  @jakarta.annotation.Nullable
  @JsonProperty(value = JSON_PROPERTY_PREVIOUS_CURSOR, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public String getPreviousCursor() {
    return previousCursor;
  }


  @JsonProperty(value = JSON_PROPERTY_PREVIOUS_CURSOR, required = false)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setPreviousCursor(@jakarta.annotation.Nullable String previousCursor) {
    this.previousCursor = previousCursor;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SigningRequestPage signingRequestPage = (SigningRequestPage) o;
    return Objects.equals(this.data, signingRequestPage.data) &&
        Objects.equals(this.hasMore, signingRequestPage.hasMore) &&
        Objects.equals(this.nextCursor, signingRequestPage.nextCursor) &&
        Objects.equals(this.previousCursor, signingRequestPage.previousCursor);
  }

  @Override
  public int hashCode() {
    return Objects.hash(data, hasMore, nextCursor, previousCursor);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SigningRequestPage {\n");
    sb.append("    data: ").append(toIndentedString(data)).append("\n");
    sb.append("    hasMore: ").append(toIndentedString(hasMore)).append("\n");
    sb.append("    nextCursor: ").append(toIndentedString(nextCursor)).append("\n");
    sb.append("    previousCursor: ").append(toIndentedString(previousCursor)).append("\n");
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

