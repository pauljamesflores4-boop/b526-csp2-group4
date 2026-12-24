
package com.dentalclinic.view;

import com.dentalclinic.model.Dentist;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DentistView {

    private final Scanner scanner;

    public DentistView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayDentistMenu() {
        System.out.println("\n========== DENTIST MANAGEMENT ==========");
        System.out.println("1. Add Dentist");
        System.out.println("2. View All Dentists");
        System.out.println("3. Search Dentist by ID");
        System.out.println("4. Update Dentist Information");
        System.out.println("5. Delete Dentist");
        System.out.println("0. Back to Dashboard");
        System.out.println("========================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public Dentist getDentistDetails() {
        Dentist dentist = new Dentist();

        System.out.println("\n========== DENTIST INFORMATION ==========");

        System.out.print("User ID: ");
        dentist.setUserId(readInt());

        System.out.print("Specialization: ");
        dentist.setSpecialization(scanner.nextLine());

        System.out.print("License Number: ");
        dentist.setLicenseNumber(scanner.nextLine());

        System.out.print("Availability: ");
        dentist.setAvailability(scanner.nextLine());

        return dentist;
    }

    public int getDentistId() {
        System.out.print("Enter Dentist ID: ");
        return readInt();
    }

    public void displayDentist(Dentist dentist) {
        if (dentist == null) {
            System.out.println("\nDentist not found.");
            return;
        }

        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                String.valueOf(dentist.getDentistId()),
                String.valueOf(dentist.getUserId()),
                dentist.getSpecialization(),
                dentist.getLicenseNumber(),
                dentist.getAvailability()
        });

        TableFormatter.printTable(
                "DENTIST DETAILS",
                new String[]{
                        "DENTIST ID",
                        "USER ID",
                        "SPECIALIZATION",
                        "LICENSE NUMBER",
                        "AVAILABILITY"
                },
                rows,
                new int[]{12, 10, 22, 20, 18}
        );
    }

    public void displayAllDentists(List<Dentist> dentists) {
        List<String[]> rows = new ArrayList<>();

        if (dentists != null) {
            for (Dentist dentist : dentists) {
                rows.add(new String[]{
                        String.valueOf(dentist.getDentistId()),
                        String.valueOf(dentist.getUserId()),
                        dentist.getSpecialization(),
                        dentist.getLicenseNumber(),
                        dentist.getAvailability()
                });
            }
        }

        TableFormatter.printTable(
                "DENTIST LIST",
                new String[]{
                        "DENTIST ID",
                        "USER ID",
                        "SPECIALIZATION",
                        "LICENSE NUMBER",
                        "AVAILABILITY"
                },
                rows,
                new int[]{12, 10, 22, 20, 18}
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
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
