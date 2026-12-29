package com.dentalclinic.view;

import com.dentalclinic.model.DentalService;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DentalServiceView {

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

    public DentalServiceView(Scanner scanner) {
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

    private void printWhiteLine(String text) {
        System.out.println(
                ConsoleColors.BLUE + "|" + ConsoleColors.RESET
                        + ConsoleColors.WHITE
                        + String.format("%-" + INNER_WIDTH + "s", text)
                        + ConsoleColors.RESET
                        + ConsoleColors.BLUE + "|" + ConsoleColors.RESET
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

    private void printWhitePrompt(String message) {
        System.out.print(ConsoleColors.WHITE + message + ConsoleColors.RESET);
    }

    private void printSectionHeader(String title) {
        System.out.println();

        printBorder();
        printCenteredLine(title);
        printBorder();
    }

    public void displayDentalServiceMenu() {

        printSectionHeader("DENTAL SERVICE MANAGEMENT");

        printMenuOption(1, "Add New Dental Service");
        printMenuOption(2, "View All Dental Services");
        printMenuOption(3, "Search Dental Service by ID");
        printMenuOption(4, "Update Dental Service");
        printMenuOption(5, "Delete Dental Service");
        printMenuOption(0, "Back to Dashboard");

        printBorder();

        printWhitePrompt("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public DentalService getDentalServiceDetails() {

        DentalService dentalService = new DentalService();

        printSectionHeader("DENTAL SERVICE INFORMATION");

        printWhitePrompt("Service Name: ");
        String serviceName = scanner.nextLine().trim();

        if (serviceName.isEmpty()) {
            System.out.println(
                    ConsoleColors.WHITE
                            + "Service name cannot be empty."
                            + ConsoleColors.RESET
            );
            return null;
        }

        dentalService.setServiceName(serviceName);

        printWhitePrompt("Description: ");
        String description = scanner.nextLine().trim();
        dentalService.setDescription(description);

        printWhitePrompt("Service Fee: ");

        try {
            BigDecimal serviceFee =
                    new BigDecimal(scanner.nextLine().trim());

            if (serviceFee.signum() < 0) {
                System.out.println(
                        ConsoleColors.WHITE
                                + "Service fee cannot be negative."
                                + ConsoleColors.RESET
                );
                return null;
            }

            dentalService.setServiceFee(serviceFee);

        } catch (NumberFormatException e) {
            System.out.println(
                    ConsoleColors.WHITE
                            + "Invalid service fee. Please enter a valid amount."
                            + ConsoleColors.RESET
            );
            return null;
        }

        printWhitePrompt("Status (Available/Unavailable): ");
        String status = scanner.nextLine().trim();

        if (status.equalsIgnoreCase("Available")) {
            dentalService.setStatus("Available");

        } else if (status.equalsIgnoreCase("Unavailable")) {
            dentalService.setStatus("Unavailable");

        } else {
            System.out.println(
                    ConsoleColors.WHITE
                            + "Invalid status. Use Available or Unavailable."
                            + ConsoleColors.RESET
            );
            return null;
        }

        return dentalService;
    }

    public int getServiceId() {
        printWhitePrompt("Enter Dental Service ID: ");
        return readInt();
    }

    public void displayDentalService(DentalService dentalService) {

        if (dentalService == null) {
            System.out.println(
                    ConsoleColors.WHITE
                            + "\nDental service not found."
                            + ConsoleColors.RESET
            );
            return;
        }

        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                String.valueOf(dentalService.getServiceId()),
                dentalService.getServiceName(),
                dentalService.getDescription(),
                dentalService.getServiceFee() != null
                        ? dentalService.getServiceFee().toString()
                        : "",
                dentalService.getStatus()
        });

        TableFormatter.printTable(
                "DENTAL SERVICE DETAILS",
                new String[]{
                        "SERVICE ID",
                        "SERVICE NAME",
                        "DESCRIPTION",
                        "SERVICE FEE",
                        "STATUS"
                },
                rows,
                new int[]{12, 22, 30, 14, 15}
        );
    }

    public void displayAllDentalServices(List<DentalService> services) {

        List<String[]> rows = new ArrayList<>();

        if (services != null) {
            for (DentalService service : services) {

                rows.add(new String[]{
                        String.valueOf(service.getServiceId()),
                        service.getServiceName(),
                        service.getDescription(),
                        service.getServiceFee() != null
                                ? service.getServiceFee().toString()
                                : "",
                        service.getStatus()
                });
            }
        }

        TableFormatter.printTable(
                "DENTAL SERVICE LIST",
                new String[]{
                        "SERVICE ID",
                        "SERVICE NAME",
                        "DESCRIPTION",
                        "SERVICE FEE",
                        "STATUS"
                },
                rows,
                new int[]{15, 30, 70, 15, 15}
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
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println(
                    ConsoleColors.WHITE
                            + "Invalid input. Please enter a valid number."
                            + ConsoleColors.RESET
            );
            return -1;
        }
    }
}