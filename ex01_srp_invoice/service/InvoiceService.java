package service;

import java.util.List;

import model.Invoice;
import notification.NotificationService;
import repository.InvoiceRepository;


public class InvoiceService {
    private final InvoiceRepository repository;
    private final NotificationService notifier;
    private final InvoiceCalculator calculator;

    public InvoiceService(InvoiceRepository repository,
                          NotificationService notifier,
                          InvoiceCalculator calculator) {
        this.repository = repository;
        this.notifier = notifier;
        this.calculator = calculator;
    }

    public Invoice createInvoice(String id, String email, List<Double> items, double tax) throws Exception {
        double total = calculator.calculateTotal(items, tax);
        Invoice invoice = new Invoice(id, email, total);
        repository.save(invoice);
        notifier.send(invoice);
        return invoice;
    }
}
