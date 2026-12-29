-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 29, 2026 at 04:51 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `dental_clinic_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `appointments`
--

CREATE TABLE `appointments` (
                                `appointment_id` int(11) NOT NULL,
                                `patient_id` int(11) NOT NULL,
                                `dentist_id` int(11) NOT NULL,
                                `appointment_date` date NOT NULL,
                                `appointment_time` time NOT NULL,
                                `appointment_status` enum('Pending','Confirmed','Checked-In','In Progress','Completed','Cancelled') DEFAULT 'Pending',
                                `notes` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `appointments`
--

INSERT INTO `appointments` (`appointment_id`, `patient_id`, `dentist_id`, `appointment_date`, `appointment_time`, `appointment_status`, `notes`) VALUES
                                                                                                                                                     (2, 1, 3, '2026-12-28', '09:00:00', 'Completed', ' Regular dental checkup '),
                                                                                                                                                     (4, 1, 3, '2026-12-28', '11:00:00', 'Completed', 'Partial payment test'),
                                                                                                                                                     (5, 1, 3, '2026-12-29', '12:00:00', 'Completed', 'Functional testing - invoice generation'),
                                                                                                                                                     (6, 1, 3, '2026-12-30', '01:00:00', 'Completed', 'Overpayment validation test'),
                                                                                                                                                     (7, 3, 3, '2027-01-04', '10:00:00', 'Checked-In', 'Regular dental checkup'),
                                                                                                                                                     (8, 4, 3, '2027-01-04', '12:00:00', 'Completed', 'Regular Dental Checkup'),
                                                                                                                                                     (9, 1, 3, '2026-12-28', '10:30:00', 'Cancelled', '========== APPOINTMENT INFORMATION ==========');

-- --------------------------------------------------------

--
-- Table structure for table `appointment_services`
--

CREATE TABLE `appointment_services` (
                                        `appointment_service_id` int(11) NOT NULL,
                                        `appointment_id` int(11) NOT NULL,
                                        `service_id` int(11) NOT NULL,
                                        `quantity` int(11) DEFAULT 1,
                                        `service_price` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `appointment_services`
--

INSERT INTO `appointment_services` (`appointment_service_id`, `appointment_id`, `service_id`, `quantity`, `service_price`) VALUES
                                                                                                                               (1, 2, 1, 1, 800.00),
                                                                                                                               (2, 4, 1, 1, 800.00),
                                                                                                                               (3, 5, 1, 1, 800.00),
                                                                                                                               (4, 6, 1, 1, 800.00),
                                                                                                                               (5, 7, 1, 1, 800.00),
                                                                                                                               (6, 8, 1, 2, 800.00),
                                                                                                                               (7, 9, 1, 1, 800.00),
                                                                                                                               (8, 8, 1, 3, 800.00);

-- --------------------------------------------------------

--
-- Table structure for table `dental_records`
--

CREATE TABLE `dental_records` (
                                  `record_id` int(11) NOT NULL,
                                  `patient_id` int(11) NOT NULL,
                                  `dentist_id` int(11) NOT NULL,
                                  `appointment_id` int(11) NOT NULL,
                                  `tooth_number` varchar(10) DEFAULT NULL,
                                  `diagnosis` text DEFAULT NULL,
                                  `prescription` text DEFAULT NULL,
                                  `treatment_notes` text DEFAULT NULL,
                                  `record_date` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `dental_records`
--

INSERT INTO `dental_records` (`record_id`, `patient_id`, `dentist_id`, `appointment_id`, `tooth_number`, `diagnosis`, `prescription`, `treatment_notes`, `record_date`) VALUES
                                                                                                                                                                            (2, 1, 3, 2, '16', 'Isolation Test', 'None', 'Test record for dentist access verification', '2026-12-27'),
                                                                                                                                                                            (3, 3, 3, 7, '12', 'Routine Dental Examination', 'None', 'Temporary test record', '2026-12-28'),
                                                                                                                                                                            (4, 4, 3, 8, '16', 'Routine Dental Examination', 'None', 'Temporary Test', '2026-12-27');

-- --------------------------------------------------------

--
-- Table structure for table `dental_services`
--

CREATE TABLE `dental_services` (
                                   `service_id` int(11) NOT NULL,
                                   `service_name` varchar(100) NOT NULL,
                                   `description` text DEFAULT NULL,
                                   `service_fee` decimal(10,2) NOT NULL,
                                   `status` enum('Available','Unavailable') DEFAULT 'Available'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `dental_services`
--

INSERT INTO `dental_services` (`service_id`, `service_name`, `description`, `service_fee`, `status`) VALUES
                                                                                                         (1, 'Dental Cleaning', 'Routing Cleaning to remove tartar', 800.00, 'Available'),
                                                                                                         (2, 'Oral Prophylaxis', 'Teeth Cleaning', 600.00, 'Available'),
                                                                                                         (3, 'Dental X-Ray', 'Dental radiographic examination', 650.00, 'Available'),
                                                                                                         (4, 'Root Canal Treatment', 'Treatment of infected tooth pulp', 6000.00, 'Available'),
                                                                                                         (5, 'Dental Braces Consultation', 'Orthodontic assessment', 500.00, 'Available'),
                                                                                                         (6, 'Wisdom Tooth Removal', 'Surgical removal of wisdom tooth', 5000.00, 'Available'),
                                                                                                         (7, 'Teeth Whitening', 'Cosmetic teeth whitening', 4000.00, 'Available'),
                                                                                                         (8, 'Dental Crown', 'Tooth restoration using a crown', 8000.00, 'Available'),
                                                                                                         (9, 'Fluoride Treatment', 'Fluoride application', 700.00, 'Available'),
                                                                                                         (10, 'Denture Installation', 'Replacement of missing teeth', 5000.00, 'Available'),
                                                                                                         (11, 'Deep Cleaning', 'Scaling and root planing', 3000.00, 'Available'),
                                                                                                         (12, 'Veneers', 'Cosmetic tooth covering', 8000.00, 'Available'),
                                                                                                         (13, 'Tooth Recontouring', 'Reshaping of tooth surfaces', 1500.00, 'Available'),
                                                                                                         (14, 'Braces Adjustment', 'Adjustment of orthodontic braces', 1000.00, 'Available'),
                                                                                                         (15, 'Orthodontic Treatment', 'Comprehensive braces treatment', 35000.00, 'Available'),
                                                                                                         (16, 'Pediatric Dental Cleaning', 'Cleaning for children', 600.00, 'Available'),
                                                                                                         (17, 'Space Maintainer', 'Appliance for maintaining tooth space', 3000.00, 'Available'),
                                                                                                         (18, 'Denture Repair', 'Repair of damaged dentures', 1500.00, 'Available'),
                                                                                                         (19, 'Denture Adjustment', 'Adjustment of existing dentures', 800.00, 'Available'),
                                                                                                         (20, 'Dental Bridge', 'Replacement of missing teeth', 12000.00, 'Available'),
                                                                                                         (21, 'Post and Core Restoration', 'Support for a heavily damaged tooth', 4000.00, 'Available'),
                                                                                                         (22, 'Dental Sealants', 'Protective coating for teeth', 800.00, 'Available'),
                                                                                                         (23, 'Gingivitis Treatment', 'Treatment for gum inflammation', 1500.00, 'Available');

-- --------------------------------------------------------

--
-- Table structure for table `dentists`
--

CREATE TABLE `dentists` (
                            `dentist_id` int(11) NOT NULL,
                            `user_id` int(11) NOT NULL,
                            `specialization` varchar(100) DEFAULT NULL,
                            `license_number` varchar(50) DEFAULT NULL,
                            `availability` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `dentists`
--

INSERT INTO `dentists` (`dentist_id`, `user_id`, `specialization`, `license_number`, `availability`) VALUES
                                                                                                         (3, 2, 'General Dentistry', 'PRC-123456', 'Monday-Friday, 9AM-5PM'),
                                                                                                         (11, 4, 'General Dentist', ' PRC-343434   ', 'Monday-Friday');

-- --------------------------------------------------------

--
-- Table structure for table `invoices`
--

CREATE TABLE `invoices` (
                            `invoice_id` int(11) NOT NULL,
                            `appointment_id` int(11) NOT NULL,
                            `patient_id` int(11) NOT NULL,
                            `invoice_date` date NOT NULL,
                            `total_amount` decimal(10,2) NOT NULL,
                            `invoice_status` enum('Unpaid','Partially Paid','Paid') DEFAULT 'Unpaid'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `invoices`
--

INSERT INTO `invoices` (`invoice_id`, `appointment_id`, `patient_id`, `invoice_date`, `total_amount`, `invoice_status`) VALUES
                                                                                                                            (1, 2, 1, '2026-12-27', 800.00, 'Paid'),
                                                                                                                            (2, 4, 1, '2026-12-27', 800.00, 'Paid'),
                                                                                                                            (3, 5, 1, '2026-12-28', 800.00, 'Paid'),
                                                                                                                            (4, 6, 1, '2026-12-28', 800.00, 'Paid'),
                                                                                                                            (5, 7, 3, '2026-12-28', 800.00, 'Paid'),
                                                                                                                            (6, 8, 4, '2026-12-28', 1600.00, 'Unpaid');

-- --------------------------------------------------------

--
-- Table structure for table `patients`
--

CREATE TABLE `patients` (
                            `patient_id` int(11) NOT NULL,
                            `first_name` varchar(50) NOT NULL,
                            `last_name` varchar(50) NOT NULL,
                            `birth_date` date DEFAULT NULL,
                            `gender` enum('Male','Female','Other') DEFAULT NULL,
                            `contact_number` varchar(20) DEFAULT NULL,
                            `address` varchar(255) DEFAULT NULL,
                            `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `patients`
