# Dental Clinic Appointment & Patient Record Management System

A Java-based console application designed to help dental clinics organize and manage their daily operations, including patient information, dentist records, appointments, dental services, medical records, invoices, and payments.

Developed as an academic project using Java, MySQL, JDBC, and Maven.

---

## Project Overview

The **Dental Clinic Appointment & Patient Record Management System** is a database-driven application that provides a centralized way to manage essential dental clinic information.

The system is designed to organize clinic records, simplify administrative tasks, and provide role-based access to different system functions.

It follows a **Three-Tier Architecture**, separating the presentation, business logic, and data access layers to improve code organization, maintainability, and scalability.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Main programming language |
| MySQL / MariaDB | Relational database management |
| JDBC | Database connectivity |
| Maven | Dependency management and build automation |
| MySQL Connector/J | Java-to-MySQL connectivity |
| jBCrypt | Password hashing |
| IntelliJ IDEA | Development environment |
| Git and GitHub | Version control and collaboration |

## System Architecture

The application follows a Three-Tier Architecture.

### 1. Presentation Layer
Responsible for displaying console interfaces, collecting user input, and presenting system information.

Package: `com.dentalclinic.view`

### 2. Business Logic Layer
Handles application rules, validation, and processing of system operations.

Package: `com.dentalclinic.service`

### 3. Data Access Layer
Responsible for communicating with the database through JDBC and repository implementations.

Package: `com.dentalclinic.repository`

### Supporting Packages

| Package | Responsibility |
|---|---|
| `com.dentalclinic.model` | Contains system data models |
| `com.dentalclinic.controller` | Coordinates views and services |
| `com.dentalclinic.config` | Contains database connection configuration |
| `com.dentalclinic` | Contains the main application entry point |

## System Modules

The system is organized into the following modules:

| Module | Description |
|---|---|
| User Management | Manages user accounts, credentials, and access roles. |
| Patient Management | Handles patient registration and patient information. |
| Dentist Management | Manages dentist information and professional details. |
| Appointment Management | Handles appointment scheduling and appointment status. |
| Dental Services Management | Manages available dental services and service fees. |
| Service Assignment | Associates dental services with patient appointments. |
| Medical Records Management | Maintains patient dental records, diagnoses, prescriptions, and treatment notes. |
| Billing Management | Handles invoice generation and invoice records. |
| Payment Management | Records and manages patient payments and payment information. |
| Reports | Provides access to clinic-related reports. |

*The availability of individual operations depends on the implemented system functionality and user permissions.*

## User Roles

The system defines three user roles:

### Administrator
Responsible for administrative operations, including user account management and access to authorized clinic management functions.

### Dentist
Has access to authorized dentist-related functions, appointment information, patient information, and dental records.

### Receptionist
Handles authorized front-desk operations, including patient registration, appointment management, and billing-related tasks.

Access to system functions is controlled according to the assigned user role.

## Database Design

**Database Name:** `dental_clinic_db`

The database consists of nine tables:

| No. | Table Name | Description |
|---:|---|---|
| 1 | `users` | Stores user accounts, credentials, roles, and account status. |
| 2 | `patients` | Stores patient personal and contact information. |
| 3 | `dentists` | Stores dentist information and professional details. |
| 4 | `appointments` | Stores patient appointments, assigned dentists, schedules, and appointment status. |
| 5 | `dental_services` | Stores available dental services, descriptions, and service fees. |
| 6 | `appointment_services` | Connects dental services to appointments and stores quantities and service prices. |
| 7 | `dental_records` | Stores diagnoses, prescriptions, tooth information, and treatment notes. |
| 8 | `invoices` | Stores invoice information and payment status. |
| 9 | `payments` | Stores payment dates, amounts, methods, and reference numbers. |

The database schema is provided in:

`dental_clinic_db.sql`

The database uses primary keys, foreign keys, and relational constraints to maintain relationships between clinic records.

## Project Structure

```text
ClinicManagement/
│
├── docs/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── dentalclinic/
│       │           ├── config/
│       │           ├── model/
│       │           ├── repository/
│       │           ├── service/
│       │           ├── controller/
│       │           ├── view/
│       │           └── Main.java
│       │
│       └── resources/
│
├── dental_clinic_db.sql
├── pom.xml
├── README.md
└── .gitignore
```

## Installation and Setup

### Prerequisites

Make sure the following are installed:

- Java Development Kit (JDK) 17
- MySQL Server or compatible MariaDB server
- Apache Maven
- IntelliJ IDEA

### 1. Clone the Repository

Open a terminal and execute:

```bash
git clone https://github.com/pauljamesflores4-boop/b526-csp2-group4.git
```

Navigate to the project directory:

```bash
cd b526-csp2-group4
```

### 2. Open the Project

1. Open IntelliJ IDEA.
2. Select **Open**.
3. Choose the cloned project folder.
4. Allow IntelliJ IDEA to load the Maven project.
5. Wait for the required dependencies to finish downloading.

### 3. Configure the Database

1. Start your MySQL or MariaDB server.
2. Open phpMyAdmin or your preferred database management tool.
3. Import the `dental_clinic_db.sql` file.
4. Verify that the `dental_clinic_db` database has been created.
5. Open the database configuration file:

`src/main/java/com/dentalclinic/config/DbConnection.java`

6. Update the database URL, username, and password according to your local database configuration.

**Important:** Keep actual database credentials private. Do not commit personal passwords or production credentials to a public repository.

### 4. Build the Project

Open the IntelliJ IDEA terminal and execute:

```bash
mvn clean install
```

Wait for Maven to complete the build successfully.

### 5. Run the Application

Locate:

`src/main/java/com/dentalclinic/Main.java`

Run the `Main` class through IntelliJ IDEA.

The application should display its console interface and login screen.

## Testing

The application can be tested through its console-based interface.

Testing should cover the following areas:

- User authentication and account management
- Role-based access restrictions
- Patient registration and patient record management
- Dentist record management
- Appointment scheduling and management
- Dental service management
- Appointment service assignment
- Medical record management
- Invoice generation and management
- Payment recording and management
- Report generation
- Database validation and relationship integrity

CRUD operations should be checked individually, including Create, Read, Update, and Delete, where supported.

Input validation, invalid record IDs, duplicate entries, database connection failures, and related-record constraints should also be tested.

## Project Objectives

The project aims to:

1. Develop a centralized system for managing dental clinic operations.
2. Organize patient and dentist information.
3. Simplify appointment scheduling and management.
4. Maintain organized dental and medical records.
5. Manage invoices and patient payment information.
6. Apply Object-Oriented Programming principles.
7. Implement a structured Three-Tier Architecture.
8. Apply JDBC and relational database management concepts.
9. Improve data organization and accessibility within a dental clinic environment.

## Development Status

This project is an academic software development project. Its modules are developed and evaluated through implementation, database integration, and functional testing.

Further improvements and testing may be performed to strengthen system reliability, usability, and data integrity.

## Repository

GitHub: https://github.com/pauljamesflores4-boop/b526-csp2-group4

## License

This project was developed for educational and academic purposes.
