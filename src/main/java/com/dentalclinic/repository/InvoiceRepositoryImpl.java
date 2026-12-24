
package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.Invoice;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InvoiceRepositoryImpl implements InvoiceRepository {

    @Override
    public List<Invoice> findAll() {

        List<Invoice> invoices = new ArrayList<>();

        String sql = """
                SELECT * FROM invoices
                ORDER BY invoice_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                invoices.add(mapResultSetToInvoice(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return invoices;
    }

    @Override
    public Optional<Invoice> findById(int invoiceId) {

        String sql = """
                SELECT * FROM invoices
                WHERE invoice_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, invoiceId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(mapResultSetToInvoice(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public Optional<Invoice> findByAppointmentId(int appointmentId) {

        String sql = """
                SELECT * FROM invoices
                WHERE appointment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(mapResultSetToInvoice(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<Invoice> findByPatientId(int patientId) {

        List<Invoice> invoices = new ArrayList<>();

        String sql = """
                SELECT * FROM invoices
                WHERE patient_id = ?
                ORDER BY invoice_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patientId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    invoices.add(mapResultSetToInvoice(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return invoices;
    }

    @Override
    public List<Invoice> findByStatus(String invoiceStatus) {

        List<Invoice> invoices = new ArrayList<>();

        String sql = """
                SELECT * FROM invoices
                WHERE invoice_status = ?
                ORDER BY invoice_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, invoiceStatus);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    invoices.add(mapResultSetToInvoice(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return invoices;
    }

    @Override
    public List<Invoice> findByDate(LocalDate invoiceDate) {

        List<Invoice> invoices = new ArrayList<>();

        String sql = """
                SELECT * FROM invoices
                WHERE invoice_date = ?
                ORDER BY invoice_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDate(1, Date.valueOf(invoiceDate));

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    invoices.add(mapResultSetToInvoice(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return invoices;
    }

    @Override
    public boolean save(Invoice invoice) {

        String sql = """
                INSERT INTO invoices
                (appointment_id, patient_id, invoice_date,
                 total_amount, invoice_status)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, invoice.getAppointmentId());
            statement.setInt(2, invoice.getPatientId());
            statement.setDate(3, Date.valueOf(invoice.getInvoiceDate()));
            statement.setBigDecimal(4, invoice.getTotalAmount());
            statement.setString(5, invoice.getInvoiceStatus());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean update(Invoice invoice) {

        String sql = """
                UPDATE invoices
                SET appointment_id = ?,
                    patient_id = ?,
                    invoice_date = ?,
                    total_amount = ?,
                    invoice_status = ?
                WHERE invoice_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, invoice.getAppointmentId());
            statement.setInt(2, invoice.getPatientId());
            statement.setDate(3, Date.valueOf(invoice.getInvoiceDate()));
            statement.setBigDecimal(4, invoice.getTotalAmount());
            statement.setString(5, invoice.getInvoiceStatus());
            statement.setInt(6, invoice.getInvoiceId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean delete(int invoiceId) {

        String sql = """
                DELETE FROM invoices
                WHERE invoice_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, invoiceId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private Invoice mapResultSetToInvoice(ResultSet resultSet)
            throws SQLException {

        Invoice invoice = new Invoice();

        invoice.setInvoiceId(resultSet.getInt("invoice_id"));
        invoice.setAppointmentId(resultSet.getInt("appointment_id"));
        invoice.setPatientId(resultSet.getInt("patient_id"));
        invoice.setInvoiceDate(
                resultSet.getDate("invoice_date").toLocalDate()
        );
        invoice.setTotalAmount(resultSet.getBigDecimal("total_amount"));
        invoice.setInvoiceStatus(
                resultSet.getString("invoice_status")
        );

        return invoice;
    }
}
