package com.xiphub.xipsign.sdk;

import com.fasterxml.jackson.core.ErrorReportConfiguration;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonFactoryBuilder;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadConstraints;
import com.fasterxml.jackson.core.StreamWriteConstraints;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.type.LogicalType;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Pattern;

// How the SDK reads and writes JSON, the same in every JVM: each member is read only as the JSON
// type the document gives it, a date-time only in RFC 3339's form, and nothing a host sets for every
// mapper in its JVM reaches the SDK's own. ApiClient makes every mapper the SDK uses with both, as
// scripts/generate.sh writes it.
final class JsonTypes {

  // RFC 3339's date-time: a full date, T, a time to the second with any fraction, and Z or an
  // offset in hours and minutes, T and Z in either case.
  private static final Pattern RFC_3339 =
      Pattern.compile(
          "[0-9]{4}-[0-9]{2}-[0-9]{2}[Tt][0-9]{2}:[0-9]{2}:[0-9]{2}(\\.[0-9]+)?"
              + "([Zz]|[+-][0-9]{2}:[0-9]{2})");

  private JsonTypes() {}

  // A factory with Jackson's own limits on what it reads and writes and on what its errors quote:
  // a new JsonFactory takes the defaults a host may have set for every factory in its JVM, and each
  // builder here starts from Jackson's own.
  static JsonFactory factory() {
    return new JsonFactoryBuilder()
        .streamReadConstraints(StreamReadConstraints.builder().build())
        .streamWriteConstraints(StreamWriteConstraints.builder().build())
        .errorReportConfiguration(ErrorReportConfiguration.builder().build())
        .build();
  }

  // Holds mapper to the document's types. A string member takes no number or boolean; an integer
  // member no string, blank or not, and no fraction, 1.0 among them; a boolean member no string and
  // no number; and a date-time member only a string in RFC 3339's form. Whatever else an answer
  // holds there, it can't be read. A list or an object member takes no other value as Jackson
  // reads it already. And the locale is the root one, where Jackson takes the JVM's default.
  static void hold(ObjectMapper mapper) {
    mapper
        .coercionConfigFor(LogicalType.Textual)
        .setCoercion(CoercionInputShape.Integer, CoercionAction.Fail)
        .setCoercion(CoercionInputShape.Float, CoercionAction.Fail)
        .setCoercion(CoercionInputShape.Boolean, CoercionAction.Fail);
    mapper
        .coercionConfigFor(LogicalType.Integer)
        .setCoercion(CoercionInputShape.String, CoercionAction.Fail)
        .setCoercion(CoercionInputShape.EmptyString, CoercionAction.Fail)
        .setCoercion(CoercionInputShape.Float, CoercionAction.Fail)
        .setAcceptBlankAsEmpty(false);
    mapper
        .coercionConfigFor(LogicalType.Boolean)
        .setCoercion(CoercionInputShape.String, CoercionAction.Fail)
        .setCoercion(CoercionInputShape.EmptyString, CoercionAction.Fail)
        .setCoercion(CoercionInputShape.Integer, CoercionAction.Fail)
        .setAcceptBlankAsEmpty(false);
    mapper.setLocale(Locale.ROOT);
    mapper.registerModule(
        new SimpleModule("XipSign").addDeserializer(OffsetDateTime.class, new DateTimeReader()));
  }

  // Reads a date-time from a string in RFC 3339's form alone: not from a number, nor from a string
  // of digits, which Jackson's own reader takes as a count of seconds since 1970. A form java.time
  // can't hold, a leap second or a fraction past nine digits, can't be read either.
  private static final class DateTimeReader extends StdScalarDeserializer<OffsetDateTime> {

    private static final long serialVersionUID = 1L;

    DateTimeReader() {
      super(OffsetDateTime.class);
    }

    @Override
    public OffsetDateTime deserialize(JsonParser parser, DeserializationContext context)
        throws IOException {
      if (parser.hasToken(JsonToken.VALUE_STRING)) {
        String text = parser.getText();
        if (RFC_3339.matcher(text).matches()) {
          try {
            return OffsetDateTime.parse(
                text.toUpperCase(Locale.ROOT), DateTimeFormatter.ISO_OFFSET_DATE_TIME);
          } catch (DateTimeException outOfRange) {
            // A day, an hour or an offset past its range, refused below.
          }
        }
      }
      throw MismatchedInputException.from(
          parser, OffsetDateTime.class, "A date-time is a string in RFC 3339's form.");
    }
  }
}
