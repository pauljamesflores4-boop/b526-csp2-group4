package com.dentalclinic.view;

import com.dentalclinic.model.Dentist;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DentistView {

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

    public DentistView(Scanner scanner) {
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

    public void displayDentistMenu() {

        printSectionHeader("DENTIST MANAGEMENT");

        printMenuOption(1, "Add Dentist");
        printMenuOption(2, "View All Dentists");
        printMenuOption(3, "Search Dentist by ID");
        printMenuOption(4, "Update Dentist Information");
        printMenuOption(5, "Delete Dentist");
        printMenuOption(0, "Back to Dashboard");

        printBorder();

        printWhitePrompt("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public Dentist getDentistDetails() {

        Dentist dentist = new Dentist();

        printSectionHeader("DENTIST INFORMATION");

        printWhitePrompt("User ID: ");
        dentist.setUserId(readInt());

        printWhitePrompt("Specialization: ");
        dentist.setSpecialization(scanner.nextLine());

        printWhitePrompt("License Number: ");
        dentist.setLicenseNumber(scanner.nextLine());

        printWhitePrompt("Availability: ");
        dentist.setAvailability(scanner.nextLine());

        return dentist;
    }

    public int getDentistId() {
        printWhitePrompt("Enter Dentist ID: ");
        return readInt();
    }

    public void displayDentist(Dentist dentist) {

        if (dentist == null) {
            System.out.println(
                    ConsoleColors.WHITE
                            + "\nDentist not found."
                            + ConsoleColors.RESET
            );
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
        System.out.println(
                ConsoleColors.WHITE
                        + "\n" + message
                        + ConsoleColors.RESET
        );
    }

    public void displayErrorMessage(String message) {
        System.out.println(
                ConsoleColors.WHITE
                        + "\nError: " + message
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