--

INSERT INTO `patients` (`patient_id`, `first_name`, `last_name`, `birth_date`, `gender`, `contact_number`, `address`, `email`) VALUES
                                                                                                                                   (1, 'Ryzza Mae', 'Dizon', '1992-07-11', 'Female', '09994445555', 'Caloocan', 'dizon@gmail.com'),
                                                                                                                                   (2, 'Kim', 'Domingo', '1896-07-12', 'Female', '09987776666', 'Gate of Heaven', 'kim@gmail.com'),
                                                                                                                                   (3, 'Jimuel', 'Ereno', '2003-05-10', 'Male', '09287789898', 'Pulilan, Taiwan', 'jimuel@gmail.com'),
                                                                                                                                   (4, 'Joseph', 'Flores', '1995-12-10', 'Male', '09457678787', 'Rene, Mindanao', 'joseph@gmail.com'),
                                                                                                                                   (5, 'Abigail', 'Beltran', '2000-12-21', 'Female', '09656863645', 'San Antonio, Pampanga', 'abi@gmail.com');

-- --------------------------------------------------------

--
-- Table structure for table `payments`
--

CREATE TABLE `payments` (
                            `payment_id` int(11) NOT NULL,
                            `invoice_id` int(11) NOT NULL,
                            `payment_date` date NOT NULL,
                            `amount_paid` decimal(10,2) NOT NULL,
                            `payment_method` varchar(50) DEFAULT NULL,
                            `reference_number` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `payments`
--

INSERT INTO `payments` (`payment_id`, `invoice_id`, `payment_date`, `amount_paid`, `payment_method`, `reference_number`) VALUES
                                                                                                                             (1, 1, '2026-12-27', 800.00, 'Cash', 'CASH-20261227-001'),
                                                                                                                             (2, 2, '2026-12-27', 300.00, 'Cash', 'PARTIAL-TEST-001'),
                                                                                                                             (3, 2, '2026-12-27', 500.00, 'Cash', 'PARTIAL-TEST-002'),
                                                                                                                             (4, 3, '2026-12-28', 300.00, 'Cash', 'TEST-PAY-001'),
                                                                                                                             (5, 3, '2026-12-28', 500.00, 'Cash', 'TEST-PAY-002'),
                                                                                                                             (6, 4, '2026-12-28', 200.00, 'Cash', 'TRANSACTION-TEST-001'),
                                                                                                                             (8, 4, '2026-12-28', 600.00, 'Cash', 'TRANSACTION-TEST-UPDATED-008'),
                                                                                                                             (9, 5, '2026-12-28', 800.00, 'Cash', 'CASH-20261228-005');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
                         `user_id` int(11) NOT NULL,
                         `full_name` varchar(100) NOT NULL,
                         `username` varchar(50) NOT NULL,
                         `password` varchar(255) NOT NULL,
                         `role` enum('Admin','Dentist','Receptionist') NOT NULL,
                         `email` varchar(100) DEFAULT NULL,
                         `status` enum('Active','Inactive') DEFAULT 'Active'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `full_name`, `username`, `password`, `role`, `email`, `status`) VALUES
                                                                                                    (1, 'Paul James Flores', 'testadmin', '$2a$12$OIklFY0ninncZyIc94p8RuM3I9N4CokhrH2irgLRr0TD3OvyPz6yq', 'Admin', 'testadmin@example.com', 'Active'),
                                                                                                    (2, 'Julius Christian', 'dentist01', '$2a$12$orr3b9xsuD/CU7v8HVxU2O8o45qw/d2VLehfWUemh5Ji0omMsH0KW', 'Dentist', 'dentist01@clinic.com', 'Active'),
                                                                                                    (3, 'John Edzel Buenaventura', 'Idzel', '$2a$12$kyIPL5o4RWqFQWiETmaOAuI2JSSb1ah8bEC.jaWzI00EGVMpqq8Iq', 'Receptionist', 'Idzel@gmail.com', 'Active'),
                                                                                                    (4, 'Ina Luisa Gonzalez', 'Ina01', '$2a$12$TckoHwcxDOulcj6LHcsvue3cIQIiS96DABpwl/MOqS9i1MxxcNWdW', 'Dentist', 'inacelso@gmail.com', 'Active');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `appointments`
