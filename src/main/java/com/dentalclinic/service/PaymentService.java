
package com.dentalclinic.service;

import com.dentalclinic.model.Payment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PaymentService {

    List<Payment> getAllPayments();

    Optional<Payment> getPaymentById(int paymentId);

    List<Payment> getPaymentsByInvoiceId(int invoiceId);

    List<Payment> getPaymentsByDate(LocalDate paymentDate);

    List<Payment> getPaymentsByMethod(String paymentMethod);

    boolean recordPayment(Payment payment);

    boolean updatePayment(Payment payment);

    boolean deletePayment(int paymentId);
}
