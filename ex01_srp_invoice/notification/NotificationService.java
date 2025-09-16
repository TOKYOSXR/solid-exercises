package notification;

import model.Invoice;

public interface NotificationService {
    void send(Invoice invoice);
}
