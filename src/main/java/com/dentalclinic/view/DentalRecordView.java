package com.dentalclinic.view;

import com.dentalclinic.model.DentalRecord;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class DentalRecordView {

    private final Scanner scanner;

    public DentalRecordView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayDentalRecordMenu() {
        System.out.println("\n========== DENTAL RECORD MANAGEMENT ==========");
        System.out.println("1. Add Dental Record");
        System.out.println("2. View All Dental Records");
        System.out.println("3. Search Record by ID");
        System.out.println("4. Update Dental Record");
        System.out.println("5. Delete Dental Record");
        System.out.println("0. Back to Dashboard");
        System.out.println("==============================================");
        System.out.print("Enter your choice: ");
    }

    public void displayDentistDentalRecordMenu() {
        System.out.println("\n========== MY DENTAL RECORDS ==========");
        System.out.println("1. Create Dental Record");
        System.out.println("2. View My Dental Records");
        System.out.println("3. Search My Dental Record");
        System.out.println("4. Update My Dental Record");
        System.out.println("5. Delete My Dental Record");
        System.out.println("0. Back to Dashboard");
        System.out.println("=======================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public DentalRecord getDentalRecordDetails() {
        DentalRecord record = new DentalRecord();

        System.out.println("\n========== DENTAL RECORD INFORMATION ==========");

        System.out.print("Patient ID: ");
        record.setPatientId(readInt());

        System.out.print("Dentist ID: ");
        record.setDentistId(readInt());

        System.out.print("Appointment ID: ");
        record.setAppointmentId(readInt());

        System.out.print("Tooth Number: ");
        record.setToothNumber(scanner.nextLine());

        System.out.print("Diagnosis: ");
        record.setDiagnosis(scanner.nextLine());

        System.out.print("Prescription: ");
        record.setPrescription(scanner.nextLine());

        System.out.print("Treatment Notes: ");
        record.setTreatmentNotes(scanner.nextLine());

        try {
            System.out.print("Record Date (YYYY-MM-DD): ");
            record.setRecordDate(LocalDate.parse(scanner.nextLine()));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return null;
        }

        return record;
    }

    public DentalRecord getDentistDentalRecordDetails() {
        DentalRecord record = new DentalRecord();

        System.out.println("\n========== DENTAL RECORD INFORMATION ==========");

        System.out.print("Patient ID: ");
        record.setPatientId(readInt());

        System.out.print("Appointment ID: ");
        record.setAppointmentId(readInt());

        System.out.print("Tooth Number: ");
        record.setToothNumber(scanner.nextLine());

        System.out.print("Diagnosis: ");
        record.setDiagnosis(scanner.nextLine());

        System.out.print("Prescription: ");
        record.setPrescription(scanner.nextLine());

        System.out.print("Treatment Notes: ");
        record.setTreatmentNotes(scanner.nextLine());

        try {
            System.out.print("Record Date (YYYY-MM-DD): ");
            record.setRecordDate(LocalDate.parse(scanner.nextLine()));
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return null;
        }

        return record;
    }

    public int getRecordId() {
        System.out.print("Enter Record ID: ");
        return readInt();
    }

    public void displayDentalRecord(DentalRecord record) {
        if (record == null) {
            System.out.println("\nDental record not found.");
            return;
        }

        System.out.println("\n========== DENTAL RECORD DETAILS ==========");
        System.out.println("Record ID: " + record.getRecordId());
        System.out.println("Patient ID: " + record.getPatientId());
        System.out.println("Dentist ID: " + record.getDentistId());
        System.out.println("Appointment ID: " + record.getAppointmentId());
        System.out.println("Tooth Number: " + record.getToothNumber());
        System.out.println("Diagnosis: " + record.getDiagnosis());
        System.out.println("Prescription: " + record.getPrescription());
        System.out.println("Treatment Notes: " + record.getTreatmentNotes());
        System.out.println("Record Date: " + record.getRecordDate());
        System.out.println("===========================================");
    }

    public void displayAllDentalRecords(List<DentalRecord> records) {
        if (records == null || records.isEmpty()) {
            System.out.println("\nNo dental records found.");
            return;
        }

        System.out.println("\n========== DENTAL RECORD LIST ==========");

        for (DentalRecord record : records) {
            displayDentalRecord(record);
        }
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
}
