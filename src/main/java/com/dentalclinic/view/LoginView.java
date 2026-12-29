package com.dentalclinic.view;

import com.dentalclinic.model.User;

import java.util.Scanner;

public class LoginView {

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

    public LoginView(Scanner scanner) {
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

    private void printWhitePrompt(String message) {
        System.out.print(
                ConsoleColors.WHITE + message + ConsoleColors.RESET
        );
    }

    public void displayLoginHeader() {

        System.out.println();

        printBorder();
        printCenteredLine("DENTAL CLINIC SYSTEM");
        printCenteredLine("LOGIN");
        printBorder();
    }

    public String promptUsername() {
        printWhitePrompt("Username: ");
        return scanner.nextLine().trim();
    }

    public String promptPassword() {
        printWhitePrompt("Password: ");
        return scanner.nextLine();
    }

    public void displayLoginSuccess(User user) {

        System.out.println(
                ConsoleColors.WHITE + "\nLogin successful!"
                        + ConsoleColors.RESET
        );

        System.out.println(
                ConsoleColors.WHITE
                        + "Welcome, " + user.getFullName() + "!"
                        + ConsoleColors.RESET
        );

        System.out.println(
                ConsoleColors.WHITE
                        + "Role: " + user.getRole()
                        + ConsoleColors.RESET
        );
    }

    public void displayLoginFailed() {

        System.out.println(
                ConsoleColors.WHITE + "\nLogin failed!"
                        + ConsoleColors.RESET
        );

        System.out.println(
                ConsoleColors.WHITE
                        + "Invalid username or password, or account is inactive."
                        + ConsoleColors.RESET
        );
    }

    public void displayLogoutMessage() {
        System.out.println(
                ConsoleColors.WHITE
                        + "\nYou have successfully logged out."
                        + ConsoleColors.RESET
        );
    }

    public void displayExitMessage() {
        System.out.println(
                ConsoleColors.WHITE
                        + "\nThank you for using Dental Clinic Management System!"
                        + ConsoleColors.RESET
        );
    }
}