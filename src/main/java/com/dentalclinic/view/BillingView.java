package com.dentalclinic.view;

import com.dentalclinic.model.Invoice;
import com.dentalclinic.model.Payment;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import java.math.BigDecimal;
import java.math.RoundingMode;

import java.util.ArrayList;

public class BillingView {

    private final Scanner scanner;

    public BillingView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayBillingMenu() {
        System.out.println("\n========== BILLING MANAGEMENT ==========");
        System.out.println("1. Manage Invoices");
        System.out.println("2. Manage Payments");
        System.out.println("0. Back to Dashboard");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public void displayInvoiceMenu() {
        System.out.println("\n========== INVOICE MANAGEMENT ==========");
        System.out.println("1. Generate Invoice");
        System.out.println("2. View All Invoices");
        System.out.println("3. Search Invoice by ID");
        System.out.println("4. View Invoice by Appointment ID");
        System.out.println("0. Back");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    public void displayPaymentMenu() {
        System.out.println("\n========== PAYMENT MANAGEMENT ==========");
        System.out.println("1. Record Payment");
        System.out.println("2. View All Payments");
        System.out.println("3. View Payments by Invoice ID");
        System.out.println("4. Search Payment by ID");
        System.out.println("5. Update Payment");
        System.out.println("6. Delete Payment");
        System.out.println("0. Back");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    public Invoice getInvoiceDetails() {
        Invoice invoice = new Invoice();

        System.out.println("\n========== INVOICE INFORMATION ==========");

        System.out.print("Appointment ID: ");
        invoice.setAppointmentId(readInt());

        System.out.print("Patient ID: ");
        invoice.setPatientId(readInt());

        try {
            System.out.print("Invoice Date (YYYY-MM-DD): ");
            invoice.setInvoiceDate(
                    LocalDate.parse(scanner.nextLine())
            );
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return null;
        }

        try {
            System.out.print("Total Amount: ");
            invoice.setTotalAmount(
                    new BigDecimal(scanner.nextLine())
            );
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return null;
        }

        System.out.print("Invoice Status (Unpaid/Partially Paid/Paid): ");
        invoice.setInvoiceStatus(scanner.nextLine());

        return invoice;
    }

    public Payment getPaymentDetails() {
        Payment payment = new Payment();

        System.out.println("\n========== PAYMENT INFORMATION ==========");

        System.out.print("Invoice ID: ");
        payment.setInvoiceId(readInt());

        try {
            System.out.print("Payment Date (YYYY-MM-DD): ");
            payment.setPaymentDate(
                    LocalDate.parse(scanner.nextLine())
            );
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return null;
        }

        try {
            System.out.print("Amount Paid: ");
            payment.setAmountPaid(
                    new BigDecimal(scanner.nextLine())
            );
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount.");
            return null;
        }

        System.out.print("Payment Method: ");
        payment.setPaymentMethod(scanner.nextLine());

        System.out.print("Reference Number: ");
        payment.setReferenceNumber(scanner.nextLine());

        return payment;
    }

    public int getInvoiceId() {
        System.out.print("Enter Invoice ID: ");
        return readInt();
    }

    public int getPaymentId() {
        System.out.print("Enter Payment ID: ");
        return readInt();
    }

    public int getAppointmentId() {
        System.out.print("Enter Appointment ID: ");
        return readInt();
    }


    public void displayInvoice(Invoice invoice) {
        if (invoice == null) {
            System.out.println("\nInvoice not found.");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        BigDecimal amount = invoice.getTotalAmount();

        if (amount == null) {
            amount = BigDecimal.ZERO;
        }

        rows.add(new String[]{
                String.valueOf(invoice.getInvoiceId()),
                String.valueOf(invoice.getAppointmentId()),
                String.valueOf(invoice.getPatientId()),
                String.valueOf(invoice.getInvoiceDate()),
                "₱" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString(),
                invoice.getInvoiceStatus()
        });

        TableFormatter.printTable(
                "INVOICE DETAILS",
                new String[]{
                        "Invoice ID",
                        "Appointment ID",
                        "Patient ID",
                        "Date",
                        "Amount",
                        "Status"
                },
                rows,
                new int[]{10, 14, 10, 12, 12, 18}
        );
    }



    public void displayAllInvoices(List<Invoice> invoices) {
        if (invoices == null || invoices.isEmpty()) {
            System.out.println("\nNo invoice records found.");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        for (Invoice invoice : invoices) {
            BigDecimal amount = invoice.getTotalAmount();

            if (amount == null) {
                amount = BigDecimal.ZERO;
            }

            rows.add(new String[]{
                    String.valueOf(invoice.getInvoiceId()),
                    String.valueOf(invoice.getAppointmentId()),
                    "₱" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString(),
                    invoice.getInvoiceStatus()
            });
        }

        TableFormatter.printTable(
                "INVOICE LIST",
                new String[]{
                        "Invoice ID",
                        "Appointment ID",
                        "Amount",
                        "Status"
                },
                rows,
                new int[]{10, 14, 10, 10}
        );
    }


    public void displayPayment(Payment payment) {
        if (payment == null) {
            System.out.println("\nPayment not found.");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        BigDecimal amount = payment.getAmountPaid();

        if (amount == null) {
            amount = BigDecimal.ZERO;
        }

        rows.add(new String[]{
                String.valueOf(payment.getPaymentId()),
                String.valueOf(payment.getInvoiceId()),
                String.valueOf(payment.getPaymentDate()),
                "₱" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString(),
                payment.getPaymentMethod(),
                payment.getReferenceNumber() == null
                        ? "N/A"
                        : payment.getReferenceNumber()
        });

        TableFormatter.printTable(
                "PAYMENT DETAILS",
                new String[]{
                        "Payment ID",
                        "Invoice ID",
                        "Payment Date",
                        "Amount",
                        "Method",
                        "Reference Number"
                },
                rows,
                new int[]{10, 10, 12, 12, 12, 20}
        );
    }


    public void displayAllPayments(List<Payment> payments) {
        if (payments == null || payments.isEmpty()) {
            System.out.println("\nNo payment records found.");
            return;
        }

        BigDecimal total = BigDecimal.ZERO;
        List<String[]> rows = new ArrayList<>();
        for (Payment payment : payments) {
            BigDecimal amount = payment.getAmountPaid();

            if (amount == null) {
                amount = BigDecimal.ZERO;
            }

            total = total.add(amount);

            rows.add(new String[]{
                    String.valueOf(payment.getPaymentId()),
                    String.valueOf(payment.getInvoiceId()),
                    String.valueOf(payment.getPaymentDate()),
                    "₱" + amount.setScale(2, RoundingMode.HALF_UP).toPlainString(),
                    payment.getPaymentMethod(),
                    payment.getReferenceNumber() == null
                            ? "N/A"
                            : payment.getReferenceNumber()
            });
        }

        TableFormatter.printTable(
                "PAYMENT LIST",
                new String[]{
                        "Payment ID",
                        "Invoice ID",
                        "Payment Date",
                        "Amount",
                        "Method",
                        "Reference Number"
                },
                rows,
                new int[]{10, 10, 12, 12, 12, 20}
        );

        System.out.println("Total Amount Paid: ₱"
                + total.setScale(2, RoundingMode.HALF_UP).toPlainString());
    }


    public void displaySuccessMessage(String message) {
        System.out.println("\n" + message);
    }

    public void displayErrorMessage(String message) {
        System.out.println("\nError: " + message);
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public boolean confirmAction(String message) {
        System.out.print(message + " (Y/N): ");
        String answer = scanner.nextLine().trim();

        return answer.equalsIgnoreCase("Y");
    }
}
