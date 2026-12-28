package com.dentalclinic.view;

import com.dentalclinic.model.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.math.BigDecimal;
import java.time.LocalDate;

public class ReportView {

    private final Scanner scanner;
    public ReportView(Scanner scanner) {
        this.scanner = scanner;
    }
    public void displayReportMenu() {
        System.out.println("\n========== REPORTS ==========");
        System.out.println("1. Daily Appointments");
        System.out.println("2. Monthly Appointments");
        System.out.println("3. Total Patients");
        System.out.println("4. Total Revenue");
        System.out.println("5. Total Unpaid Balance");
        System.out.println("6. Most Used Dental Services");
        System.out.println("0. Back to Dashboard");
        System.out.println("=============================");
        System.out.print("Enter your choice: ");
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
            System.out.print("Enter date (YYYY-MM-DD): ");
            return LocalDate.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return null;
        }
    }

    public YearMonth getReportMonth() {
        try {
            System.out.print("Enter month (YYYY-MM): ");
            return YearMonth.parse(scanner.nextLine());
        } catch (DateTimeParseException e) {
            System.out.println("Invalid month format.");
            return null;
        }
    }

    public LocalDate[] getDateRange() {
        try {
            System.out.print("Start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(scanner.nextLine());

            System.out.print("End date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(scanner.nextLine());

            if (endDate.isBefore(startDate)) {
                System.out.println("End date cannot be earlier than start date.");
                return null;
            }

            return new LocalDate[]{startDate, endDate};

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return null;
        }
    }


    public void displayAppointmentReport(List<Appointment> appointments) {
        System.out.println("\n========== APPOINTMENT REPORT ==========");

        if (appointments == null || appointments.isEmpty()) {
            System.out.println("No appointments found for this period.");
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

        List<String[]> rows = new java.util.ArrayList<>();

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

        TableFormatter.printTable("APPOINTMENT REPORT", headers, rows, widths);
    }


    public void displayTotalPatients(int totalPatients) {
        System.out.println("\n========== PATIENT REPORT ==========");
        System.out.println("Total Registered Patients: " + totalPatients);
    }

    public void displayRevenueReport(BigDecimal totalRevenue) {
        System.out.println("\n========== REVENUE REPORT ==========");
        System.out.println("Total Revenue: " +
                (totalRevenue == null ? BigDecimal.ZERO : totalRevenue));
    }



    public void displayFinancialSummary(
            BigDecimal totalInvoiced,
            BigDecimal totalPayments,
            BigDecimal unpaidBalance) {

        System.out.println("\n");
        System.out.println("========================================================");
        System.out.println("                 FINANCIAL SUMMARY REPORT               ");
        System.out.println("========================================================");
        System.out.printf("%-35s %s%n",
                "Report Date:",
                LocalDate.now().format(
                        java.time.format.DateTimeFormatter.ofPattern("MMMM dd, yyyy")));
        System.out.println("--------------------------------------------------------");

        System.out.printf("%-35s ₱%,.2f%n",
                "Total Invoiced Amount:", totalInvoiced);

        System.out.printf("%-35s ₱%,.2f%n",
                "Total Payments Received:", totalPayments);

        System.out.println("--------------------------------------------------------");

        System.out.printf("%-35s ₱%,.2f%n",
                "TOTAL UNPAID BALANCE:", unpaidBalance);

        System.out.println("========================================================");
    }




    public void displayMostUsedServices(Map<String, Integer> services) {

        System.out.println("\n");
        System.out.println("================================================================");
        System.out.println("                    MOST USED DENTAL SERVICES                   ");
        System.out.println("================================================================");

        if (services == null || services.isEmpty()) {
            System.out.println("\n             No dental service usage records found.");
        } else {
            System.out.printf("%n%-8s %-38s %15s%n",
                    "RANK", "DENTAL SERVICE", "TOTAL USAGE");

            System.out.println("----------------------------------------------------------------");

            int rank = 1;

            for (Map.Entry<String, Integer> entry : services.entrySet()) {
                System.out.printf("%-8d %-38s %12d units%n",
                        rank++,
                        entry.getKey(),
                        entry.getValue());
            }
        }
        System.out.println("================================================================");
    }


    public void displaySuccessMessage(String message) {
        System.out.println("\n" + message);
    }
    public void displayErrorMessage(String message) {
        System.out.println("\nError: " + message);
    }
}
