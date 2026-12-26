package com.xiphub.xipsign.sdk;

import java.time.Duration;

// The SDK's defaults: the one place each is set, which the code and its specs read, and which a
// call may replace with a value of its own.
final class Defaults {

  // How long a call waits for its answer, unless the builder is given its own.
  static final Duration TIMEOUT = Duration.ofSeconds(120);

  // How far a webhook's webhook-timestamp may be from now, either way, for verifyWebhook to take
  // it, unless it is given its own: Standard Webhooks' five minutes.
  static final Duration WEBHOOK_TOLERANCE = Duration.ofMinutes(5);

  // Where a key is made: the developer console's Keys, which the message for a missing key names.
  static final String API_KEYS_URL = "https://developer.xipsign.com/console/keys";

  private Defaults() {}
}
