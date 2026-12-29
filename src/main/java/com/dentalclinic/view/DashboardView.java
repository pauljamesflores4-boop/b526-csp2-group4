
package com.dentalclinic.view;

public class DashboardView {

    public class ConsoleColors {

        public static final String BLUE = "\u001B[34m";
        public static final String WHITE = "\u001B[37m";
        public static final String RESET = "\u001B[0m";

        private ConsoleColors() {
        }
    }

    private static final int BOX_WIDTH = 60;
    private static final int INNER_WIDTH = BOX_WIDTH - 2;

    private void printBorder() {
        System.out.println(
                ConsoleColors.BLUE
                        + "+" + "-".repeat(INNER_WIDTH) + "+"
                        + ConsoleColors.RESET
        );
    }

    private void printCenteredLine(String text) {
        int padding = INNER_WIDTH - text.length();
        int leftPadding = padding / 2;
        int rightPadding = padding - leftPadding;

        System.out.println(
                ConsoleColors.BLUE
                        + "|" + " ".repeat(Math.max(0, leftPadding))
                        + text
                        + " ".repeat(Math.max(0, rightPadding)) + "|"
                        + ConsoleColors.RESET
        );
    }

    private void printWhiteLine(String text) {
        int padding = INNER_WIDTH - text.length();

        System.out.println(
                ConsoleColors.WHITE
                        + "|" + text
                        + " ".repeat(Math.max(0, padding)) + "|"
                        + ConsoleColors.RESET
        );
    }

    private void printMenuOption(int number, String description) {
        String text = String.format("[%d] %s", number, description);
        int padding = INNER_WIDTH - text.length();

        System.out.println(
                ConsoleColors.BLUE + "|" + String.format("[%d]", number)
                        + ConsoleColors.RESET
                        + ConsoleColors.WHITE + " " + description
                        + " ".repeat(Math.max(0, padding)) + "|"
                        + ConsoleColors.RESET
        );
    }

    public void displayDashboardHeader(String fullName, String role) {
        System.out.println();

        printBorder();
        printCenteredLine("DENTAL CLINIC MANAGEMENT SYSTEM");
        printBorder();

        printWhiteLine("Welcome, " + fullName + "!");
        printWhiteLine("Role: " + role);

        printBorder();
    }

    public void displayAdminMenu() {
        System.out.println();

        printBorder();
        printCenteredLine("ADMIN DASHBOARD");
        printBorder();

        printMenuOption(1, "Manage User Accounts");
        printMenuOption(2, "Manage Dentists");
        printMenuOption(3, "Manage Dental Services");
        printMenuOption(4, "View Reports");
        printMenuOption(5, "Manage Patients");
        printMenuOption(6, "Manage Appointments");
        printMenuOption(0, "Logout");

        printBorder();
    }

    public void displayDentistMenu() {
        System.out.println();

        printBorder();
        printCenteredLine("DENTIST DASHBOARD");
        printBorder();

        printMenuOption(1, "View Appointment Schedule");
        printMenuOption(2, "View Patient Information");
        printMenuOption(3, "Manage Dental Records");
        printMenuOption(4, "Update Appointment Status");
        printMenuOption(0, "Logout");

        printBorder();
    }

    public void displayReceptionistMenu() {
        System.out.println();

        printBorder();
        printCenteredLine("RECEPTIONIST DASHBOARD");
        printBorder();

        printMenuOption(1, "Manage Patients");
        printMenuOption(2, "Manage Appointments");
        printMenuOption(3, "Manage Billing");
        printMenuOption(4, "View Patient Records");
        printMenuOption(0, "Logout");

        printBorder();
    }

    public void displayInvalidRole() {
        System.out.println();

        printBorder();
        printCenteredLine("UNABLE TO DISPLAY DASHBOARD");
        printBorder();

        printWhiteLine("Invalid or unrecognized user role.");

        printBorder();
    }

    public void displayLogoutMessage() {
        System.out.println();

        printBorder();
        printCenteredLine("LOGGING OUT...");
        printBorder();
    }
}
