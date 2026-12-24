
package com.dentalclinic.view;

import com.dentalclinic.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserView {

    private final Scanner scanner;

    public UserView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayUserMenu() {
        System.out.println("\n========== USER ACCOUNT MANAGEMENT ==========");
        System.out.println("1. Register New User");
        System.out.println("2. View All Users");
        System.out.println("3. Search User by ID");
        System.out.println("4. Update User Information");
        System.out.println("5. Delete User");
        System.out.println("0. Back to Dashboard");
        System.out.println("=============================================");
        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public User getUserDetails() {
        User user = new User();

        System.out.println("\n========== USER INFORMATION ==========");

        System.out.print("Full Name: ");
        user.setFullName(scanner.nextLine());

        System.out.print("Username: ");
        user.setUsername(scanner.nextLine());

        System.out.print("Password: ");
        user.setPassword(scanner.nextLine());

        System.out.print("Role (Admin/Dentist/Receptionist): ");
        user.setRole(scanner.nextLine());

        System.out.print("Email: ");
        user.setEmail(scanner.nextLine());

        System.out.print("Status (Active/Inactive): ");
        user.setStatus(scanner.nextLine());

        return user;
    }

    public int getUserId() {
        System.out.print("Enter User ID: ");
        return readInt();
    }

    // Display one user in table format
    public void displayUser(User user) {
        if (user == null) {
            System.out.println("\nUser not found.");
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
            System.out.println("\nNo user accounts found.");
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
