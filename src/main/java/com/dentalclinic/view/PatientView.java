package com.dentalclinic.view;

import com.dentalclinic.model.Patient;
import java.util.List;
import java.util.Scanner;

public class PatientView {

    private final Scanner scanner;
    public PatientView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayPatientMenu() {
        System.out.println("\n========== PATIENT MANAGEMENT ==========");
        System.out.println("1. Register New Patient");
        System.out.println("2. View All Patients");
        System.out.println("3. Search Patient by ID");
        System.out.println("4. Update Patient Information");
        System.out.println("5. Delete Patient");
        System.out.println("0. Back to Dashboard");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public Patient getPatientDetails() {
        Patient patient = new Patient();

        System.out.println("\n========== PATIENT INFORMATION ==========");

        System.out.print("First Name: ");
        patient.setFirstName(scanner.nextLine());

        System.out.print("Last Name: ");
        patient.setLastName(scanner.nextLine());

        System.out.print("Birth Date (YYYY-MM-DD): ");
        try {
            patient.setBirthDate(
                    java.time.LocalDate.parse(scanner.nextLine())
            );
        } catch (java.time.format.DateTimeParseException e) {
            System.out.println("Invalid date format.");
            return null;
        }

        System.out.print("Gender (Male/Female/Other): ");
        patient.setGender(scanner.nextLine());

        System.out.print("Contact Number: ");
        patient.setContactNumber(scanner.nextLine());

        System.out.print("Address: ");
        patient.setAddress(scanner.nextLine());

        System.out.print("Email (optional): ");
        patient.setEmail(scanner.nextLine());

        return patient;
    }

    public int getPatientId() {
        System.out.print("Enter Patient ID: ");
        return readInt();
    }

    public void displayPatient(Patient patient) {
        if (patient == null) {
            System.out.println("\nPatient not found.");
            return;
        }

        System.out.println("\n========== PATIENT DETAILS ==========");
        System.out.println("Patient ID: " + patient.getPatientId());
        System.out.println("Full Name: " + patient.getFullName());
        System.out.println("Birth Date: " + patient.getBirthDate());
        System.out.println("Gender: " + patient.getGender());
        System.out.println("Contact Number: " + patient.getContactNumber());
        System.out.println("Address: " + patient.getAddress());
        System.out.println("Email: " + patient.getEmail());
        System.out.println("=====================================");
    }

    public void displayAllPatients(List<Patient> patients) {
        if (patients == null || patients.isEmpty()) {
            System.out.println("\nNo patient records found.");
            return;
        }

        System.out.println("\n========== PATIENT LIST ==========");

        for (Patient patient : patients) {
            displayPatient(patient);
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
            int choice = Integer.parseInt(scanner.nextLine());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
