package com.dentalclinic;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.controller.*;
import com.dentalclinic.repository.*;
import com.dentalclinic.service.*;
import com.dentalclinic.view.*;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        String cyan = "\u001B[36m";
        String green = "\u001B[32m";
        String reset = "\u001B[0m";
        String yellow = "\u001B[33m";
        String blue = "\u001B[34m";
        String red = "\u001B[31m";
        String violet = "\u001B[35m";

        String line = "=".repeat(59);

        System.out.println();
        System.out.println(yellow + "                  W E L C O M E   T O . . ." + reset);
        System.out.println(blue + line + reset);

        System.out.println(yellow);
        System.out.println("   ______    _        ___     _     _    ___     ______   ");
        System.out.println("  / _____|  | |      |_ _|   | \\   | |  |_ _|   / _____|  ");
        System.out.println(" | |        | |       | |    |   \\ | |   | |   | |        ");
        System.out.println(" | |____    | |___    | |    |  | \\  |   | |   | |_____    ");
        System.out.println("  \\______|  |_____|  |___|   | _|  \\_|  |___|   \\______|  ");

        System.out.println(yellow);
        System.out.println(yellow + "              APPOINTMENT & PATIENT RECORD");
        System.out.println(yellow + "                  MANAGEMENT SYSTEM");

        System.out.println(reset);
        System.out.println(blue + line + reset);

        Scanner scanner = new Scanner(System.in);

        UserRepository userRepository = new UserRepositoryImpl();
        PatientRepository patientRepository = new PatientRepositoryImpl();
        DentistRepository dentistRepository = new DentistRepositoryImpl();
        AppointmentRepository appointmentRepository = new AppointmentRepositoryImpl();
        DentalRecordRepository dentalRecordRepository = new DentalRecordRepositoryImpl();
        DentalServiceRepository dentalServiceRepository = new DentalServiceRepositoryImpl();
        AppointmentServiceRepository appointmentServiceRepository =
                new AppointmentServiceRepositoryImpl();
        InvoiceRepository invoiceRepository = new InvoiceRepositoryImpl();
        PaymentRepository paymentRepository = new PaymentRepositoryImpl();

        UserService userService = new UserServiceImpl(userRepository);

        PatientService patientService =
                new PatientServiceImpl(patientRepository);

        DentistService dentistService =
                new DentistServiceImpl(dentistRepository);

        AppointmentService appointmentService =
                new AppointmentServiceImpl(
                        appointmentRepository,
                        patientRepository,
                        dentistRepository
                );

        DentalRecordService dentalRecordService =
                new DentalRecordServiceImpl(
                        dentalRecordRepository,
                        patientRepository,
                        dentistRepository,
                        appointmentRepository
                );

        DentalServiceStruct dentalServiceService =
                new DentalServiceImpl(dentalServiceRepository);

        ServiceAssignmentService serviceAssignmentService =
                new ServiceAssignmentServiceImpl(
                        appointmentRepository,
                        appointmentServiceRepository,
                        dentalServiceRepository
                );

        InvoiceService invoiceService =
                new InvoiceServiceImpl(
                        invoiceRepository,
                        appointmentRepository,
                        appointmentServiceRepository
                );

        PaymentService paymentService =
                new PaymentServiceImpl(
                        paymentRepository,
                        invoiceRepository
                );

        ReportService reportService =
                new ReportService(
                        appointmentRepository,
                        patientRepository,
                        invoiceRepository,
                        paymentRepository,
                        appointmentServiceRepository,
                        dentalServiceRepository
                );

        LoginView loginView = new LoginView(scanner);
        DashboardView dashboardView = new DashboardView();

        UserView userView = new UserView(scanner);
        PatientView patientView = new PatientView(scanner);
        DentistView dentistView = new DentistView(scanner);
        AppointmentView appointmentView = new AppointmentView(scanner);
        DentalRecordView dentalRecordView = new DentalRecordView(scanner);
        DentalServiceView dentalServiceView = new DentalServiceView(scanner);
        BillingView billingView = new BillingView(scanner);
        ReportView reportView = new ReportView(scanner);

        LoginController loginController =
                new LoginController(userService, loginView);

        UserController userController =
                new UserController(userService, userView);

        PatientController patientController =
                new PatientController(patientService, patientView);

        DentistController dentistController =
                new DentistController(dentistService, dentistView);

        AppointmentController appointmentController =
                new AppointmentController(
                        appointmentService,
                        appointmentView,
                        serviceAssignmentService
                );

        DentalRecordController dentalRecordController =
                new DentalRecordController(
                        dentalRecordService,
                        dentalRecordView
                );

        DentalServiceController dentalServiceController =
                new DentalServiceController(
                        dentalServiceService,
                        dentalServiceView
                );

        BillingController billingController =
                new BillingController(
                        invoiceService,
                        paymentService,
                        billingView
                );

        ReportController reportController =
                new ReportController(
                        reportService,
                        reportView
                );

        boolean running = true;

        while (running) {

            var authenticatedUser = loginController.login();

            if (authenticatedUser.isPresent()) {

                var user = authenticatedUser.get();

                runDashboard(
                        user,
                        dashboardView,
                        userController,
                        patientController,
                        dentistController,
                        dentistService,
                        appointmentController,
                        dentalRecordController,
                        dentalServiceController,
                        billingController,
                        reportController,
                        scanner
                );

                loginController.logout();

            } else {
                System.out.print("\nTry logging in again? (Y/N): ");
                String answer = scanner.nextLine().trim();

                if (!answer.equalsIgnoreCase("Y")) {
                    running = false;
                }
            }
        }

        loginController.exitApplication();
        scanner.close();
    }

    private static void runDashboard(
            com.dentalclinic.model.User user,
            DashboardView dashboardView,
            UserController userController,
            PatientController patientController,
            DentistController dentistController,
            DentistService dentistService, // ADD THIS
            AppointmentController appointmentController,
            DentalRecordController dentalRecordController,
            DentalServiceController dentalServiceController,
            BillingController billingController,
            ReportController reportController,
            Scanner scanner) {

        boolean loggedIn = true;

        while (loggedIn) {

            dashboardView.displayDashboardHeader(
                    user.getFullName(),
                    user.getRole()
            );

            String role = user.getRole();

            if ("Admin".equals(role)) {

                dashboardView.displayAdminMenu();

                int choice = readChoice(scanner);

                switch (choice) {
                    case 1:
                        userController.manageUsers();
                        break;

                    case 2:
                        dentistController.manageDentists();
                        break;

                    case 3:
                        dentalServiceController.manageDentalServices();
                        break;

                    case 4:
                        reportController.manageReports();
                        break;

                    case 5:
                        patientController.managePatients();
                        break;

                    case 6:
                        appointmentController.manageAppointments();
                        break;

                    case 0:
                        loggedIn = false;
                        break;

                    default:
                        System.out.println("Invalid menu choice.");
                }


            } else if ("Dentist".equals(role)) {

                var dentistOptional =
                        dentistService.getDentistByUserId(user.getUserId());

                if (dentistOptional.isEmpty()) {
                    System.out.println(
                            "Error: No dentist profile found for this account."
                    );
                    loggedIn = false;
                    continue;
                }

                int dentistId = dentistOptional.get().getDentistId();

                dashboardView.displayDentistMenu();

                int choice = readChoice(scanner);

                switch (choice) {
                    case 1:
                        appointmentController.viewDentistAppointments(dentistId);
                        break;

                    case 2:
                        patientController.viewDentistPatients(dentistId);
                        break;

                    case 3:
                        dentalRecordController.manageDentistDentalRecords(dentistId);
                        break;

                    case 4:
                        appointmentController.updateDentistAppointmentStatus(dentistId);
                        break;

                    case 0:
                        loggedIn = false;
                        break;

                    default:
                        System.out.println("Invalid menu choice.");
                }



            } else if ("Receptionist".equals(role)) {

                dashboardView.displayReceptionistMenu();

                int choice = readChoice(scanner);

                switch (choice) {
                    case 1:
                        patientController.managePatients();
                        break;

                    case 2:
                        appointmentController.manageAppointments();
                        break;

                    case 3:
                        billingController.manageBilling();
                        break;

                    case 4:
                        dentalRecordController.manageDentalRecords();
                        break;

                    case 0:
                        loggedIn = false;
                        break;

                    default:
                        System.out.println("Invalid menu choice.");
                }

            } else {
                dashboardView.displayInvalidRole();
                loggedIn = false;
            }
        }

        dashboardView.displayLogoutMessage();
    }

    private static int readChoice(Scanner scanner) {

        System.out.print("Enter your choice: ");

        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
