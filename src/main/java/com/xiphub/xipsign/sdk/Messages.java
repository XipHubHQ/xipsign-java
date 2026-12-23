package com.xiphub.xipsign.sdk;

// The SDK's own messages, each what happened and what to do. Their text never holds a key, a
// secret, a signature or any of an answer. A call's own three, where its id is missing, where
// it is given an Authorization and where its answer can't be read, are scripts/generate.sh's,
// which writes them into the calls.
final class Messages {

  // The builder's, where its base URL is neither https nor http on this machine: the key would go
  // in the clear.
  static final String NOT_HTTPS = "baseUrl needs an https address.";

  // WebhookVerificationException's, where a request isn't one XipSign signed with your secret.
  static final String WEBHOOK_UNVERIFIED = "XipSign couldn't verify this webhook. Don't act on it.";

  private Messages() {}

  // The client's, where it is given no key or token a request can carry: call is how it was given,
  // new XipSign(apiKey) or XipSign.builder(apiKey).
  static String apiKeyMissing(String call) {
    return "XipSign needs your API key or access token: "
        + call
        + ". Make an API key at "
        + Defaults.API_KEYS_URL
        + ".";
  }
}
