package com.dentalclinic.service;

import com.dentalclinic.model.Invoice;
import com.dentalclinic.model.Payment;
import com.dentalclinic.repository.InvoiceRepository;
import com.dentalclinic.repository.PaymentRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final InvoiceRepository invoiceRepository;

    public PaymentServiceImpl(
            PaymentRepository paymentRepository,
            InvoiceRepository invoiceRepository) {

        this.paymentRepository = paymentRepository;
        this.invoiceRepository = invoiceRepository;
    }

    @Override
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    @Override
    public Optional<Payment> getPaymentById(int paymentId) {

        if (paymentId <= 0) {
            return Optional.empty();
        }

        return paymentRepository.findById(paymentId);
    }

    @Override
    public List<Payment> getPaymentsByInvoiceId(int invoiceId) {

        if (invoiceId <= 0) {
            return List.of();
        }

        return paymentRepository.findByInvoiceId(invoiceId);
    }

    @Override
    public List<Payment> getPaymentsByDate(LocalDate paymentDate) {

        if (paymentDate == null) {
            return List.of();
        }

        return paymentRepository.findByDate(paymentDate);
    }

    @Override
    public List<Payment> getPaymentsByMethod(String paymentMethod) {

        if (paymentMethod == null || paymentMethod.isBlank()) {
            return List.of();
        }

        return paymentRepository.findByPaymentMethod(paymentMethod);
    }

    @Override
    public boolean recordPayment(Payment payment) {

        if (!isValidPayment(payment)) {
            return false;
        }

        normalizeReferenceNumber(payment);

        if (isDuplicateReferenceNumber(
                payment.getReferenceNumber(), 0)) {
            return false;
        }

        Optional<Invoice> invoiceOptional =
                invoiceRepository.findById(payment.getInvoiceId());

        if (invoiceOptional.isEmpty()) {
            return false;
        }

        Invoice invoice = invoiceOptional.get();

        if ("Paid".equals(invoice.getInvoiceStatus())) {
            return false;
        }

        BigDecimal totalPaid =
                calculateTotalPaid(payment.getInvoiceId());

        BigDecimal newTotalPaid =
                totalPaid.add(payment.getAmountPaid());

        if (newTotalPaid.compareTo(invoice.getTotalAmount()) > 0) {
            return false;
        }

        String newInvoiceStatus =
                determineInvoiceStatus(invoice, newTotalPaid);

        return paymentRepository.saveAndUpdateInvoiceStatus(
                payment, newInvoiceStatus);
    }

    @Override
    public boolean updatePayment(Payment payment) {

        if (!isValidPayment(payment) ||
                payment.getPaymentId() <= 0) {
            return false;
        }

        normalizeReferenceNumber(payment);

        if (isDuplicateReferenceNumber(
                payment.getReferenceNumber(),
                payment.getPaymentId())) {
            return false;
        }

        Optional<Payment> existingOptional =
                paymentRepository.findById(payment.getPaymentId());

        if (existingOptional.isEmpty()) {
            return false;
        }

        Payment existingPayment = existingOptional.get();

        Optional<Invoice> newInvoiceOptional =
                invoiceRepository.findById(payment.getInvoiceId());

        if (newInvoiceOptional.isEmpty()) {
            return false;
        }

        Invoice newInvoice = newInvoiceOptional.get();

        BigDecimal totalPaid = BigDecimal.ZERO;

        List<Payment> payments =
                paymentRepository.findByInvoiceId(payment.getInvoiceId());

        for (Payment existing : payments) {

            if (existing.getPaymentId() != payment.getPaymentId()) {
                totalPaid = totalPaid.add(existing.getAmountPaid());
            }
        }

        BigDecimal newTotalPaid =
                totalPaid.add(payment.getAmountPaid());

        if (newTotalPaid.compareTo(newInvoice.getTotalAmount()) > 0) {
            return false;
        }

        boolean updated = paymentRepository.update(payment);

        if (!updated) {
            return false;
        }

        if (existingPayment.getInvoiceId() != payment.getInvoiceId()) {

            Optional<Invoice> oldInvoiceOptional =
                    invoiceRepository.findById(
                            existingPayment.getInvoiceId());

            if (oldInvoiceOptional.isPresent()) {

                Invoice oldInvoice = oldInvoiceOptional.get();

                BigDecimal oldInvoiceTotalPaid =
                        calculateTotalPaid(oldInvoice.getInvoiceId());

                if (!updateInvoiceStatus(
                        oldInvoice, oldInvoiceTotalPaid)) {
                    return false;
                }
            }
        }

        return updateInvoiceStatus(newInvoice, newTotalPaid);
    }

    @Override
    public boolean deletePayment(int paymentId) {

        if (paymentId <= 0) {
            return false;
        }

        Optional<Payment> paymentOptional =
                paymentRepository.findById(paymentId);

        if (paymentOptional.isEmpty()) {
            return false;
        }

        Payment payment = paymentOptional.get();

        boolean deleted = paymentRepository.delete(paymentId);

        if (!deleted) {
            return false;
        }

        Optional<Invoice> invoiceOptional =
                invoiceRepository.findById(payment.getInvoiceId());

        if (invoiceOptional.isEmpty()) {
            return false;
        }

        Invoice invoice = invoiceOptional.get();

        BigDecimal totalPaid =
                calculateTotalPaid(invoice.getInvoiceId());

        return updateInvoiceStatus(invoice, totalPaid);
    }

    private BigDecimal calculateTotalPaid(int invoiceId) {

        BigDecimal totalPaid = BigDecimal.ZERO;

        List<Payment> payments =
                paymentRepository.findByInvoiceId(invoiceId);

        for (Payment payment : payments) {

            if (payment.getAmountPaid() != null) {
                totalPaid = totalPaid.add(payment.getAmountPaid());
            }
        }

        return totalPaid;
    }

    private String determineInvoiceStatus(
            Invoice invoice, BigDecimal totalPaid) {

        if (totalPaid.compareTo(BigDecimal.ZERO) <= 0) {
            return "Unpaid";
        } else if (totalPaid.compareTo(invoice.getTotalAmount()) >= 0) {
            return "Paid";
        } else {
            return "Partially Paid";
        }
    }

    private boolean updateInvoiceStatus(
            Invoice invoice, BigDecimal totalPaid) {

        invoice.setInvoiceStatus(
                determineInvoiceStatus(invoice, totalPaid));

        return invoiceRepository.update(invoice);
    }

    private boolean isDuplicateReferenceNumber(
            String referenceNumber, int excludedPaymentId) {

        if (referenceNumber == null || referenceNumber.isBlank()) {
            return false;
        }

        Optional<Payment> existingPayment =
                paymentRepository.findByReferenceNumber(
                        referenceNumber.trim());

        return existingPayment.isPresent()
                && existingPayment.get().getPaymentId() != excludedPaymentId;
    }

    private void normalizeReferenceNumber(Payment payment) {

        String referenceNumber = payment.getReferenceNumber();

        if (referenceNumber == null || referenceNumber.isBlank()) {
            payment.setReferenceNumber(null);
        } else {
            payment.setReferenceNumber(referenceNumber.trim());
        }
    }

    private boolean isValidPayment(Payment payment) {

        if (payment == null) {
            return false;
        }

        if (payment.getInvoiceId() <= 0) {
            return false;
        }

        if (payment.getPaymentDate() == null ||
                payment.getAmountPaid() == null) {
            return false;
        }

        if (payment.getAmountPaid().compareTo(BigDecimal.ZERO) <= 0) {
            return false;
        }

        return payment.getPaymentMethod() != null
                && !payment.getPaymentMethod().isBlank();
    }
}
