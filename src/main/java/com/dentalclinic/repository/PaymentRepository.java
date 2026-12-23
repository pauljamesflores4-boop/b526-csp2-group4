
package com.dentalclinic.repository;

import com.dentalclinic.model.Payment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository {

    // Retrieve all payments
    List<Payment> findAll();

    // Find payment by ID
    Optional<Payment> findById(int paymentId);

    // Find payments by invoice ID
    List<Payment> findByInvoiceId(int invoiceId);

    // Find payments by payment date
    List<Payment> findByDate(LocalDate paymentDate);

    // Find payments by payment method
    List<Payment> findByPaymentMethod(String paymentMethod);

    // Save a new payment
    boolean save(Payment payment);

    // Update an existing payment
    boolean update(Payment payment);

    // Delete a payment
    boolean delete(int paymentId);
}
