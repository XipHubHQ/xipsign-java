package com.xiphub.xipsign.sdk;

import com.fasterxml.jackson.core.ErrorReportConfiguration;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonFactoryBuilder;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.StreamReadConstraints;
import com.fasterxml.jackson.core.StreamWriteConstraints;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.CoercionAction;
import com.fasterxml.jackson.databind.cfg.CoercionInputShape;
import com.fasterxml.jackson.databind.deser.BeanDeserializerModifier;
import com.fasterxml.jackson.databind.deser.std.DelegatingDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer;
import com.fasterxml.jackson.databind.exc.MismatchedInputException;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.type.LogicalType;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.xiphub.xipsign.sdk.model.SigningRequestFilledInnerValue;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

// How the SDK reads and writes JSON, the same in every JVM: each member is read only as the JSON
// type the document gives it, a date-time only in RFC 3339's form and a date only as yyyy-mm-dd,
// each object only with what its schema requires, and nothing a host sets for every mapper in its
// JVM reaches the SDK's own.
// ApiClient makes every mapper the SDK uses with both, as scripts/generate.sh writes it.
final class JsonTypes {

  // RFC 3339's date-time: a full date, T, a time to the second with any fraction, and Z or an
  // offset in hours and minutes, T and Z in either case.
  private static final Pattern RFC_3339 =
      Pattern.compile(
          "[0-9]{4}-[0-9]{2}-[0-9]{2}[Tt][0-9]{2}:[0-9]{2}:[0-9]{2}(\\.[0-9]+)?"
              + "([Zz]|[+-][0-9]{2}:[0-9]{2})");

