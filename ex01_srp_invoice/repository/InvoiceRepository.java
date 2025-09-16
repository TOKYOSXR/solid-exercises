package repository;

import model.Invoice;

public interface InvoiceRepository {
    void save(Invoice invoice) throws Exception;

}
