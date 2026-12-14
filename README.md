# xipsign-java

XipSign's API for Java, generated from its OpenAPI document, and a check that each webhook came
from XipSign.

## Send a document

Make a key in the [developer console](https://developer.xipsign.com/console/keys), then:

```java
import com.xiphub.xipsign.sdk.XipSign;
import com.xiphub.xipsign.sdk.model.CreateEnvelope;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeDocumentsInner;
import com.xiphub.xipsign.sdk.model.CreateEnvelopeRecipientsInner;
import com.xiphub.xipsign.sdk.model.EnvelopeCreated;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.OffsetDateTime;
import java.util.Base64;
import java.util.UUID;

class SendADocument {
  public static void main(String[] args) throws Exception {
    XipSign xipsign = new XipSign(System.getenv("XIPSIGN_KEY"));
    byte[] pdf = Files.readAllBytes(Path.of("Closing agreement.pdf"));

    EnvelopeCreated envelope =
        xipsign.createEnvelope(
            UUID.randomUUID().toString(),
            new CreateEnvelope()
                .title("Closing agreement, 12 Alder Court")
                .addDocumentsItem(
                    new CreateEnvelopeDocumentsInner()
                        .name("Closing agreement.pdf")
                        .contentType("application/pdf")
                        .contentBase64(Base64.getEncoder().encodeToString(pdf)))
                .addRecipientsItem(
                    new CreateEnvelopeRecipientsInner()
                        .name("Jordan Reyes")
                        .email("jordan.reyes@example.com")
                        .role("signer"))
                .expiresAt(OffsetDateTime.now().plusDays(30)));
    System.out.println(envelope.getId());
  }
}
```

Each method is an operation of the API, named by its operation id. Where the API refuses a call,
the method throws an `ApiException` that `XipSign.refusal` reads.

## Verify a webhook

```java
import com.xiphub.xipsign.sdk.WebhookVerificationException;
import com.xiphub.xipsign.sdk.XipSign;
import com.xiphub.xipsign.sdk.model.WebhookEvent;
import java.util.List;
import java.util.Map;

class Receiver {
  static WebhookEvent received(byte[] body, Map<String, List<String>> headers)
      throws WebhookVerificationException {
    return XipSign.verifyWebhook(body, headers, System.getenv("XIPSIGN_WEBHOOK_SECRET"));
  }
}
```

It answers the event, or throws a `WebhookVerificationException` whose `getReason()` says why.
