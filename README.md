# Dental Clinic Management System

A Java-based Dental Clinic Management System designed to help dental clinics manage users, patients, dentists, appointments, dental services, medical records, and billing operations.

## Project Overview

The Dental Clinic Management System is a console-based application developed using Java and MySQL. It aims to organize clinic operations, simplify patient information management, and provide structured access to clinic records based on user roles.

The system follows a **Three-Tier Architecture** to separate the presentation, business logic, and data access layers.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Main programming language |
| MySQL | Relational database |
| Maven | Dependency management and build automation |
| JDBC | Database connectivity |
| jBCrypt | Password hashing |
| IntelliJ IDEA | Development environment |
| Git / GitHub | Version control |

## System Architecture

The application follows a Three-Tier Architecture:

### 1. Presentation Layer
Handles user interaction, menus, and console output.

Package:
`com.dentalclinic.view`

### 2. Business Logic Layer
Processes application operations and applies business rules.

Package:
`com.dentalclinic.service`

### 3. Data Access Layer
Handles database operations through repositories using JDBC.

Package:
`com.dentalclinic.repository`

### Supporting Packages

- `com.dentalclinic.model` – Contains the application's data models.
- `com.dentalclinic.controller` – Connects the presentation layer with the business logic.
- `com.dentalclinic.config` – Contains database connection configuration.
- `com.dentalclinic` – Contains the application's main entry point.

## System Modules

The system includes the following modules:

| Module | Description |
|---|---|
| User Management | Manage user accounts and access roles. |
| Patient Management | Register, view, search, update, and delete patient information. |
| Dentist Management | Manage dentist information. |
| Appointment Management | Handle patient appointments and appointment status. |
| Dental Services | Manage available dental services. |
| Medical Records | Manage patient dental and medical records. |
| Billing Management | Handle invoices and payment records. |
| Reports | Provide access to clinic reports. |

*Module availability and permissions depend on the implemented controllers and user roles.*

## User Roles

The system supports three main user roles:

- **Admin** – Manages user accounts, dentists, dental services, reports, and patient information.
- **Dentist** – Accesses appointment schedules, patient information, and dental records.
- **Receptionist** – Handles patient management, appointments, billing, and patient records.

## Database Design

Database name:

`dental_clinic_db`

The database follows the project's Entity Relationship Diagram (ERD), which contains seven main tables:

1. `USERS`
2. `PATIENTS`
3. `DOCTORS`
4. `APPOINTMENTS`
5. `MEDICAL_SERVICES`
6. `APPOINTMENT_SERVICES`
7. `MEDICAL_RECORDS`

The application also contains billing-related components for invoice and payment operations. Confirm their final database table definitions against the actual project schema.

## Installation and Setup

### Prerequisites

Before running the application, make sure you have:

- Java Development Kit (JDK) 17 or compatible version
- MySQL Server
- IntelliJ IDEA
- Maven

### 1. Clone the Repository

```bash
git clone <your-github-repository-url>
```

### 2. Open the Project

1. Open IntelliJ IDEA.
2. Select **Open**.
3. Locate the cloned project folder.
4. Allow Maven to load and download the dependencies.

### 3. Configure the Database

1. Start your MySQL Server.
2. Create the database:

```sql
CREATE DATABASE dental_clinic_db;
```

3. Import or execute your project's database schema.
4. Configure your database connection in `DbConnection.java`.

Update the connection settings according to your local MySQL configuration.

**Important:** Do not upload actual database passwords or other sensitive credentials to a public repository.

### 4. Build the Project

Open the IntelliJ terminal and execute:

```bash
mvn clean install
```

### 5. Run the Application

Locate and run:

`Main.java`

The application will initialize the database connection and display the login interface.

## Testing

The system can be tested through its console menus.

Current verified test operations:

- User registration and account management
- User search and update
- Patient registration
- Viewing all patient records
- Patient information displayed in formatted console tables

Additional CRUD operations should be tested as their respective modules are completed.

## Project Structure

```text
ClinicManagement/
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
├── pom.xml
└── README.md
```

## Project Objectives

- Digitize essential dental clinic operations.
- Organize patient and dentist information.
- Simplify appointment and dental service management.
- Maintain organized medical and billing records.
- Apply object-oriented programming and software architecture principles.
- Practice Java database connectivity and relational database management.

## Development Status

The system is under development. Features are being implemented and tested incrementally.

## License

This project is developed for educational and academic purposes.