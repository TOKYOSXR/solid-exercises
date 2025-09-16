import implementations.EmailNotifier;
import implementations.PushNoitfier;
import implementations.SmsNotifier;
import interfaces.EmailSender;
import interfaces.PushSender;
import interfaces.SmsSender;
import services.NotificationService;

public class Main {
    public static void main(String[] args) {
        EmailSender email = new EmailNotifier();
        SmsSender sms = new SmsNotifier();
        PushSender push = new PushNoitfier();

        NotificationService service = new NotificationService(email, sms, push);
        service.sendWelcome("user@example.com", "+551199999999", "device_token_123");
    }
}
