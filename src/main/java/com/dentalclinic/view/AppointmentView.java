package com.dentalclinic.view;

import com.dentalclinic.model.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.dentalclinic.model.DentalService;
import java.math.BigDecimal;

public class AppointmentView {

    private final Scanner scanner;

    public AppointmentView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayAppointmentMenu() {
        System.out.println("\n========== APPOINTMENT MANAGEMENT ==========");
        System.out.println("1. Schedule Appointment");
        System.out.println("2. View All Appointments");
        System.out.println("3. Search Appointment by ID");
        System.out.println("4. Update Appointment");
        System.out.println("5. Update Appointment Status");
        System.out.println("6. Cancel Appointment");
        System.out.println("7. Delete Appointment");
        System.out.println("8. Assign Dental Services to Appointment");
        System.out.println("0. Back to Dashboard");
        System.out.println("============================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public Appointment getAppointmentDetails() {
        Appointment appointment = new Appointment();

        System.out.println("\n========== APPOINTMENT INFORMATION ==========");

        System.out.print("Patient ID: ");
        appointment.setPatientId(readInt());

        System.out.print("Dentist ID: ");
        appointment.setDentistId(readInt());

        try {
            System.out.print("Appointment Date (YYYY-MM-DD): ");
            appointment.setAppointmentDate(
                    LocalDate.parse(scanner.nextLine().trim())
            );

            System.out.print("Appointment Time (HH:MM): ");
            appointment.setAppointmentTime(
                    LocalTime.parse(scanner.nextLine().trim())
            );

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date or time format.");
            return null;
        }

        System.out.print("Notes: ");
        appointment.setNotes(scanner.nextLine());

        appointment.setAppointmentStatus("Pending");

        return appointment;
    }

    public int getAppointmentId() {
        System.out.print("Enter Appointment ID: ");
        return readInt();
    }

    public String getAppointmentStatus() {
        System.out.println("\nAppointment Status Options:");
        System.out.println("1. Pending");
        System.out.println("2. Confirmed");
        System.out.println("3. Checked-In");
        System.out.println("4. In Progress");
        System.out.println("5. Completed");
        System.out.println("6. Cancelled");
        System.out.print("Select status: ");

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

    public void displayAppointment(Appointment appointment) {
        if (appointment == null) {
            System.out.println("\nAppointment not found.");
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

    public void displaySuccessMessage(String message) {
        System.out.println("\n" + message);
    }
    public void displayErrorMessage(String message) {
        System.out.println("\nError: " + message);
    }
    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            return -1;
        }
    }

    public int getDentalServiceId() {
        System.out.print("Enter Dental Service ID: ");
        return readInt();
    }

    public int getServiceQuantity() {
        System.out.print("Enter Quantity: ");
        return readInt();
    }

    public void displayAvailableDentalServices(List<DentalService> services) {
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
            BigDecimal servicePrice
    ) {
        System.out.println("\n========== ASSIGNED DENTAL SERVICE ==========");
        System.out.println("Service: " + serviceName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per Service: " + servicePrice);
        System.out.println("Total: " +
                servicePrice.multiply(BigDecimal.valueOf(quantity)));
    }
}
