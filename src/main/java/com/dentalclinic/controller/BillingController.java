
package com.dentalclinic.controller;

import com.dentalclinic.model.Invoice;
import com.dentalclinic.model.Payment;
import com.dentalclinic.service.InvoiceService;
import com.dentalclinic.service.PaymentService;
import com.dentalclinic.view.BillingView;

import java.util.List;
import java.util.Optional;

public class BillingController {

    private final InvoiceService invoiceService;
    private final PaymentService paymentService;
    private final BillingView billingView;

    public BillingController(
            InvoiceService invoiceService,
            PaymentService paymentService,
            BillingView billingView) {
        this.invoiceService = invoiceService;
        this.paymentService = paymentService;
        this.billingView = billingView;
    }

    public void manageBilling() {
        int choice;

        do {
            billingView.displayBillingMenu();
            choice = billingView.getMenuChoice();

            switch (choice) {
                case 1:
                    manageInvoices();
                    break;
                case 2:
                    managePayments();
                    break;
                case 0:
                    break;
                default:
                    billingView.displayErrorMessage("Invalid menu choice.");
            }
        } while (choice != 0);
    }

    private void manageInvoices() {
        int choice;

        do {
            billingView.displayInvoiceMenu();
            choice = billingView.getMenuChoice();

            switch (choice) {
                case 1:
                    generateInvoice();
                    break;
                case 2:
                    viewAllInvoices();
                    break;
                case 3:
                    searchInvoice();
                    break;
                case 4:
                    viewInvoiceByAppointment();
                    break;
                case 0:
                    break;
                default:
                    billingView.displayErrorMessage("Invalid invoice menu choice.");
            }
        } while (choice != 0);
    }

    private void generateInvoice() {
        int appointmentId = billingView.getAppointmentId();

        if (appointmentId <= 0) {
            billingView.displayErrorMessage("Invalid appointment ID.");
            return;
        }

        boolean success = invoiceService.generateInvoice(appointmentId);

        if (success) {
            billingView.displaySuccessMessage("Invoice generated successfully!");
        } else {
            billingView.displayErrorMessage(
                    "Failed to generate invoice. Make sure the appointment is completed and has assigned services."
            );
        }
    }

    private void viewAllInvoices() {
        List<Invoice> invoices = invoiceService.getAllInvoices();
        billingView.displayAllInvoices(invoices);
    }

    private void searchInvoice() {
        int invoiceId = billingView.getInvoiceId();

        if (invoiceId <= 0) {
            billingView.displayErrorMessage("Invalid invoice ID.");
            return;
        }

        Optional<Invoice> invoice =
                invoiceService.getInvoiceById(invoiceId);

        billingView.displayInvoice(invoice.orElse(null));
    }

    private void viewInvoiceByAppointment() {
        int appointmentId = billingView.getAppointmentId();

        if (appointmentId <= 0) {
            billingView.displayErrorMessage("Invalid appointment ID.");
            return;
        }

        Optional<Invoice> invoice =
                invoiceService.getInvoiceByAppointmentId(appointmentId);

        billingView.displayInvoice(invoice.orElse(null));
    }

    private void managePayments() {
        int choice;

        do {
            billingView.displayPaymentMenu();
            choice = billingView.getMenuChoice();

            switch (choice) {
                case 1:
                    recordPayment();
                    break;
                case 2:
                    viewAllPayments();
                    break;
                case 3:
                    viewPaymentsByInvoice();
                    break;
                case 4:
                    searchPayment();
                    break;
                case 5:
                    updatePayment();
                    break;
                case 6:
                    deletePayment();
                    break;
                case 0:
                    break;
                default:
                    billingView.displayErrorMessage("Invalid payment menu choice.");
            }
        } while (choice != 0);
    }

    private void recordPayment() {
        Payment payment = billingView.getPaymentDetails();

        if (payment == null) {
            billingView.displayErrorMessage("Invalid payment information.");
            return;
        }

        boolean success = paymentService.recordPayment(payment);

        if (success) {
            billingView.displaySuccessMessage("Payment recorded successfully!");
        } else {
            billingView.displayErrorMessage(
                    "Failed to record payment. Please check the invoice and payment details."
            );
        }
    }

    private void viewAllPayments() {
        List<Payment> payments = paymentService.getAllPayments();
        billingView.displayAllPayments(payments);
    }

    private void viewPaymentsByInvoice() {
        int invoiceId = billingView.getInvoiceId();

        if (invoiceId <= 0) {
            billingView.displayErrorMessage("Invalid invoice ID.");
            return;
        }

        List<Payment> payments =
                paymentService.getPaymentsByInvoiceId(invoiceId);

        billingView.displayAllPayments(payments);
    }

    private void searchPayment() {
        int paymentId = billingView.getPaymentId();

        if (paymentId <= 0) {
            billingView.displayErrorMessage("Invalid payment ID.");
            return;
        }

        Optional<Payment> payment =
                paymentService.getPaymentById(paymentId);

        billingView.displayPayment(payment.orElse(null));
    }

    private void updatePayment() {
        int paymentId = billingView.getPaymentId();

        if (paymentId <= 0) {
            billingView.displayErrorMessage("Invalid payment ID.");
            return;
        }

        Optional<Payment> existingPayment =
                paymentService.getPaymentById(paymentId);

        if (existingPayment.isEmpty()) {
            billingView.displayErrorMessage("Payment not found.");
            return;
        }

        billingView.displayPayment(existingPayment.get());

        billingView.displaySuccessMessage(
                "Enter the updated payment information."
        );

        Payment updatedPayment = billingView.getPaymentDetails();

        if (updatedPayment == null) {
            billingView.displayErrorMessage("Invalid payment information.");
            return;
        }

        updatedPayment.setPaymentId(paymentId);

        boolean success = paymentService.updatePayment(updatedPayment);

        if (success) {
            billingView.displaySuccessMessage("Payment updated successfully!");
        } else {
            billingView.displayErrorMessage(
                    "Failed to update payment. Please check the invoice and payment details."
            );
        }
    }

    private void deletePayment() {
        int paymentId = billingView.getPaymentId();

        if (paymentId <= 0) {
            billingView.displayErrorMessage("Invalid payment ID.");
            return;
        }

        Optional<Payment> existingPayment =
                paymentService.getPaymentById(paymentId);

        if (existingPayment.isEmpty()) {
            billingView.displayErrorMessage("Payment not found.");
            return;
        }

        billingView.displayPayment(existingPayment.get());

        boolean confirmed = billingView.confirmAction(
                "Are you sure you want to delete this payment?"
        );

        if (!confirmed) {
            billingView.displaySuccessMessage("Payment deletion cancelled.");
            return;
        }

        boolean success = paymentService.deletePayment(paymentId);

        if (success) {
            billingView.displaySuccessMessage("Payment deleted successfully!");
        } else {
            billingView.displayErrorMessage("Failed to delete payment.");
        }
    }
}
