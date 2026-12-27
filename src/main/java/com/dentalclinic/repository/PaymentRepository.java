package com.dentalclinic.repository;

import com.dentalclinic.model.Payment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository {

    List<Payment> findAll();

    Optional<Payment> findById(int paymentId);

    List<Payment> findByInvoiceId(int invoiceId);

    List<Payment> findByDate(LocalDate paymentDate);

    List<Payment> findByPaymentMethod(String paymentMethod);

    Optional<Payment> findByReferenceNumber(String referenceNumber);

    boolean save(Payment payment);

    boolean saveAndUpdateInvoiceStatus(
            Payment payment, String invoiceStatus);

    boolean update(Payment payment);

    boolean delete(int paymentId);

    boolean updateAndRecalculateInvoiceStatuses(
            Payment payment, int oldInvoiceId);

    boolean deleteAndRecalculateInvoiceStatus(
            int paymentId, int invoiceId);
}