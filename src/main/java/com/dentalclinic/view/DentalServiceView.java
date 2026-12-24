
package com.dentalclinic.view;

import com.dentalclinic.model.DentalService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class DentalServiceView {

    private final Scanner scanner;

    public DentalServiceView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void displayDentalServiceMenu() {

        System.out.println("\n========== DENTAL SERVICE MANAGEMENT ==========");
        System.out.println("1. Add New Dental Service");
        System.out.println("2. View All Dental Services");
        System.out.println("3. Search Dental Service by ID");
        System.out.println("4. Update Dental Service");
        System.out.println("5. Delete Dental Service");
        System.out.println("0. Back to Dashboard");
        System.out.println("===============================================");

        System.out.print("Enter your choice: ");
    }

    public int getMenuChoice() {
        return readInt();
    }

    public DentalService getDentalServiceDetails() {

        DentalService dentalService = new DentalService();
        System.out.println("\n========== DENTAL SERVICE INFORMATION ==========");
        System.out.print("Service Name: ");
        String serviceName = scanner.nextLine().trim();
        if (serviceName.isEmpty()) {
            System.out.println("Service name cannot be empty.");
            return null;
        }
        dentalService.setServiceName(serviceName);
        System.out.print("Description: ");
        String description = scanner.nextLine().trim();
        dentalService.setDescription(description);
        System.out.print("Service Fee: ");

        try {
            BigDecimal serviceFee =
                    new BigDecimal(scanner.nextLine().trim());
            if (serviceFee.signum() < 0) {
                System.out.println("Service fee cannot be negative.");
                return null;
            }
            dentalService.setServiceFee(serviceFee);
        } catch (NumberFormatException e) {
            System.out.println("Invalid service fee. Please enter a valid amount.");
            return null;
        }
        System.out.print("Status (Available/Unavailable): ");
        String status = scanner.nextLine().trim();
        if (status.equalsIgnoreCase("Available")) {
            dentalService.setStatus("Available");
        } else if (status.equalsIgnoreCase("Unavailable")) {
            dentalService.setStatus("Unavailable");
        } else {
            System.out.println(
                    "Invalid status. Use Available or Unavailable."
            );
            return null;
        }
        return dentalService;
    }

    public int getServiceId() {
        System.out.print("Enter Dental Service ID: ");
        return readInt();
    }

    public void displayDentalService(DentalService dentalService) {
        if (dentalService == null) {
            System.out.println("\nDental service not found.");
            return;
        }
        System.out.println("\n========== DENTAL SERVICE DETAILS ==========");
        System.out.println("Service ID: " + dentalService.getServiceId());
        System.out.println("Service Name: " + dentalService.getServiceName());
        System.out.println("Description: " + dentalService.getDescription());
        System.out.println("Service Fee: " + dentalService.getServiceFee());
        System.out.println("Status: " + dentalService.getStatus());
        System.out.println("============================================");
    }

    public void displayAllDentalServices(List<DentalService> services) {
        if (services == null || services.isEmpty()) {
            System.out.println("\nNo dental services found.");
            return;
        }
        System.out.println("\n========== DENTAL SERVICE LIST ==========");
        for (DentalService service : services) {
            displayDentalService(service);
        }
    }

    public void displaySuccessMessage(String message) {
        System.out.println("\nSUCCESS: " + message);
    }

    public void displayErrorMessage(String message) {
        System.out.println("\nERROR: " + message);
    }

    private int readInt() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a valid number.");
            return -1;
        }
    }
}
