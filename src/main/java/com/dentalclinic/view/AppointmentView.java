
package com.dentalclinic.view;

import com.dentalclinic.model.Appointment;
import com.dentalclinic.model.DentalService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class AppointmentView {

    public class ConsoleColors {

        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";

    }

    private static final int BOX_WIDTH = 60;

    private final Scanner scanner;

    public AppointmentView(Scanner scanner) {
        this.scanner = scanner;
    }

    // ==================== DISPLAY UTILITIES ====================

    private void displayHeader(String title) {
        String border = "+" + "-".repeat(BOX_WIDTH - 2) + "+";

        System.out.println();

        System.out.println(ConsoleColors.BLUE + border + ConsoleColors.RESET);

        int padding = BOX_WIDTH - 2 - title.length();
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;

        System.out.println(ConsoleColors.BLUE
                + "|"
                + " ".repeat(leftPadding)
                + title
                + " ".repeat(rightPadding)
                + "|"
                + ConsoleColors.RESET);

        System.out.println(ConsoleColors.BLUE + border + ConsoleColors.RESET);
    }

    private void displayDivider() {
        System.out.println(ConsoleColors.BLUE
                + "+" + "-".repeat(BOX_WIDTH - 2) + "+"
                + ConsoleColors.RESET);
    }

    private void displayMessage(String type, String message) {
        displayHeader(type);
        System.out.println("  " + message);
        displayDivider();
    }

    // ==================== APPOINTMENT MENU ====================

    public void displayAppointmentMenu() {
        displayHeader("APPOINTMENT MANAGEMENT");

        System.out.println(ConsoleColors.WHITE + "  [1]  Schedule Appointment" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [2]  View All Appointments" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [3]  Search Appointment by ID" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [4]  Update Appointment" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [5]  Update Appointment Status" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [6]  Cancel Appointment" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [7]  Delete Appointment" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [8]  Assign Dental Services" + ConsoleColors.RESET);
        System.out.println(ConsoleColors.WHITE + "  [0]  Back to Dashboard" + ConsoleColors.RESET); displayDivider();
        System.out.print("  Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    // ==================== APPOINTMENT INFORMATION ====================

    public Appointment getAppointmentDetails() {
        Appointment appointment = new Appointment();

        displayHeader("APPOINTMENT INFORMATION");

        System.out.println();
        System.out.print("  Patient ID: ");
        appointment.setPatientId(readInt());

        System.out.print("  Dentist ID: ");
        appointment.setDentistId(readInt());

        try {
            System.out.print("  Appointment Date (YYYY-MM-DD): ");
            appointment.setAppointmentDate(
                    LocalDate.parse(scanner.nextLine().trim())
            );

            System.out.print("  Appointment Time (HH:MM): ");
            appointment.setAppointmentTime(
                    LocalTime.parse(scanner.nextLine().trim())
            );

        } catch (DateTimeParseException e) {
            displayMessage("INVALID INPUT",
                    "Invalid date or time format.");
            return null;
        }

        System.out.print("  Notes: ");
        appointment.setNotes(scanner.nextLine());

        appointment.setAppointmentStatus("Pending");

        return appointment;
    }

    public int getAppointmentId() {
        System.out.print("  Enter Appointment ID: ");
        return readInt();
    }

    // ==================== APPOINTMENT STATUS ====================

    public String getAppointmentStatus() {
        displayHeader("APPOINTMENT STATUS");

        System.out.println();
        System.out.println("  [1]  Pending");
        System.out.println("  [2]  Confirmed");
        System.out.println("  [3]  Checked-In");
        System.out.println("  [4]  In Progress");
        System.out.println("  [5]  Completed");
        System.out.println("  [6]  Cancelled");

        System.out.println();
        displayDivider();
        System.out.print("  Select status: ");

        int choice = readInt();

        switch (choice) {
            case 1:
                return "Pending";
            case 2:
                return "Confirmed";
            case 3:
                return "Checked-In";
            case 4:
                return "In Progress";
            case 5:
                return "Completed";
            case 6:
                return "Cancelled";
            default:
                return null;
        }
    }

    // ==================== APPOINTMENT DISPLAY ====================

    public void displayAppointment(Appointment appointment) {
        if (appointment == null) {
            displayMessage("APPOINTMENT NOT FOUND",
                    "No appointment record was found.");
            return;
        }

        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                String.valueOf(appointment.getAppointmentId()),
                String.valueOf(appointment.getPatientId()),
                String.valueOf(appointment.getDentistId()),
                String.valueOf(appointment.getAppointmentDate()),
                String.valueOf(appointment.getAppointmentTime()),
                appointment.getAppointmentStatus(),
                appointment.getNotes()
        });

        TableFormatter.printTable(
                "APPOINTMENT DETAILS",
                new String[]{
                        "APPOINTMENT ID",
                        "PATIENT ID",
                        "DENTIST ID",
                        "DATE",
                        "TIME",
                        "STATUS",
                        "NOTES"
                },
                rows,
                new int[]{16, 12, 12, 13, 10, 15, 30}
        );
    }

    public void displayAllAppointments(List<Appointment> appointments) {
        List<String[]> rows = new ArrayList<>();

        if (appointments != null) {
            for (Appointment appointment : appointments) {
                rows.add(new String[]{
                        String.valueOf(appointment.getAppointmentId()),
                        String.valueOf(appointment.getPatientId()),
                        String.valueOf(appointment.getDentistId()),
                        String.valueOf(appointment.getAppointmentDate()),
                        String.valueOf(appointment.getAppointmentTime()),
                        appointment.getAppointmentStatus(),
                        appointment.getNotes()
                });
            }
        }

        TableFormatter.printTable(
                "APPOINTMENT LIST",
                new String[]{
                        "APPOINTMENT ID",
                        "PATIENT ID",
                        "DENTIST ID",
                        "DATE",
                        "TIME",
                        "STATUS",
                        "NOTES"
                },
                rows,
                new int[]{16, 12, 12, 13, 10, 15, 30}
        );
    }

    // ==================== DENTAL SERVICE INPUT ====================

    public int getDentalServiceId() {
        System.out.print("  Enter Dental Service ID: ");
        return readInt();
    }

    public int getServiceQuantity() {
        System.out.print("  Enter Quantity: ");
        return readInt();
    }

    // ==================== DENTAL SERVICE DISPLAY ====================

    public void displayAvailableDentalServices(
            List<DentalService> services) {

        List<String[]> rows = new ArrayList<>();

        if (services != null) {
            for (DentalService service : services) {
                rows.add(new String[]{
                        String.valueOf(service.getServiceId()),
                        service.getServiceName(),
                        service.getDescription(),
                        String.valueOf(service.getServiceFee()),
                        service.getStatus()
                });
            }
        }

        TableFormatter.printTable(
                "AVAILABLE DENTAL SERVICES",
                new String[]{
                        "SERVICE ID",
                        "SERVICE NAME",
                        "DESCRIPTION",
                        "SERVICE FEE",
                        "STATUS"
                },
                rows,
                new int[]{12, 25, 40, 15, 15}
        );
    }

    public void displayAssignedService(
            String serviceName,
            int quantity,
            BigDecimal servicePrice) {

        displayHeader("ASSIGNED DENTAL SERVICE");

        System.out.println();
        System.out.println("  Service          : " + serviceName);
        System.out.println("  Quantity         : " + quantity);
        System.out.println("  Price per Service: " + servicePrice);
        System.out.println("  Total            : "
                + servicePrice.multiply(BigDecimal.valueOf(quantity)));

        System.out.println();
        displayDivider();
    }


    public void displaySuccessMessage(String message) {
        displayMessage("SUCCESS", message);
    }

    public void displayErrorMessage(String message) {
        displayMessage("ERROR", message);
    }


    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("  Invalid input. Please enter a valid number.");
            return -1;
        }
    }
}
