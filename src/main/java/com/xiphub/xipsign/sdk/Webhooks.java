package com.xiphub.xipsign.sdk;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xiphub.xipsign.sdk.WebhookVerificationException.Reason;
import com.xiphub.xipsign.sdk.model.WebhookEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

// The check that a webhook came from XipSign: Standard Webhooks' v1 signature, the base64
// HMAC-SHA256, under your signing secret, of the request's webhook-id, a dot, its
// webhook-timestamp, a dot and its body as it came. Each signature is compared by
// MessageDigest.isEqual, in a time that depends on its length alone. testdata/webhooks.json holds
// the cases it is held to, which XipSign's other SDKs read as they are.
final class Webhooks {

  // What a signing secret starts with, before the base64 of its key.
  private static final String SECRET_PREFIX = "whsec_";

  // The version of the scheme each signature this check takes starts with.
  private static final String SIGNATURE_VERSION = "v1";

  // A webhook-timestamp's form: whole seconds, in digits alone.
  private static final Pattern TIMESTAMP_FORM = Pattern.compile("[0-9]+");

  // Standard base64, padded.
  private static final Pattern BASE64_FORM = Pattern.compile("[A-Za-z0-9+/]*={0,2}");

  private Webhooks() {}

  // The check, at the instant now: the secrets, the tolerance, the headers, the timestamp and how
  // far it is from now, the signature, then the event, in that order, each refusal its reason.
  static WebhookEvent verifyAt(
      Instant now,
      byte[] body,
      Map<String, List<String>> headers,
      Duration tolerance,
      String[] secrets)
      throws WebhookVerificationException {
    List<byte[]> keys = keysOf(secrets);
    if (keys == null) {
      throw new WebhookVerificationException(Reason.SECRET_INVALID);
    }
    if (tolerance == null || tolerance.isNegative()) {
      throw new WebhookVerificationException(Reason.TOLERANCE_INVALID);
    }
    String id = headerOf(headers, "webhook-id");
    String timestamp = headerOf(headers, "webhook-timestamp");
    String signatures = headerOf(headers, "webhook-signature");
    if (id.isEmpty() || timestamp.isEmpty() || signatures.isEmpty()) {
      throw new WebhookVerificationException(Reason.HEADERS_MISSING);
    }
    if (!TIMESTAMP_FORM.matcher(timestamp).matches()) {
      throw new WebhookVerificationException(Reason.TIMESTAMP_INVALID);
    }
    // A count of seconds past a long's is digits too, and as far from now as a count can be.
    long seconds;
    try {
      seconds = Long.parseLong(timestamp);
    } catch (NumberFormatException past) {
      throw new WebhookVerificationException(Reason.TIMESTAMP_OUTSIDE_TOLERANCE);
    }
    if (distance(now.getEpochSecond(), seconds) > tolerance.getSeconds()) {
      throw new WebhookVerificationException(Reason.TIMESTAMP_OUTSIDE_TOLERANCE);
    }
    byte[] prefix = (id + "." + timestamp + ".").getBytes(StandardCharsets.UTF_8);
    byte[] content = body == null ? new byte[0] : body;
    byte[] signed = new byte[prefix.length + content.length];
    System.arraycopy(prefix, 0, signed, 0, prefix.length);
    System.arraycopy(content, 0, signed, prefix.length, content.length);
    if (!signedByAny(keys, signatures, signed)) {
      throw new WebhookVerificationException(Reason.SIGNATURE_MISMATCH);
    }
    WebhookEvent event;
    try {
      ObjectMapper mapper = ApiClient.createDefaultObjectMapper();
      event = mapper.readValue(content, WebhookEvent.class);
      if (event != null) {
        // An event of a recipient's turn carries that recipient's id in its data, which the event
        // answers. An event of an envelope carries none there.
        JsonNode recipient = mapper.readTree(content).path("data").path("recipient_id");
        event.setRecipientId(recipient.textValue());
      }
    } catch (IOException | RuntimeException unread) {
      throw new WebhookVerificationException(Reason.BODY_INVALID);
    }
    if (event == null) {
      throw new WebhookVerificationException(Reason.BODY_INVALID);
    }
    return event;
  }

