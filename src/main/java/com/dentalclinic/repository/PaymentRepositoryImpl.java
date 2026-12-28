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

    @Override
    public List<Payment> findAll() {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                ORDER BY payment_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                payments.add(mapResultSetToPayment(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payments;
    }

    @Override
    public Optional<Payment> findById(int paymentId) {

        String sql = """
                SELECT * FROM payments
                WHERE payment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, paymentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToPayment(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<Payment> findByInvoiceId(int invoiceId) {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                WHERE invoice_id = ?
                ORDER BY payment_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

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

    @Override
    public List<Payment> findByDate(LocalDate paymentDate) {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                WHERE payment_date = ?
                ORDER BY payment_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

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

    @Override
    public List<Payment> findByPaymentMethod(String paymentMethod) {

        List<Payment> payments = new ArrayList<>();

        String sql = """
                SELECT * FROM payments
                WHERE payment_method = ?
                ORDER BY payment_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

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

    @Override
    public Optional<Payment> findByReferenceNumber(
            String referenceNumber) {

        String sql = """
                SELECT * FROM payments
                WHERE reference_number = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, referenceNumber);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToPayment(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public boolean save(Payment payment) {

        String sql = """
                INSERT INTO payments
                (invoice_id, payment_date, amount_paid,
                 payment_method, reference_number)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getInvoiceId());
            statement.setDate(
                    2, Date.valueOf(payment.getPaymentDate()));
            statement.setBigDecimal(3, payment.getAmountPaid());
            statement.setString(4, payment.getPaymentMethod());
            statement.setString(5, payment.getReferenceNumber());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean saveAndUpdateInvoiceStatus(
            Payment payment, String invoiceStatus) {

        String insertPaymentSql = """
                INSERT INTO payments
                (invoice_id, payment_date, amount_paid,
                 payment_method, reference_number)
                VALUES (?, ?, ?, ?, ?)
                """;

        String updateInvoiceSql = """
                UPDATE invoices
                SET invoice_status = ?
                WHERE invoice_id = ?
                """;

        try (Connection connection = DbConnection.connect()) {

            connection.setAutoCommit(false);

            try {
                int insertedRows;

                try (PreparedStatement paymentStatement =
                             connection.prepareStatement(insertPaymentSql)) {

                    paymentStatement.setInt(
                            1, payment.getInvoiceId());

                    paymentStatement.setDate(
                            2, Date.valueOf(payment.getPaymentDate()));

                    paymentStatement.setBigDecimal(
                            3, payment.getAmountPaid());

                    paymentStatement.setString(
                            4, payment.getPaymentMethod());

                    paymentStatement.setString(
                            5, payment.getReferenceNumber());

                    insertedRows = paymentStatement.executeUpdate();
                }

                if (insertedRows <= 0) {
                    connection.rollback();
                    return false;
                }

                int updatedRows;

                try (PreparedStatement invoiceStatement =
                             connection.prepareStatement(updateInvoiceSql)) {

                    invoiceStatement.setString(1, invoiceStatus);
                    invoiceStatement.setInt(
                            2, payment.getInvoiceId());

                    updatedRows = invoiceStatement.executeUpdate();
                }

                if (updatedRows <= 0) {
                    connection.rollback();
                    return false;
                }

                connection.commit();
                return true;

            } catch (SQLException e) {
                connection.rollback();
                e.printStackTrace();
                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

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
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, payment.getInvoiceId());
            statement.setDate(
                    2, Date.valueOf(payment.getPaymentDate()));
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

    @Override
    public boolean delete(int paymentId) {

        String sql = """
                DELETE FROM payments
                WHERE payment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, paymentId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateAndRecalculateInvoiceStatuses(
            Payment payment, int oldInvoiceId) {

        String updatePaymentSql = """
            UPDATE payments
            SET invoice_id = ?,
                payment_date = ?,
                amount_paid = ?,
                payment_method = ?,
                reference_number = ?
            WHERE payment_id = ?
            """;

        try (Connection connection = DbConnection.connect()) {

            connection.setAutoCommit(false);

            try {
                // Lock both invoices in a consistent order.
                java.util.Set<Integer> invoiceIds =
                        new java.util.TreeSet<>();

                invoiceIds.add(oldInvoiceId);
                invoiceIds.add(payment.getInvoiceId());

                for (int invoiceId : invoiceIds) {
                    lockInvoice(connection, invoiceId);
                }

                // Confirm that the payment exists.
                String lockPaymentSql = """
                    SELECT payment_id
                    FROM payments
                    WHERE payment_id = ?
                    FOR UPDATE
                    """;

                try (PreparedStatement statement =
                             connection.prepareStatement(lockPaymentSql)) {

                    statement.setInt(1, payment.getPaymentId());

                    try (ResultSet resultSet = statement.executeQuery()) {
                        if (!resultSet.next()) {
                            throw new SQLException("Payment not found.");
                        }
                    }
                }


                int updatedRows;

                try (PreparedStatement statement =
                             connection.prepareStatement(updatePaymentSql)) {

                    statement.setInt(1, payment.getInvoiceId());
                    statement.setDate(
                            2, Date.valueOf(payment.getPaymentDate()));
                    statement.setBigDecimal(3, payment.getAmountPaid());
                    statement.setString(4, payment.getPaymentMethod());
                    statement.setString(5, payment.getReferenceNumber());
                    statement.setInt(6, payment.getPaymentId());

                    updatedRows = statement.executeUpdate();
                }

                if (updatedRows <= 0) {
                    throw new SQLException("Payment update failed.");
                }

                // Recalculate the old and new invoice statuses.
                for (int invoiceId : invoiceIds) {
                    recalculateInvoiceStatus(connection, invoiceId);
                }

                connection.commit();
                return true;

            } catch (SQLException e) {
                connection.rollback();
                e.printStackTrace();
                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    @Override
    public boolean deleteAndRecalculateInvoiceStatus(
            int paymentId, int invoiceId) {

        String deletePaymentSql = """
            DELETE FROM payments
            WHERE payment_id = ?
            AND invoice_id = ?
            """;

        try (Connection connection = DbConnection.connect()) {

            connection.setAutoCommit(false);

            try {
                // Lock the invoice before changing its payment records.
                lockInvoice(connection, invoiceId);

                int deletedRows;

                try (PreparedStatement statement =
                             connection.prepareStatement(deletePaymentSql)) {

                    statement.setInt(1, paymentId);
                    statement.setInt(2, invoiceId);
                    deletedRows = statement.executeUpdate();
                }

                if (deletedRows <= 0) {
                    throw new SQLException("Payment not found.");
                }

                // Recalculate the invoice after deletion.
                recalculateInvoiceStatus(connection, invoiceId);

                connection.commit();
                return true;

            } catch (SQLException e) {
                connection.rollback();
                e.printStackTrace();
                return false;

            } finally {
                connection.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    private void lockInvoice(Connection connection, int invoiceId)
            throws SQLException {

        String sql = """
            SELECT invoice_id
            FROM invoices
            WHERE invoice_id = ?
            FOR UPDATE
            """;

        try (PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, invoiceId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    throw new SQLException(
                            "Invoice not found: " + invoiceId);
                }
            }
        }
    }


    private void recalculateInvoiceStatus(
            Connection connection, int invoiceId) throws SQLException {

        String invoiceSql = """
            SELECT total_amount
            FROM invoices
            WHERE invoice_id = ?
            """;

        java.math.BigDecimal totalAmount;

        try (PreparedStatement statement =
                     connection.prepareStatement(invoiceSql)) {

            statement.setInt(1, invoiceId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (!resultSet.next()) {
                    throw new SQLException(
                            "Invoice not found: " + invoiceId);
                }

                totalAmount = resultSet.getBigDecimal("total_amount");
            }
        }

        String paymentSql = """
            SELECT COALESCE(SUM(amount_paid), 0) AS total_paid
            FROM payments
            WHERE invoice_id = ?
            """;

        java.math.BigDecimal totalPaid;

        try (PreparedStatement statement =
                     connection.prepareStatement(paymentSql)) {

            statement.setInt(1, invoiceId);

            try (ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                totalPaid = resultSet.getBigDecimal("total_paid");
            }
        }

        String status;

        if (totalPaid.compareTo(java.math.BigDecimal.ZERO) <= 0) {
            status = "Unpaid";
        } else if (totalPaid.compareTo(totalAmount) >= 0) {
            status = "Paid";
        } else {
            status = "Partially Paid";
        }

        String updateInvoiceSql = """
            UPDATE invoices
            SET invoice_status = ?
            WHERE invoice_id = ?
            """;

        try (PreparedStatement statement =
                     connection.prepareStatement(updateInvoiceSql)) {

            statement.setString(1, status);
            statement.setInt(2, invoiceId);
            statement.executeUpdate();
        }
    }

    private Payment mapResultSetToPayment(ResultSet resultSet)
            throws SQLException {

        Payment payment = new Payment();

        payment.setPaymentId(resultSet.getInt("payment_id"));
        payment.setInvoiceId(resultSet.getInt("invoice_id"));

        payment.setPaymentDate(
                resultSet.getDate("payment_date").toLocalDate());

        payment.setAmountPaid(
                resultSet.getBigDecimal("amount_paid"));

        payment.setPaymentMethod(
                resultSet.getString("payment_method"));

        payment.setReferenceNumber(
                resultSet.getString("reference_number"));

        return payment;


    }
}