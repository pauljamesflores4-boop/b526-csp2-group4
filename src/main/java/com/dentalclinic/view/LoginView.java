package com.dentalclinic.view;

import com.dentalclinic.model.User;
import java.util.Scanner;

import static java.awt.Color.green;

public class LoginView {
    private final Scanner scanner;
    public LoginView(Scanner scanner) {
        this.scanner = scanner;
    }


    public void displayLoginHeader() {
        String cyan = "\u001B[36m";
        String green = "\u001B[32m";
        String reset = "\u001B[0m";
        String yellow = "\u001B[33m";
        String blue = "\u001B[34m";
        String red = "\u001B[31m";
        String violet = "\u001B[35m";

        System.out.println(violet + "+-------------------------------------------------------+");
        System.out.println(violet + "|" + blue + "                 DENTAL CLINIC SYSTEM                  " + violet + "|");
        System.out.println(violet + "|" + blue + "                       LOGIN                           " + violet + "|");
        System.out.println(violet + "+-------------------------------------------------------+");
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
