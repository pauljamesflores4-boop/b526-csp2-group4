package com.dentalclinic.view;

import com.dentalclinic.model.Patient;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PatientView {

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

    public PatientView(Scanner scanner) {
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

    public void displayPatientMenu() {

        printSectionHeader("PATIENT MANAGEMENT");

        printMenuOption(1, "Register New Patient");
        printMenuOption(2, "View All Patients");
        printMenuOption(3, "Search Patient by ID");
        printMenuOption(4, "Update Patient Information");
        printMenuOption(5, "Delete Patient");
        printMenuOption(0, "Back to Dashboard");

        printBorder();

        printWhitePrompt("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public Patient getPatientDetails() {

        Patient patient = new Patient();

        printSectionHeader("PATIENT INFORMATION");

        printWhitePrompt("First Name: ");
        patient.setFirstName(scanner.nextLine());

        printWhitePrompt("Last Name: ");
        patient.setLastName(scanner.nextLine());

        printWhitePrompt("Birth Date (YYYY-MM-DD): ");

        try {
            patient.setBirthDate(
                    java.time.LocalDate.parse(scanner.nextLine().trim())
            );
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println(
                    ConsoleColors.WHITE
                            + "Invalid date format."
                            + ConsoleColors.RESET
            );
            return null;
        }

        printWhitePrompt("Gender (Male/Female/Other): ");
        patient.setGender(scanner.nextLine());

        printWhitePrompt("Contact Number: ");
        patient.setContactNumber(scanner.nextLine());

        printWhitePrompt("Address: ");
        patient.setAddress(scanner.nextLine());

        printWhitePrompt("Email (optional): ");
        patient.setEmail(scanner.nextLine());

        return patient;
    }

    public int getPatientId() {
        printWhitePrompt("Enter Patient ID: ");
        return readInt();
    }

    public void displayPatient(Patient patient) {

        if (patient == null) {
            System.out.println(
                    ConsoleColors.WHITE
                            + "\nPatient not found."
                            + ConsoleColors.RESET
            );
            return;
        }

        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                String.valueOf(patient.getPatientId()),
                patient.getFullName(),
                String.valueOf(patient.getBirthDate()),
                patient.getGender(),
                patient.getContactNumber(),
                patient.getAddress(),
                patient.getEmail()
        });

        TableFormatter.printTable(
                "PATIENT DETAILS",
                new String[]{
                        "ID", "FULL NAME", "BIRTH DATE",
                        "GENDER", "CONTACT", "ADDRESS", "EMAIL"
                },
                rows,
                new int[]{5, 25, 13, 10, 16, 28, 28}
        );
    }

    public void displayAllPatients(List<Patient> patients) {

        List<String[]> rows = new ArrayList<>();

        if (patients != null) {
            for (Patient patient : patients) {
                rows.add(new String[]{
                        String.valueOf(patient.getPatientId()),
                        patient.getFullName(),
                        String.valueOf(patient.getBirthDate()),
                        patient.getGender(),
                        patient.getContactNumber(),
                        patient.getAddress(),
                        patient.getEmail()
                });
            }
        }

        TableFormatter.printTable(
                "PATIENT LIST",
                new String[]{
                        "ID", "FULL NAME", "BIRTH DATE",
                        "GENDER", "CONTACT", "ADDRESS", "EMAIL"
                },
                rows,
                new int[]{5, 25, 13, 10, 16, 28, 28}
        );
    }

    public void displaySuccessMessage(String message) {
        System.out.println(
                ConsoleColors.WHITE
                        + "\nSUCCESS: " + message
                        + ConsoleColors.RESET
        );
    }

    public void displayErrorMessage(String message) {
        System.out.println(
                ConsoleColors.WHITE
                        + "\nERROR: " + message
                        + ConsoleColors.RESET
        );
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}