  // A date: a year, a month and a day, in digits.
  private static final Pattern DATE = Pattern.compile("[0-9]{4}-[0-9]{2}-[0-9]{2}");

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
  // no number; a date-time member only a string in RFC 3339's form; and a date member only a string
  // as yyyy-mm-dd. An object leaves out no member its schema requires and holds null in no member
  // whose schema takes none, nor among the items of a list whose items take none, as Members has
  // each from the document: Jackson reads a member left out as null and takes null anywhere. An
  // object that is one of several kinds is held to its kind's members. Whatever else an answer
  // holds there, it can't be read. A list or an object member takes no other value as Jackson reads
  // it already. And the locale is the root one, where Jackson takes the JVM's default.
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
        new SimpleModule("XipSign")
            .addDeserializer(OffsetDateTime.class, new DateTimeReader())
            .addDeserializer(LocalDate.class, new DateReader())
            .setDeserializerModifier(new WholeObjects()));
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

  // Reads a date from a string as yyyy-mm-dd alone: not from a number or a list of numbers, which
  // Jackson's own reader takes too.
  private static final class DateReader extends StdScalarDeserializer<LocalDate> {

    private static final long serialVersionUID = 1L;

    DateReader() {
      super(LocalDate.class);
    }

    @Override
    public LocalDate deserialize(JsonParser parser, DeserializationContext context)
        throws IOException {
      if (parser.hasToken(JsonToken.VALUE_STRING)) {
        String text = parser.getText();
        if (DATE.matcher(text).matches()) {
          try {
            return LocalDate.parse(text);
          } catch (DateTimeException outOfRange) {
            // A month or a day past its range, refused below.
          }
        }
      }
      throw MismatchedInputException.from(
          parser, LocalDate.class, "A date is a string as yyyy-mm-dd.");
    }
  }

  // The refusal of an object that isn't as its schema has it.
  private static MismatchedInputException refused(JsonParser parser, Class<?> type) {
    return MismatchedInputException.from(
        parser,
        type,
        "An object holds each member its schema requires, and null only where its schema allows"
            + " null.");
  }

  // Gives each class an object of the document is read into a reader that holds the object to what
  // Members has for the class before the class's own reader reads it.
  private static final class WholeObjects extends BeanDeserializerModifier {

    private static final long serialVersionUID = 1L;

    @Override
    public JsonDeserializer<?> modifyDeserializer(
        DeserializationConfig config, BeanDescription description, JsonDeserializer<?> reader) {
      Members members = Members.of(description.getBeanClass());
      if (members == null) {
        return reader;
      }
      return members.kinds.isEmpty()
          ? new WholeObject(reader, members)
          : new KindedObject(reader, members);
    }
  }

  // Reads an object into its class only where it holds each member its schema requires, null in no
  // member whose schema takes none and null among the items of no list whose items take none: the
  // object is copied, the copy is held to the members, and the class's own reader reads the copy,
  // the parser's own limits kept.
  private static final class WholeObject extends DelegatingDeserializer {

    private static final long serialVersionUID = 1L;

    private final Members members;

    WholeObject(JsonDeserializer<?> reader, Members members) {
      super(reader);
      this.members = members;
    }

    @Override
    protected JsonDeserializer<?> newDelegatingInstance(JsonDeserializer<?> reader) {
      return new WholeObject(reader, members);
    }

    @Override
    public Object deserialize(JsonParser parser, DeserializationContext context)
        throws IOException {
      JsonParser held = held(parser, context);
      return _delegatee.deserialize(held == null ? parser : held, context);
    }

    @Override
    @SuppressWarnings("unchecked")
    public Object deserialize(JsonParser parser, DeserializationContext context, Object into)
        throws IOException {
      JsonParser held = held(parser, context);
      return ((JsonDeserializer<Object>) _delegatee)
          .deserialize(held == null ? parser : held, context, into);
    }

    // A parser at the start of a copy of the object parser is at, once the copy is held to the
    // members, parser left at the object's end; or null where parser is at no object, which the
    // class's own reader then reads as Jackson does, refusing it. A reader is given an object at
    // its start, or at its first member or its end where a reader before it read the object's
    // start.
    private JsonParser held(JsonParser parser, DeserializationContext context) throws IOException {
      TokenBuffer copy = context.bufferForInputBuffering(parser);
      if (parser.hasToken(JsonToken.START_OBJECT)) {
        copy.copyCurrentStructure(parser);
      } else if (parser.hasToken(JsonToken.FIELD_NAME) || parser.hasToken(JsonToken.END_OBJECT)) {
        copy.writeStartObject();
        for (JsonToken token = parser.currentToken();
            token != JsonToken.END_OBJECT;
            token = parser.nextToken()) {
          if (token != JsonToken.FIELD_NAME) {
            throw refused(parser, handledType());
          }
          copy.copyCurrentStructure(parser);
        }
        copy.writeEndObject();
      } else {
        return null;
      }
      check(copy.asParser(parser));
      JsonParser held = copy.asParser(parser);
      held.nextToken();
      return held;
    }

    // Refuses the object copy is before where it leaves out a member its schema requires, or holds
    // null in a member whose schema takes none or among the items of a list whose items take none.
    private void check(JsonParser copy) throws IOException {
      Set<String> named = new HashSet<>();
      copy.nextToken();
      for (JsonToken token = copy.nextToken();
          token == JsonToken.FIELD_NAME;
          token = copy.nextToken()) {
        String name = copy.currentName();
        JsonToken value = copy.nextToken();
        named.add(name);
        if (value == JsonToken.VALUE_NULL && members.nonNull.contains(name)) {
          throw refused(copy, handledType());
        }
        if (value == JsonToken.START_ARRAY && members.nonNullItems.contains(name)) {
          for (JsonToken item = copy.nextToken();
              item != JsonToken.END_ARRAY && item != null;
              item = copy.nextToken()) {
            if (item == JsonToken.VALUE_NULL) {
              throw refused(copy, handledType());
            }
            copy.skipChildren();
          }
        } else {
          copy.skipChildren();
        }
      }
      if (!named.containsAll(members.required)) {
        throw refused(copy, handledType());
      }
    }
  }

  // Reads an object that is one of several kinds, each with members of its own, as Members has them
  // from the document: a known kind is held to its members, each there and none null, and the
  // class's own reader reads those alone; a kind the document doesn't name, as one added later, is
  // read with its kind alone, since its members may bear the names of a known kind's with another
  // type. Every other member is kept as it came.
  private static final class KindedObject extends DelegatingDeserializer {

    private static final long serialVersionUID = 1L;

    private final Members members;

    KindedObject(JsonDeserializer<?> reader, Members members) {
      super(reader);
      this.members = members;
    }

    @Override
    protected JsonDeserializer<?> newDelegatingInstance(JsonDeserializer<?> reader) {
      return new KindedObject(reader, members);
    }

    // No answer is read into an object already held, which would pass by the kind's members.
    @Override
    public Object deserialize(JsonParser parser, DeserializationContext context, Object into)
        throws IOException {
      throw refused(parser, handledType());
    }

    @Override
    public Object deserialize(JsonParser parser, DeserializationContext context)
        throws IOException {
      if (parser.hasToken(JsonToken.END_OBJECT)) {
        throw refused(parser, handledType());
      }
      if (!parser.hasToken(JsonToken.START_OBJECT) && !parser.hasToken(JsonToken.FIELD_NAME)) {
        return _delegatee.deserialize(parser, context);
      }
      JsonNode object = context.readTree(parser);
      JsonNode kind = object.get("kind");
      if (kind == null || !kind.isTextual()) {
        throw refused(parser, handledType());
      }
      ObjectNode own = JsonNodeFactory.instance.objectNode();
      own.set("kind", kind);
      for (String name : members.kinds.getOrDefault(kind.textValue(), Set.of())) {
        JsonNode value = object.get(name);
        if (value == null || value.isNull()) {
          throw refused(parser, handledType());
        }
        own.set(name, value);
      }
      JsonParser held = own.traverse(parser.getCodec());
      held.nextToken();
      SigningRequestFilledInnerValue read =
          (SigningRequestFilledInnerValue) _delegatee.deserialize(held, context);
      for (Map.Entry<String, JsonNode> member : object.properties()) {
        if (!own.has(member.getKey())) {
          read.putAdditionalProperty(
              member.getKey(), parser.getCodec().treeToValue(member.getValue(), Object.class));
        }
      }
      return read;
    }
  }
}
