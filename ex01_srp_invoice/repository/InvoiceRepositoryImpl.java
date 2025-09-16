package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import model.Invoice;

public class InvoiceRepositoryImpl implements InvoiceRepository {

    @Override
     public void save(Invoice invoice) throws Exception {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/app","user","pass")) {
            PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO invoice(id,total) VALUES (?,?)"
            );
            ps.setString(1, invoice.getId());
            ps.setDouble(2, invoice.getTotal());
            ps.executeUpdate();
        }
    }
}
