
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

    public class ConsoleColors {

        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";

    }

    private final Scanner scanner;

    public BillingView(Scanner scanner) {
        this.scanner = scanner;
    }

    // ==================== DISPLAY UTILITIES ====================

    private void printBlue(String text) {
        System.out.println(ConsoleColors.BLUE + text + ConsoleColors.RESET);
    }

    private void printWhite(String text) {
        System.out.println(ConsoleColors.WHITE + text + ConsoleColors.RESET);
    }

    private void printWhitePrompt(String text) {
        System.out.print(ConsoleColors.WHITE + text + ConsoleColors.RESET);
    }

    // ==================== BILLING MENU ====================

    public void displayBillingMenu() {
        printBlue("\n========== BILLING MANAGEMENT ==========");

        printWhite("1. Manage Invoices");
        printWhite("2. Manage Payments");
        printWhite("0. Back to Dashboard");

        printBlue("========================================");
        printWhitePrompt("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    // ==================== INVOICE MENU ====================

    public void displayInvoiceMenu() {
        printBlue("\n========== INVOICE MANAGEMENT ==========");

        printWhite("1. Generate Invoice");
        printWhite("2. View All Invoices");
        printWhite("3. Search Invoice by ID");
        printWhite("4. View Invoice by Appointment ID");
        printWhite("0. Back");

        printBlue("========================================");
        printWhitePrompt("Enter your choice: ");
    }

    // ==================== PAYMENT MENU ====================

    public void displayPaymentMenu() {
        printBlue("\n========== PAYMENT MANAGEMENT ==========");

        printWhite("1. Record Payment");
        printWhite("2. View All Payments");
        printWhite("3. View Payments by Invoice ID");
        printWhite("4. Search Payment by ID");
        printWhite("5. Update Payment");
        printWhite("6. Delete Payment");
        printWhite("0. Back");

        printBlue("========================================");
        printWhitePrompt("Enter your choice: ");
    }

    // ==================== INVOICE INFORMATION ====================

    public Invoice getInvoiceDetails() {
        Invoice invoice = new Invoice();

        printBlue("\n========== INVOICE INFORMATION ==========");

        printWhitePrompt("Appointment ID: ");
        invoice.setAppointmentId(readInt());

        printWhitePrompt("Patient ID: ");
        invoice.setPatientId(readInt());

        try {
            printWhitePrompt("Invoice Date (YYYY-MM-DD): ");
            invoice.setInvoiceDate(
                    LocalDate.parse(scanner.nextLine())
            );
        } catch (DateTimeParseException e) {
            printWhite("Invalid date format.");
            return null;
        }

        try {
            printWhitePrompt("Total Amount: ");
            invoice.setTotalAmount(
                    new BigDecimal(scanner.nextLine())
            );
        } catch (NumberFormatException e) {
            printWhite("Invalid amount.");
            return null;
        }

        printWhitePrompt("Invoice Status (Unpaid/Partially Paid/Paid): ");
        invoice.setInvoiceStatus(scanner.nextLine());

        return invoice;
    }

    // ==================== PAYMENT INFORMATION ====================

    public Payment getPaymentDetails() {
        Payment payment = new Payment();

        printBlue("\n========== PAYMENT INFORMATION ==========");

        printWhitePrompt("Invoice ID: ");
        payment.setInvoiceId(readInt());

        try {
            printWhitePrompt("Payment Date (YYYY-MM-DD): ");
            payment.setPaymentDate(
                    LocalDate.parse(scanner.nextLine())
            );
        } catch (DateTimeParseException e) {
            printWhite("Invalid date format.");
            return null;
        }

        try {
            printWhitePrompt("Amount Paid: ");
            payment.setAmountPaid(
                    new BigDecimal(scanner.nextLine())
            );
        } catch (NumberFormatException e) {
            printWhite("Invalid amount.");
            return null;
        }

        printWhitePrompt("Payment Method: ");
        payment.setPaymentMethod(scanner.nextLine());

        printWhitePrompt("Reference Number: ");
        payment.setReferenceNumber(scanner.nextLine());

        return payment;
    }

    // ==================== ID INPUT ====================

    public int getInvoiceId() {
        printWhitePrompt("Enter Invoice ID: ");
        return readInt();
    }

    public int getPaymentId() {
        printWhitePrompt("Enter Payment ID: ");
        return readInt();
    }

    public int getAppointmentId() {
        printWhitePrompt("Enter Appointment ID: ");
        return readInt();
    }

    // ==================== INVOICE DISPLAY ====================

    public void displayInvoice(Invoice invoice) {
        if (invoice == null) {
            printWhite("\nInvoice not found.");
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
            printWhite("\nNo invoice records found.");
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

    // ==================== PAYMENT DISPLAY ====================

    public void displayPayment(Payment payment) {
        if (payment == null) {
            printWhite("\nPayment not found.");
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
            printWhite("\nNo payment records found.");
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

        printWhite("Total Amount Paid: ₱"
                + total.setScale(2, RoundingMode.HALF_UP).toPlainString());
    }

    // ==================== SYSTEM MESSAGES ====================

    public void displaySuccessMessage(String message) {
        printWhite("\n" + message);
    }

    public void displayErrorMessage(String message) {
        printWhite("\nError: " + message);
    }

    // ==================== INPUT VALIDATION ====================

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            printWhite("Invalid input. Please enter a valid number.");
            return -1;
        }
    }

    public boolean confirmAction(String message) {
        printWhitePrompt(message + " (Y/N): ");
        String answer = scanner.nextLine().trim();

        return answer.equalsIgnoreCase("Y");
    }
}
