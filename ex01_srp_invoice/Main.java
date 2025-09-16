import java.util.List;

import model.Invoice;
import notification.EmailService;
import notification.NotificationService;
import repository.InvoiceRepository;
import repository.InvoiceRepositoryImpl;
import service.InvoiceCalculator;
import service.InvoiceService;

public class Main {
    public static void main(String[] args) throws Exception {
        InvoiceRepository repo  = new InvoiceRepositoryImpl();
        NotificationService notifier = new EmailService();
        InvoiceCalculator calculator = new InvoiceCalculator();
        InvoiceService invoiceService = new InvoiceService(repo, notifier, calculator);

        List<Double> items = List.of(100.0, 50.0, 25.0);
        Invoice inv = invoiceService.createInvoice("INV-001", "cliente@email.com", items, 0.1);

        System.out.println("Invoice criado com total: " + inv.getTotal());
        
    }
}
