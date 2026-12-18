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