  // How far apart two counts of seconds are, either way. Neither is below 0, so neither the
  // difference nor its negation runs past a long.
  private static long distance(long first, long second) {
    long distance = first - second;
    return distance < 0 ? -distance : distance;
  }

  // The HMAC key of each secret given, or null where none is given or one isn't whsec_ and the
  // base64 of a key.
  private static List<byte[]> keysOf(String[] secrets) {
    if (secrets == null || secrets.length == 0) {
      return null;
    }
    List<byte[]> keys = new ArrayList<>(secrets.length);
    for (String secret : secrets) {
      if (secret == null || !secret.startsWith(SECRET_PREFIX)) {
        return null;
      }
      byte[] key = base64Bytes(secret.substring(SECRET_PREFIX.length()));
      if (key == null || key.length == 0) {
        return null;
      }
      keys.add(key);
    }
    return keys;
  }

  // A header's values, by its name in any case, joined by spaces, or "" where the request has none:
  // each name is matched in any case, in the order of the names as written, and each name's values
  // in the order given. A name is matched by its ASCII letters alone, as an HTTP header's name is
  // ASCII.
  private static String headerOf(Map<String, List<String>> headers, String name) {
    if (headers == null) {
      return "";
    }
    TreeMap<String, List<String>> named = new TreeMap<>();
    for (Map.Entry<String, List<String>> header : headers.entrySet()) {
      if (header.getKey() != null && asciiLowerCase(header.getKey()).equals(name)) {
        named.put(header.getKey(), header.getValue());
      }
    }
    List<String> values = new ArrayList<>();
    for (List<String> written : named.values()) {
      if (written != null) {
        for (String value : written) {
          values.add(value == null ? "" : value);
        }
      }
    }
    return String.join(" ", values);
  }

  // A name with its ASCII capitals made small, and every other character as it is.
  private static String asciiLowerCase(String name) {
    StringBuilder lower = new StringBuilder(name.length());
    for (int i = 0; i < name.length(); i++) {
      char c = name.charAt(i);
      lower.append(c >= 'A' && c <= 'Z' ? (char) (c + ('a' - 'A')) : c);
    }
    return lower.toString();
  }

  // Whether any v1 signature in the header is the HMAC of signed under any of the keys.
  private static boolean signedByAny(List<byte[]> keys, String header, byte[] signed) {
    for (String entry : header.split(" ", -1)) {
      int comma = entry.indexOf(',');
      if (comma < 0 || !entry.substring(0, comma).equals(SIGNATURE_VERSION)) {
        continue;
      }
      byte[] signature = base64Bytes(entry.substring(comma + 1));
      if (signature == null) {
        continue;
      }
      for (byte[] key : keys) {
        if (MessageDigest.isEqual(hmac(key, signed), signature)) {
          return true;
        }
      }
    }
    return false;
  }

  // The HMAC-SHA256 of signed under key, which every JDK holds.
  private static byte[] hmac(byte[] key, byte[] signed) {
    try {
      Mac mac = Mac.getInstance("HmacSHA256");
      mac.init(new SecretKeySpec(key, "HmacSHA256"));
      return mac.doFinal(signed);
    } catch (GeneralSecurityException missing) {
      throw new IllegalStateException("HmacSHA256", missing);
    }
  }

  // The bytes text holds in standard, padded base64, or null where it isn't.
  private static byte[] base64Bytes(String text) {
    if (text.length() % 4 != 0 || !BASE64_FORM.matcher(text).matches()) {
      return null;
    }
    try {
      return Base64.getDecoder().decode(text);
    } catch (IllegalArgumentException unread) {
      return null;
    }
  }
}
