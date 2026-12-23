# Dental Clinic Management System

## 1. Project Overview

The Dental Clinic Management System is a Java-based application designed to help manage the daily operations of a dental clinic. It aims to organize patient information, dentist profiles, appointment scheduling, dental records, dental services, and billing transactions in a centralized system.

The system provides different functionalities depending on the user's role: Admin, Dentist, and Receptionist.

## 2. Objectives

- Manage patient information and records.
- Organize dentist profiles and availability.
- Schedule and manage dental appointments.
- Maintain dental treatment records and history.
- Manage available dental services and service fees.
- Generate invoices and record patient payments.
- Provide role-based access to system functionalities.

## 3. User Roles

| Role | Responsibilities |
|---|---|
| Admin | Manage user accounts, dentist profiles, dental services, and view reports. |
| Dentist | View appointment schedules, access patient information, update appointment status, and manage dental records. |
| Receptionist | Register patients, manage patient information, schedule appointments, and handle billing transactions. |

## 4. System Features

### Account Administration
- User Account Management
- Dentist Profile Management
- Dental Services Management
- Reports

### Patient and Appointment Management
- Patient Registration
- Patient Information Management
- Appointment Scheduling
- Appointment Management

### Dental Care
- View Appointment Schedule
- View Patient Information
- Update Appointment Status
- Create and Update Dental Records
- View Dental History

### Billing
- Generate Invoice
- Record Payment
- View Payment History

## 5. Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Main programming language |
| MySQL | Relational database |
| JDBC | Database connectivity |
| Maven | Dependency management and build automation |
| jBCrypt | Password hashing |
| IntelliJ IDEA | Development environment |
| Git and GitHub | Version control and collaboration |

## 6. Database Design

The system uses a MySQL database named `dental_clinic_db`.

### Database Tables

1. `users` – Stores user account information and roles.
2. `patients` – Stores patient personal information.
3. `dentists` – Stores dentist profiles and professional information.
4. `appointments` – Stores appointment schedules and statuses.
5. `dental_records` – Stores dental examination and treatment records.
6. `dental_services` – Stores available dental services and fees.
7. `appointment_services` – Stores the dental services associated with appointments.
8. `invoices` – Stores billing and invoice information.
9. `payments` – Stores payment transactions.

## 7. System Architecture

The application follows a Three-Tier Architecture:

### Presentation Tier
Responsible for the user interface and handling user interactions.

### Application Tier
Responsible for business logic, validation, authentication, and processing system operations.

### Data Tier
Responsible for database operations and managing information stored in MySQL.

## 8. Project Structure

The project follows a modular Java package structure:

```text
DentalClinicManagement/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── dentalclinic/
│                   ├── presentation/
│                   ├── business/
│                   └── data/
├── pom.xml
├── .gitignore
└── README.md
```

*Note: Update this structure as the actual implementation develops.*

## 9. Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 17
- IntelliJ IDEA
- MySQL Server
- Maven

### Setup Instructions

1. Clone or download the project repository.
2. Open the project in IntelliJ IDEA.
3. Configure the MySQL database.
4. Create the `dental_clinic_db` database.
5. Execute the database SQL script.
6. Configure the database connection credentials.
7. Reload Maven dependencies.
8. Run the `src/main/java/com/dentalclinic/Main.java` file.

## 10. Project Status

**Development Status:** In Progress

Features, screenshots, and setup instructions will be updated as development progresses.

## 11. Developers

Add the names of all project members here.

## 12. License

This project is developed for academic purposes.