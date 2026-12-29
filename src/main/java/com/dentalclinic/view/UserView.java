
package com.dentalclinic.view;

import com.dentalclinic.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserView {

    public class ConsoleColors {

        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";

        private ConsoleColors() {
        }
    }

    private static final int BOX_WIDTH = 60;
    private static final int INNER_WIDTH = 58;

    private final Scanner scanner;

    public UserView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayUserMenu() {
        printBorder();
        printCenteredLine("USER ACCOUNT MANAGEMENT");
        printBorder();

        printMenuOption(1, "Register New User");
        printMenuOption(2, "View All Users");
        printMenuOption(3, "Search User by ID");
        printMenuOption(4, "Update User Information");
        printMenuOption(5, "Delete User");
        printMenuOption(0, "Back to Dashboard");

        printBorder();
        printWhitePrompt("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public User getUserDetails() {
        User user = new User();

        printBorder();
        printCenteredLine("USER INFORMATION");
        printBorder();

        printWhitePrompt("Full Name: ");
        user.setFullName(scanner.nextLine());

        printWhitePrompt("Username: ");
        user.setUsername(scanner.nextLine());

        printWhitePrompt("Password: ");
        user.setPassword(scanner.nextLine());

        printWhitePrompt("Role (Admin/Dentist/Receptionist): ");
        user.setRole(scanner.nextLine());

        printWhitePrompt("Email: ");
        user.setEmail(scanner.nextLine());

        printWhitePrompt("Status (Active/Inactive): ");
        user.setStatus(scanner.nextLine());

        return user;
    }

    public int getUserId() {
        printWhitePrompt("Enter User ID: ");
        return readInt();
    }

    public void displayUser(User user) {
        if (user == null) {
            printWhiteLine("\nUser not found.");
            return;
        }

        List<String[]> rows = new ArrayList<>();

        rows.add(new String[]{
                String.valueOf(user.getUserId()),
                user.getFullName(),
                user.getUsername(),
                user.getRole(),
                user.getEmail(),
                user.getStatus()
        });

        TableFormatter.printTable(
                "USER DETAILS",
                new String[]{
                        "ID",
                        "FULL NAME",
                        "USERNAME",
                        "ROLE",
                        "EMAIL",
                        "STATUS"
                },
                rows,
                new int[]{5, 30, 15, 14, 32, 12}
        );
    }

    public void displayAllUsers(List<User> users) {
        if (users == null || users.isEmpty()) {
            printWhiteLine("\nNo user accounts found.");
            return;
        }

        List<String[]> rows = new ArrayList<>();

        for (User user : users) {
            rows.add(new String[]{
                    String.valueOf(user.getUserId()),
                    user.getFullName(),
                    user.getUsername(),
                    user.getRole(),
                    user.getEmail(),
                    user.getStatus()
            });
        }

        TableFormatter.printTable(
                "USER ACCOUNT LIST",
                new String[]{
                        "ID",
                        "FULL NAME",
                        "USERNAME",
                        "ROLE",
                        "EMAIL",
                        "STATUS"
                },
                rows,
                new int[]{5, 30, 15, 14, 32, 12}
        );
    }

    public void displaySuccessMessage(String message) {
        printWhiteLine("\n" + message);
    }

    public void displayErrorMessage(String message) {
        printWhiteLine("\nError: " + message);
    }

    private void printBorder() {
        System.out.println(
                ConsoleColors.BLUE
                        + "=".repeat(BOX_WIDTH)
                        + ConsoleColors.RESET
        );
    }

    private void printCenteredLine(String text) {
        int leftPadding = (INNER_WIDTH - text.length()) / 2;

        System.out.println(
                ConsoleColors.BLUE
                        + "|"
                        + " ".repeat(Math.max(0, leftPadding))
                        + text
                        + " ".repeat(Math.max(0, INNER_WIDTH - leftPadding - text.length()))
                        + "|"
                        + ConsoleColors.RESET
        );
    }

    private void printMenuOption(int number, String description) {
        System.out.println(
                ConsoleColors.WHITE
                        + String.format("| [%-1d] %-51s |", number, description)
                        + ConsoleColors.RESET
        );
    }

    private void printWhitePrompt(String message) {
        System.out.print(ConsoleColors.WHITE + message + ConsoleColors.RESET);
    }

    private void printWhiteLine(String message) {
        System.out.println(ConsoleColors.WHITE + message + ConsoleColors.RESET);
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
