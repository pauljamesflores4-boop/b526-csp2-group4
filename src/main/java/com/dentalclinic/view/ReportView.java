package com.dentalclinic.view;

import com.dentalclinic.model.Appointment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ReportView {

    public class ConsoleColors {

        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";

        private ConsoleColors() {
        }
    }

    private static final int BOX_WIDTH = 60;
    private static final int INNER_WIDTH = BOX_WIDTH - 2;

    private final Scanner scanner;

    public ReportView(Scanner scanner) {
        this.scanner = scanner;
    }

    private void printBorder() {
        System.out.println(
                ConsoleColors.BLUE
                        + "+" + "-".repeat(INNER_WIDTH) + "+"
                        + ConsoleColors.RESET
        );
    }

    private void printCenteredLine(String text) {
        int totalPadding = INNER_WIDTH - text.length();
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;

        System.out.println(
                ConsoleColors.BLUE
                        + "|"
                        + " ".repeat(Math.max(0, leftPadding))
                        + text
                        + " ".repeat(Math.max(0, rightPadding))
                        + "|"
                        + ConsoleColors.RESET
        );
    }

    private void printMenuOption(int number, String description) {
        System.out.println(
                ConsoleColors.BLUE + "|" + ConsoleColors.RESET
                        + " "
                        + ConsoleColors.BLUE + "[" + number + "]"
                        + ConsoleColors.RESET
                        + ConsoleColors.WHITE + " " + description
                        + ConsoleColors.RESET
                        + " ".repeat(
                        Math.max(
                                0,
                                INNER_WIDTH - description.length() - 6
                        )
                )
                        + ConsoleColors.BLUE + "|" + ConsoleColors.RESET
        );
    }

    private void printSectionHeader(String title) {
        System.out.println();

        printBorder();
        printCenteredLine(title);
        printBorder();
    }

    private void printWhitePrompt(String message) {
        System.out.print(
                ConsoleColors.WHITE + message + ConsoleColors.RESET
        );
    }

    private void printWhiteLine(String message) {
        System.out.println(
                ConsoleColors.WHITE + message + ConsoleColors.RESET
        );
    }

    public void displayReportMenu() {

        printSectionHeader("REPORTS");

        printMenuOption(1, "Daily Appointments");
        printMenuOption(2, "Monthly Appointments");
        printMenuOption(3, "Total Patients");
        printMenuOption(4, "Total Revenue");
        printMenuOption(5, "Total Unpaid Balance");
        printMenuOption(6, "Most Used Dental Services");
        printMenuOption(0, "Back to Dashboard");

        printBorder();

        printWhitePrompt("Enter your choice: ");
    }

    public int getMenuChoice() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public LocalDate getReportDate() {
        try {
            printWhitePrompt("Enter date (YYYY-MM-DD): ");
            return LocalDate.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            printWhiteLine("Invalid date format.");
            return null;
        }
    }

    public YearMonth getReportMonth() {
        try {
            printWhitePrompt("Enter month (YYYY-MM): ");
            return YearMonth.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            printWhiteLine("Invalid month format.");
            return null;
        }
    }

    public LocalDate[] getDateRange() {
        try {
            printWhitePrompt("Start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine());

            printWhitePrompt("End date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine());

            if (endDate.isBefore(startDate)) {
                printWhiteLine(
                        "End date cannot be earlier than start date."
                );
                return null;
            }

            return new LocalDate[]{startDate, endDate};

        } catch (DateTimeParseException e) {
            printWhiteLine("Invalid date format.");
            return null;
        }
    }

    public void displayAppointmentReport(List<Appointment> appointments) {

        System.out.println();

        if (appointments == null || appointments.isEmpty()) {
            printSectionHeader("APPOINTMENT REPORT");
            printWhiteLine("No appointments found for this period.");
            return;
        }

        String[] headers = {
                "APPOINTMENT ID",
                "PATIENT ID",
                "DENTIST ID",
                "DATE",
                "TIME",
                "STATUS"
        };

        int[] widths = {16, 13, 13, 14, 12, 16};

        List<String[]> rows = new ArrayList<>();

        for (Appointment appointment : appointments) {
            rows.add(new String[]{
                    String.valueOf(appointment.getAppointmentId()),
                    String.valueOf(appointment.getPatientId()),
                    String.valueOf(appointment.getDentistId()),
                    String.valueOf(appointment.getAppointmentDate()),
                    String.valueOf(appointment.getAppointmentTime()),
                    String.valueOf(appointment.getAppointmentStatus())
            });
        }

        TableFormatter.printTable(
                "APPOINTMENT REPORT",
                headers,
                rows,
                widths
        );
    }

    public void displayTotalPatients(int totalPatients) {

        printSectionHeader("PATIENT REPORT");

        printWhiteLine(
                "Total Registered Patients: " + totalPatients
        );
    }

    public void displayRevenueReport(BigDecimal totalRevenue) {

        printSectionHeader("REVENUE REPORT");

        printWhiteLine(
                "Total Revenue: "
                        + (totalRevenue == null
                        ? BigDecimal.ZERO
                        : totalRevenue)
        );
    }

    public void displayFinancialSummary(
            LocalDate reportDate,
            BigDecimal totalInvoiced,
            BigDecimal totalPayments,
            BigDecimal unpaidBalance) {

        printBorder();
        printCenteredLine("FINANCIAL SUMMARY REPORT");
        printBorder();

        printSummaryLine(
                "Report Date:",
                reportDate.format(
                        java.time.format.DateTimeFormatter.ofPattern("MMMM dd, yyyy")
                )
        );

        printBorder();

        printSummaryLine(
                "Total Invoiced Amount:",
                "₱" + totalInvoiced.toString()
        );

        printSummaryLine(
                "Total Payments Received:",
                "₱" + totalPayments.toString()
        );

        printBorder();

        printSummaryLine(
                "TOTAL UNPAID BALANCE:",
                "₱" + unpaidBalance.toString()
        );

        printBorder();
    }

    private void printSummaryLine(String label, String value) {
        int spaces = INNER_WIDTH - label.length() - value.length();

        System.out.println(
                ConsoleColors.WHITE
                        + "| " + label
                        + " ".repeat(Math.max(1, spaces - 1))
                        + value + " |"
                        + ConsoleColors.RESET
        );
    }

    public void displayMostUsedServices(Map<String, Integer> services) {

        System.out.println();

        // Retains the original wider report layout.
        String border = "+" + "-".repeat(64) + "+";

        System.out.println(
                ConsoleColors.BLUE + border + ConsoleColors.RESET
        );

        printWideCenteredLine("MOST USED DENTAL SERVICES", 64);

        System.out.println(
                ConsoleColors.BLUE + border + ConsoleColors.RESET
        );

        if (services == null || services.isEmpty()) {

            printWideWhiteLine(
                    "No dental service usage records found.",
                    64
            );

        } else {

            System.out.printf(
                    ConsoleColors.WHITE + "%n%-8s %-38s %15s%n"
                            + ConsoleColors.RESET,
                    "RANK",
                    "DENTAL SERVICE",
                    "TOTAL USAGE"
            );

            System.out.println(
                    ConsoleColors.BLUE
                            + "-".repeat(64)
                            + ConsoleColors.RESET
            );

            int rank = 1;

            for (Map.Entry<String, Integer> entry : services.entrySet()) {
                System.out.printf(
                        ConsoleColors.WHITE + "%-8d %-38s %12d units%n"
                                + ConsoleColors.RESET,
                        rank++,
                        entry.getKey(),
                        entry.getValue()
                );
            }
        }

        System.out.println(
                ConsoleColors.BLUE + border + ConsoleColors.RESET
        );
    }

    private void printWideCenteredLine(String text, int width) {
        int totalPadding = width - text.length();
        int leftPadding = totalPadding / 2;
        int rightPadding = totalPadding - leftPadding;

        System.out.println(
                ConsoleColors.BLUE
                        + "|"
                        + " ".repeat(Math.max(0, leftPadding))
                        + text
                        + " ".repeat(Math.max(0, rightPadding))
                        + "|"
                        + ConsoleColors.RESET
        );
    }

    private void printWideWhiteLine(String text, int width) {
        System.out.println(
                ConsoleColors.WHITE
                        + String.format("%-" + width + "s", text)
                        + ConsoleColors.RESET
        );
    }

    public void displaySuccessMessage(String message) {
        printWhiteLine("\n" + message);
    }

    public void displayErrorMessage(String message) {
        printWhiteLine("\nError: " + message);
    }
}