--
ALTER TABLE `appointments`
    ADD PRIMARY KEY (`appointment_id`),
  ADD KEY `fk_appointments_patients` (`patient_id`),
  ADD KEY `fk_appointments_dentists` (`dentist_id`);

--
-- Indexes for table `appointment_services`
--
ALTER TABLE `appointment_services`
    ADD PRIMARY KEY (`appointment_service_id`),
  ADD KEY `fk_appservices_appointments` (`appointment_id`),
  ADD KEY `fk_appservices_services` (`service_id`);

--
-- Indexes for table `dental_records`
--
ALTER TABLE `dental_records`
    ADD PRIMARY KEY (`record_id`),
  ADD KEY `fk_records_patients` (`patient_id`),
  ADD KEY `fk_records_dentists` (`dentist_id`),
  ADD KEY `fk_records_appointments` (`appointment_id`);

--
-- Indexes for table `dental_services`
--
ALTER TABLE `dental_services`
    ADD PRIMARY KEY (`service_id`);

--
-- Indexes for table `dentists`
--
ALTER TABLE `dentists`
    ADD PRIMARY KEY (`dentist_id`),
  ADD UNIQUE KEY `user_id` (`user_id`),
  ADD UNIQUE KEY `license_number` (`license_number`);

--
-- Indexes for table `invoices`
--
ALTER TABLE `invoices`
    ADD PRIMARY KEY (`invoice_id`),
  ADD UNIQUE KEY `appointment_id` (`appointment_id`),
  ADD KEY `fk_invoices_patients` (`patient_id`);

