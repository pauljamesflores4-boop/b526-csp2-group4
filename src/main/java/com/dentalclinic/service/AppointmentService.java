
package com.dentalclinic.service;

import com.dentalclinic.model.Appointment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentService {

    // Retrieve all appointments
    List<Appointment> getAllAppointments();

    // Find appointment by ID
    Optional<Appointment> getAppointmentById(int appointmentId);

    // Find appointments by patient ID
    List<Appointment> getAppointmentsByPatientId(int patientId);

    // Find appointments by dentist ID
    List<Appointment> getAppointmentsByDentistId(int dentistId);

    // Find appointments by date
    List<Appointment> getAppointmentsByDate(LocalDate appointmentDate);

    // Schedule a new appointment
    boolean scheduleAppointment(Appointment appointment);

    // Update appointment information
    boolean updateAppointment(Appointment appointment);

    // Update appointment status
    boolean updateAppointmentStatus(
            int appointmentId,
            String appointmentStatus
    );

    // Cancel an appointment
    boolean cancelAppointment(int appointmentId);

    // Delete an appointment
    boolean deleteAppointment(int appointmentId);
}
