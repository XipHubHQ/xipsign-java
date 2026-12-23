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
import com.xiphub.xipsign.sdk.model.ConnectionOrganization;
import java.util.Arrays;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({
  Connection.JSON_PROPERTY_ORGANIZATION
})
public class Connection {
  public static final String JSON_PROPERTY_ORGANIZATION = "organization";
  @jakarta.annotation.Nonnull
  private ConnectionOrganization organization;

  public Connection() { 
  }

  public Connection organization(@jakarta.annotation.Nonnull ConnectionOrganization organization) {
    this.organization = organization;
    return this;
  }

  @jakarta.annotation.Nonnull
  @JsonProperty(value = JSON_PROPERTY_ORGANIZATION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public ConnectionOrganization getOrganization() {
    return organization;
  }


  @JsonProperty(value = JSON_PROPERTY_ORGANIZATION, required = true)
  @JsonInclude(value = JsonInclude.Include.ALWAYS)
  public void setOrganization(@jakarta.annotation.Nonnull ConnectionOrganization organization) {
    this.organization = organization;
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    Connection connection = (Connection) o;
    return Objects.equals(this.organization, connection.organization);
  }

  @Override
  public int hashCode() {
    return Objects.hash(organization);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class Connection {\n");
    sb.append("    organization: ").append(toIndentedString(organization)).append("\n");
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

