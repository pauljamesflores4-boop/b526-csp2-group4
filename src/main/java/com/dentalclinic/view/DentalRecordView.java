
package com.dentalclinic.view;

import com.dentalclinic.model.DentalRecord;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class DentalRecordView {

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

    public DentalRecordView(Scanner scanner) {
        this.scanner = scanner;
    }

    private void printBorder() {
        System.out.println(ConsoleColors.BLUE
                + "+" + "-".repeat(INNER_WIDTH) + "+"
                + ConsoleColors.RESET);
    }

    private void printCenteredLine(String text) {
        int padding = Math.max(0, INNER_WIDTH - text.length());
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;

        System.out.println(ConsoleColors.BLUE
                + "|" + " ".repeat(leftPadding)
                + text
                + " ".repeat(rightPadding) + "|"
                + ConsoleColors.RESET);
    }

    private void printWhiteLine(String text) {
        int padding = Math.max(0, INNER_WIDTH - text.length());

        System.out.println(ConsoleColors.WHITE
                + "|" + text
                + " ".repeat(padding) + "|"
                + ConsoleColors.RESET);
    }

    private void printMenuOption(int number, String description) {
        String numberText = String.format("[%d]", number);
        int padding = Math.max(0, INNER_WIDTH - numberText.length()
                - 1 - description.length());

        System.out.println(
                ConsoleColors.BLUE + "|" + numberText
                        + ConsoleColors.RESET
                        + ConsoleColors.WHITE + " " + description
                        + " ".repeat(padding) + "|"
                        + ConsoleColors.RESET
        );
    }

    private void printWhitePrompt(String message) {
        System.out.print(ConsoleColors.WHITE
                + message
                + ConsoleColors.RESET);
    }

    private void printRecordInformationHeader() {
        System.out.println();
        printBorder();
        printCenteredLine("DENTAL RECORD INFORMATION");
        printBorder();
    }

    public void displayDentalRecordMenu() {
        System.out.println();

        printBorder();
        printCenteredLine("DENTAL RECORD MANAGEMENT");
        printBorder();

        printMenuOption(1, "Add Dental Record");
        printMenuOption(2, "View All Dental Records");
        printMenuOption(3, "Search Record by ID");
        printMenuOption(4, "Update Dental Record");
        printMenuOption(5, "Delete Dental Record");
        printMenuOption(0, "Back to Dashboard");

        printBorder();

        printWhitePrompt("Enter your choice: ");
    }

    public void displayDentistDentalRecordMenu() {
        System.out.println();

        printBorder();
        printCenteredLine("MY DENTAL RECORDS");
        printBorder();

        printMenuOption(1, "Create Dental Record");
        printMenuOption(2, "View My Dental Records");
        printMenuOption(3, "Search My Dental Record");
        printMenuOption(4, "Update My Dental Record");
        printMenuOption(5, "Delete My Dental Record");
        printMenuOption(0, "Back to Dashboard");

        printBorder();

        printWhitePrompt("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public DentalRecord getDentalRecordDetails() {
        DentalRecord record = new DentalRecord();

        printRecordInformationHeader();

        printWhitePrompt("Patient ID: ");
        record.setPatientId(readInt());

        printWhitePrompt("Dentist ID: ");
        record.setDentistId(readInt());

        printWhitePrompt("Appointment ID: ");
        record.setAppointmentId(readInt());

        printWhitePrompt("Tooth Number: ");
        record.setToothNumber(scanner.nextLine());

        printWhitePrompt("Diagnosis: ");
        record.setDiagnosis(scanner.nextLine());

        printWhitePrompt("Prescription: ");
        record.setPrescription(scanner.nextLine());

        printWhitePrompt("Treatment Notes: ");
        record.setTreatmentNotes(scanner.nextLine());

        try {
            printWhitePrompt("Record Date (YYYY-MM-DD): ");
            record.setRecordDate(LocalDate.parse(scanner.nextLine()));
        } catch (DateTimeParseException e) {
            System.out.println(ConsoleColors.WHITE
                    + "Invalid date format."
                    + ConsoleColors.RESET);
            return null;
        }

        return record;
    }

    public DentalRecord getDentistDentalRecordDetails() {
        DentalRecord record = new DentalRecord();

        printRecordInformationHeader();

        printWhitePrompt("Patient ID: ");
        record.setPatientId(readInt());

        printWhitePrompt("Appointment ID: ");
        record.setAppointmentId(readInt());

        printWhitePrompt("Tooth Number: ");
        record.setToothNumber(scanner.nextLine());

        printWhitePrompt("Diagnosis: ");
        record.setDiagnosis(scanner.nextLine());

        printWhitePrompt("Prescription: ");
        record.setPrescription(scanner.nextLine());

        printWhitePrompt("Treatment Notes: ");
        record.setTreatmentNotes(scanner.nextLine());

        try {
            printWhitePrompt("Record Date (YYYY-MM-DD): ");
            record.setRecordDate(LocalDate.parse(scanner.nextLine()));
        } catch (DateTimeParseException e) {
            System.out.println(ConsoleColors.WHITE
                    + "Invalid date format."
                    + ConsoleColors.RESET);
            return null;
        }

        return record;
    }

    public int getRecordId() {
        printWhitePrompt("Enter Record ID: ");
        return readInt();
    }

    public void displayDentalRecord(DentalRecord record) {
        if (record == null) {
            System.out.println(ConsoleColors.WHITE
                    + "\nDental record not found."
                    + ConsoleColors.RESET);
            return;
        }

        System.out.println();

        printBorder();
        printCenteredLine("DENTAL RECORD DETAILS");
        printBorder();

        System.out.printf(
                ConsoleColors.BLUE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "FIELD", "DETAILS"
        );

        System.out.println(ConsoleColors.BLUE
                + "----------------------------------------------------------------"
                + ConsoleColors.RESET);

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Record ID", record.getRecordId()
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Patient ID", record.getPatientId()
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Dentist ID", record.getDentistId()
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Appointment ID", record.getAppointmentId()
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Tooth Number", record.getToothNumber()
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Diagnosis", truncate(record.getDiagnosis(), 36)
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Prescription", truncate(record.getPrescription(), 36)
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Treatment Notes", truncate(record.getTreatmentNotes(), 36)
        );

        System.out.printf(
                ConsoleColors.WHITE + "| %-20s | %-36s |%n"
                        + ConsoleColors.RESET,
                "Record Date", record.getRecordDate()
        );

        System.out.println(ConsoleColors.BLUE
                + "================================================================"
                + ConsoleColors.RESET);
    }

    public void displayAllDentalRecords(List<DentalRecord> records) {
        if (records == null || records.isEmpty()) {
            System.out.println(ConsoleColors.WHITE
                    + "\nNo dental records found."
                    + ConsoleColors.RESET);
            return;
        }

        System.out.println();

        System.out.println(ConsoleColors.BLUE
                + "=============================================================================================================================="
                + ConsoleColors.RESET);

        System.out.println(ConsoleColors.BLUE
                + "                                                   DENTAL RECORD LIST"
                + ConsoleColors.RESET);

        System.out.println(ConsoleColors.BLUE
                + "=============================================================================================================================="
                + ConsoleColors.RESET);

        System.out.printf(
                ConsoleColors.BLUE
                        + "| %-10s | %-10s | %-10s | %-14s | %-12s | %-35s | %-12s |%n"
                        + ConsoleColors.RESET,
                "RECORD ID",
                "PATIENT ID",
                "DENTIST ID",
                "APPOINTMENT ID",
                "TOOTH NO.",
                "DIAGNOSIS",
                "RECORD DATE"
        );

        System.out.println(ConsoleColors.BLUE
                + "=============================================================================================================================="
                + ConsoleColors.RESET);

        for (DentalRecord record : records) {
            System.out.printf(
                    ConsoleColors.WHITE
                            + "| %-10d | %-10d | %-10d | %-14d | %-12s | %-35s | %-12s |%n"
                            + ConsoleColors.RESET,
                    record.getRecordId(),
                    record.getPatientId(),
                    record.getDentistId(),
                    record.getAppointmentId(),
                    record.getToothNumber(),
                    truncate(record.getDiagnosis(), 35),
                    record.getRecordDate()
            );
        }

        System.out.println(ConsoleColors.BLUE
                + "=============================================================================================================================="
                + ConsoleColors.RESET);

        System.out.println(ConsoleColors.WHITE
                + "Total Records: " + records.size()
                + ConsoleColors.RESET);
    }

    public void displaySuccessMessage(String message) {
        System.out.println(ConsoleColors.WHITE
                + "\n" + message
                + ConsoleColors.RESET);
    }

    public void displayErrorMessage(String message) {
        System.out.println(ConsoleColors.WHITE
                + "\nError: " + message
                + ConsoleColors.RESET);
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String truncate(String value, int maxLength) {
        if (value == null) {
            return "";
        }

        if (value.length() > maxLength) {
            return value.substring(0, maxLength - 3) + "...";
        }

        return value;
    }

}