--
-- Indexes for table `patients`
--
ALTER TABLE `patients`
    ADD PRIMARY KEY (`patient_id`);

--
-- Indexes for table `payments`
--
ALTER TABLE `payments`
    ADD PRIMARY KEY (`payment_id`),
  ADD UNIQUE KEY `uq_payments_reference_number` (`reference_number`),
  ADD KEY `fk_payments_invoices` (`invoice_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
    ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `appointments`
--
ALTER TABLE `appointments`
    MODIFY `appointment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `appointment_services`
--
ALTER TABLE `appointment_services`
    MODIFY `appointment_service_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `dental_records`
--
ALTER TABLE `dental_records`
    MODIFY `record_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- AUTO_INCREMENT for table `dental_services`
--
ALTER TABLE `dental_services`
    MODIFY `service_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=144;

--
-- AUTO_INCREMENT for table `dentists`
--
ALTER TABLE `dentists`
    MODIFY `dentist_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT for table `invoices`
--
ALTER TABLE `invoices`
    MODIFY `invoice_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `patients`
--
ALTER TABLE `patients`
    MODIFY `patient_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `payments`
--
ALTER TABLE `payments`
    MODIFY `payment_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=10;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
    MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `appointments`
--
ALTER TABLE `appointments`
    ADD CONSTRAINT `fk_appointments_dentists` FOREIGN KEY (`dentist_id`) REFERENCES `dentists` (`dentist_id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_appointments_patients` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON UPDATE CASCADE;

--
-- Constraints for table `appointment_services`
--
ALTER TABLE `appointment_services`
    ADD CONSTRAINT `fk_appservices_appointments` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`appointment_id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_appservices_services` FOREIGN KEY (`service_id`) REFERENCES `dental_services` (`service_id`) ON UPDATE CASCADE;

--
-- Constraints for table `dental_records`
--
ALTER TABLE `dental_records`
    ADD CONSTRAINT `fk_records_appointments` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`appointment_id`),
  ADD CONSTRAINT `fk_records_dentists` FOREIGN KEY (`dentist_id`) REFERENCES `dentists` (`dentist_id`) ON UPDATE CASCADE,
                                                                                                                                                                                                                                      ADD CONSTRAINT `fk_records_patients` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON UPDATE CASCADE;

--
-- Constraints for table `dentists`
--
ALTER TABLE `dentists`
    ADD CONSTRAINT `fk_dentists_users` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`) ON UPDATE CASCADE;

--
-- Constraints for table `invoices`
--
ALTER TABLE `invoices`
    ADD CONSTRAINT `fk_invoices_appointments` FOREIGN KEY (`appointment_id`) REFERENCES `appointments` (`appointment_id`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_invoices_patients` FOREIGN KEY (`patient_id`) REFERENCES `patients` (`patient_id`) ON UPDATE CASCADE;

--
-- Constraints for table `payments`
--
ALTER TABLE `payments`
    ADD CONSTRAINT `fk_payments_invoices` FOREIGN KEY (`invoice_id`) REFERENCES `invoices` (`invoice_id`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
