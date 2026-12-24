package com.dentalclinic.view;

public class DashboardView {

    public void displayDashboardHeader(String fullName, String role) {
        System.out.println("\n==========================================");
        System.out.println("       DENTAL CLINIC MANAGEMENT SYSTEM");
        System.out.println("==========================================");
        System.out.println("Welcome, " + fullName + "!");
        System.out.println("Role: " + role);
        System.out.println("------------------------------------------");
    }

    public void displayAdminMenu() {
        System.out.println("\n========== ADMIN DASHBOARD ==========");
        System.out.println("1. Manage User Accounts");
        System.out.println("2. Manage Dentists");
        System.out.println("3. Manage Dental Services");
        System.out.println("4. View Reports");
        System.out.println("5. Manage Patients");
        System.out.println("6. Manage Appointments");
        System.out.println("0. Logout");
        System.out.println("=====================================");
    }

    public void displayDentistMenu() {
        System.out.println("\n========== DENTIST DASHBOARD ==========");
        System.out.println("1. View Appointment Schedule");
        System.out.println("2. View Patient Information");
        System.out.println("3. Manage Dental Records");
        System.out.println("4. Update Appointment Status");
        System.out.println("0. Logout");
        System.out.println("=======================================");
    }

    public void displayReceptionistMenu() {
        System.out.println("\n======== RECEPTIONIST DASHBOARD ========");
        System.out.println("1. Manage Patients");
        System.out.println("2. Manage Appointments");
        System.out.println("3. Manage Billing");
        System.out.println("4. View Patient Records");
        System.out.println("0. Logout");
        System.out.println("========================================");
    }

    public void displayInvalidRole() {
        System.out.println("\nUnable to display dashboard.");
        System.out.println("Invalid or unrecognized user role.");
    }

    public void displayLogoutMessage() {
        System.out.println("\nLogging out...");
    }
}
