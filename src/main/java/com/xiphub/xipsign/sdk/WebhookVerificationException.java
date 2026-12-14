package com.xiphub.xipsign.sdk;

/**
 * What {@code XipSign.verifyWebhook} throws where it refuses a request: one message, with {@link
 * #getReason()} saying why.
 */
public final class WebhookVerificationException extends Exception {

  private static final long serialVersionUID = 1L;

  private final Reason reason;

  WebhookVerificationException(Reason reason) {
    super(Messages.WEBHOOK_UNVERIFIED);
    this.reason = reason;
  }

  /** Why the request wasn't taken. */
  public Reason getReason() {
    return reason;
  }

  /** Why {@code XipSign.verifyWebhook} refused a request. */
  public enum Reason {
    /** No secret was given, or one isn't {@code whsec_} and the base64 of a key. */
    SECRET_INVALID,

    /** No tolerance was given, or it is less than 0. */
    TOLERANCE_INVALID,

    /**
     * The request has no {@code webhook-id}, {@code webhook-timestamp} or {@code
     * webhook-signature}.
     */
    HEADERS_MISSING,

    /** {@code webhook-timestamp} isn't a count of whole seconds. */
    TIMESTAMP_INVALID,

    /** {@code webhook-timestamp} is further from now than the tolerance. */
    TIMESTAMP_OUTSIDE_TOLERANCE,

    /** The body, signed, isn't an event. */
    BODY_INVALID,

    /** No v1 signature in {@code webhook-signature} is the request's under any secret given. */
    SIGNATURE_MISMATCH
  }
}
