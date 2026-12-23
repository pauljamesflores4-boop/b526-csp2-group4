
package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.Payment;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PaymentRepositoryImpl implements PaymentRepository {

    // 1. FIND ALL PAYMENTS
    @Override
    public List<Payment> findAll() {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                ORDER BY payment_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                payments.add(mapResultSetToPayment(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }

    // 2. FIND PAYMENT BY ID
    @Override
    public Optional<Payment> findById(int paymentId) {

        String sql = """
                SELECT * FROM payments
                WHERE payment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, paymentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(mapResultSetToPayment(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    // 3. FIND PAYMENTS BY INVOICE ID
    @Override
    public List<Payment> findByInvoiceId(int invoiceId) {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                WHERE invoice_id = ?
                ORDER BY payment_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, invoiceId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    payments.add(mapResultSetToPayment(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }

    // 4. FIND PAYMENTS BY DATE
    @Override
    public List<Payment> findByDate(LocalDate paymentDate) {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                WHERE payment_date = ?
                ORDER BY payment_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDate(1, Date.valueOf(paymentDate));

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    payments.add(mapResultSetToPayment(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }

    // 5. FIND PAYMENTS BY PAYMENT METHOD
    @Override
    public List<Payment> findByPaymentMethod(String paymentMethod) {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                WHERE payment_method = ?
                ORDER BY payment_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, paymentMethod);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    payments.add(mapResultSetToPayment(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }

    // 6. SAVE PAYMENT
    @Override
    public boolean save(Payment payment) {

        String sql = """
                INSERT INTO payments
                (invoice_id, payment_date, amount_paid,
                 payment_method, reference_number)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getInvoiceId());
            statement.setDate(2, Date.valueOf(payment.getPaymentDate()));
            statement.setBigDecimal(3, payment.getAmountPaid());
            statement.setString(4, payment.getPaymentMethod());
            statement.setString(5, payment.getReferenceNumber());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 7. UPDATE PAYMENT
    @Override
    public boolean update(Payment payment) {

        String sql = """
                UPDATE payments
                SET invoice_id = ?,
                    payment_date = ?,
                    amount_paid = ?,
                    payment_method = ?,
                    reference_number = ?
                WHERE payment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getInvoiceId());
            statement.setDate(2, Date.valueOf(payment.getPaymentDate()));
            statement.setBigDecimal(3, payment.getAmountPaid());
            statement.setString(4, payment.getPaymentMethod());
            statement.setString(5, payment.getReferenceNumber());
            statement.setInt(6, payment.getPaymentId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 8. DELETE PAYMENT
    @Override
    public boolean delete(int paymentId) {

        String sql = """
                DELETE FROM payments
                WHERE payment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, paymentId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 9. MAP RESULT SET TO PAYMENT OBJECT
    private Payment mapResultSetToPayment(ResultSet resultSet)
            throws SQLException {

        Payment payment = new Payment();

        payment.setPaymentId(resultSet.getInt("payment_id"));
        payment.setInvoiceId(resultSet.getInt("invoice_id"));
        payment.setPaymentDate(
                resultSet.getDate("payment_date").toLocalDate()
        );
        payment.setAmountPaid(resultSet.getBigDecimal("amount_paid"));
        payment.setPaymentMethod(resultSet.getString("payment_method"));
        payment.setReferenceNumber(resultSet.getString("reference_number"));

        return payment;
    }
}
