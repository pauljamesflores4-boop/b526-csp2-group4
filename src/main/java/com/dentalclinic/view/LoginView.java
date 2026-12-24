package com.dentalclinic.view;

import com.dentalclinic.model.User;
import java.util.Scanner;

public class LoginView {
    private final Scanner scanner;
    public LoginView(Scanner scanner) {
        this.scanner = scanner;
    }


    public void displayLoginHeader() {
        System.out.println("\n==================================");
        System.out.println("       DENTAL CLINIC SYSTEM");
        System.out.println("              LOGIN");
        System.out.println("==================================");
    }

    public String promptUsername() {
        System.out.print("Username: ");
        return scanner.nextLine().trim();
    }

    public String promptPassword() {
        System.out.print("Password: ");
        return scanner.nextLine();
    }

    public void displayLoginSuccess(User user) {
        System.out.println("\nLogin successful!");
        System.out.println("Welcome, " + user.getFullName() + "!");
        System.out.println("Role: " + user.getRole());
    }

    public void displayLoginFailed() {
        System.out.println("\nLogin failed!");
        System.out.println("Invalid username or password, or account is inactive.");
    }

    public void displayLogoutMessage() {
        System.out.println("\nYou have successfully logged out.");
    }

    public void displayExitMessage() {
        System.out.println("\nThank you for using Dental Clinic Management System!");
    }
}
