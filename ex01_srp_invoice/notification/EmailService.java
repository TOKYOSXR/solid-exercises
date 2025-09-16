package notification;

import model.Invoice;

public class EmailService implements NotificationService {
    @Override
    public void send(Invoice invoice) {
        // SMTP, API de e-mail, etc.
        System.out.println("Email sent to " + invoice.getCustomeEmail());
    }
}
