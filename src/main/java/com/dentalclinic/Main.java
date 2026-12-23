
package com.dentalclinic;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.repository.*;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("       DENTAL CLINIC MANAGEMENT SYSTEM");
        System.out.println("==========================================");

        // 1. DATABASE CONNECTION
        System.out.println("\n===== DATABASE CONNECTION =====");

        try (Connection connection = DbConnection.connect()) {

            System.out.println("Database connected successfully!");
            System.out.println("Database: " + connection.getCatalog());

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();
            return;
        }

        // 2. INITIALIZE REPOSITORIES
        System.out.println("\n===== INITIALIZING REPOSITORIES =====");

        UserRepository userRepository =
                new UserRepositoryImpl();

        PatientRepository patientRepository =
                new PatientRepositoryImpl();

        DentistRepository dentistRepository =
                new DentistRepositoryImpl();

        AppointmentRepository appointmentRepository =
                new AppointmentRepositoryImpl();

        DentalRecordRepository dentalRecordRepository =
                new DentalRecordRepositoryImpl();

        DentalServiceRepository dentalServiceRepository =
                new DentalServiceRepositoryImpl();

        AppointmentServiceRepository appointmentServiceRepository =
                new AppointmentServiceRepositoryImpl();

        InvoiceRepository invoiceRepository =
                new InvoiceRepositoryImpl();

        PaymentRepository paymentRepository =
                new PaymentRepositoryImpl();

        System.out.println("UserRepository initialized.");
        System.out.println("PatientRepository initialized.");
        System.out.println("DentistRepository initialized.");
        System.out.println("AppointmentRepository initialized.");
        System.out.println("DentalRecordRepository initialized.");
        System.out.println("DentalServiceRepository initialized.");
        System.out.println("AppointmentServiceRepository initialized.");
        System.out.println("InvoiceRepository initialized.");
        System.out.println("PaymentRepository initialized.");

        // 3. APPLICATION STATUS
        System.out.println("\n===== APPLICATION STATUS =====");

        System.out.println("Database: Connected");
        System.out.println("Model Layer: Prepared");
        System.out.println("Repository Layer: Initialized");
        System.out.println("Service Layer: Pending");
        System.out.println("Controller Layer: Pending");
        System.out.println("View Layer: Pending");

        System.out.println("\n==========================================");
        System.out.println("       APPLICATION INITIALIZATION DONE");
        System.out.println("==========================================");
    }
}
