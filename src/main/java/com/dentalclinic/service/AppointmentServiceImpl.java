
package com.dentalclinic.service;

import com.dentalclinic.model.Appointment;
import com.dentalclinic.repository.AppointmentRepository;
import com.dentalclinic.repository.DentistRepository;
import com.dentalclinic.repository.PatientRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DentistRepository dentistRepository;

    // Constructor
    public AppointmentServiceImpl(
            AppointmentRepository appointmentRepository,
            PatientRepository patientRepository,
            DentistRepository dentistRepository) {

        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.dentistRepository = dentistRepository;
    }

    // 1. GET ALL APPOINTMENTS
    @Override
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.findAll();
    }

    // 2. GET APPOINTMENT BY ID
    @Override
    public Optional<Appointment> getAppointmentById(int appointmentId) {

        if (appointmentId <= 0) {
            return Optional.empty();
        }

        return appointmentRepository.findById(appointmentId);
    }

    // 3. GET APPOINTMENTS BY PATIENT ID
    @Override
    public List<Appointment> getAppointmentsByPatientId(int patientId) {

        if (patientId <= 0) {
            return List.of();
        }

        return appointmentRepository.findByPatientId(patientId);
    }

    // 4. GET APPOINTMENTS BY DENTIST ID
    @Override
    public List<Appointment> getAppointmentsByDentistId(int dentistId) {

        if (dentistId <= 0) {
            return List.of();
        }

        return appointmentRepository.findByDentistId(dentistId);
    }

    // 5. GET APPOINTMENTS BY DATE
    @Override
    public List<Appointment> getAppointmentsByDate(LocalDate appointmentDate) {

        if (appointmentDate == null) {
            return List.of();
        }

        return appointmentRepository.findByDate(appointmentDate);
    }

    // 6. SCHEDULE APPOINTMENT
    @Override
    public boolean scheduleAppointment(Appointment appointment) {

        if (!isValidAppointment(appointment)) {
            return false;
        }

        // Verify patient exists
        if (patientRepository.findById(
                appointment.getPatientId()).isEmpty()) {
            return false;
        }

        // Verify dentist exists
        if (dentistRepository.findById(
                appointment.getDentistId()).isEmpty()) {
            return false;
        }

        // Check dentist scheduling conflict
        if (hasSchedulingConflict(appointment, 0)) {
            return false;
        }

        return appointmentRepository.save(appointment);
    }

    // 7. UPDATE APPOINTMENT
    @Override
    public boolean updateAppointment(Appointment appointment) {

        if (appointment == null ||
                appointment.getAppointmentId() <= 0) {
            return false;
        }

        if (!isValidAppointment(appointment)) {
            return false;
        }

        // Verify existing appointment
        if (appointmentRepository.findById(
                appointment.getAppointmentId()).isEmpty()) {
            return false;
        }

        // Verify patient
        if (patientRepository.findById(
                appointment.getPatientId()).isEmpty()) {
            return false;
        }

        // Verify dentist
        if (dentistRepository.findById(
                appointment.getDentistId()).isEmpty()) {
            return false;
        }

        // Exclude current appointment from conflict checking
        if (hasSchedulingConflict(
                appointment, appointment.getAppointmentId())) {
            return false;
        }

        return appointmentRepository.update(appointment);
    }

    // 8. UPDATE APPOINTMENT STATUS
    @Override
    public boolean updateAppointmentStatus(
            int appointmentId,
            String appointmentStatus) {

        if (appointmentId <= 0 ||
                !isValidStatus(appointmentStatus)) {
            return false;
        }

        Optional<Appointment> appointmentOptional =
                appointmentRepository.findById(appointmentId);

        if (appointmentOptional.isEmpty()) {
            return false;
        }

        Appointment appointment = appointmentOptional.get();

        appointment.setAppointmentStatus(appointmentStatus);

        return appointmentRepository.update(appointment);
    }

    // 9. CANCEL APPOINTMENT
    @Override
    public boolean cancelAppointment(int appointmentId) {

        if (appointmentId <= 0) {
            return false;
        }

        Optional<Appointment> appointmentOptional =
                appointmentRepository.findById(appointmentId);

        if (appointmentOptional.isEmpty()) {
            return false;
        }

        Appointment appointment = appointmentOptional.get();

        if ("Completed".equals(appointment.getAppointmentStatus()) ||
                "Cancelled".equals(appointment.getAppointmentStatus())) {
            return false;
        }

        appointment.setAppointmentStatus("Cancelled");

        return appointmentRepository.update(appointment);
    }

    // 10. DELETE APPOINTMENT
    @Override
    public boolean deleteAppointment(int appointmentId) {

        if (appointmentId <= 0) {
            return false;
        }

        if (appointmentRepository.findById(appointmentId).isEmpty()) {
            return false;
        }

        return appointmentRepository.delete(appointmentId);
    }

    // 11. VALIDATE APPOINTMENT INFORMATION
    private boolean isValidAppointment(Appointment appointment) {

        if (appointment == null) {
            return false;
        }

        if (appointment.getPatientId() <= 0 ||
                appointment.getDentistId() <= 0) {
            return false;
        }

        if (appointment.getAppointmentDate() == null ||
                appointment.getAppointmentTime() == null) {
            return false;
        }

        if (appointment.getAppointmentDate().isBefore(LocalDate.now())) {
            return false;
        }

        return isValidStatus(appointment.getAppointmentStatus());
    }

    // 12. VALIDATE APPOINTMENT STATUS
    private boolean isValidStatus(String status) {

        return "Pending".equals(status) ||
                "Confirmed".equals(status) ||
                "Checked-In".equals(status) ||
                "In Progress".equals(status) ||
                "Completed".equals(status) ||
                "Cancelled".equals(status);
    }

    // 13. CHECK SCHEDULING CONFLICT
    private boolean hasSchedulingConflict(
            Appointment appointment,
            int excludedAppointmentId) {

        List<Appointment> existingAppointments =
                appointmentRepository.findByDate(
                        appointment.getAppointmentDate()
                );

        for (Appointment existing : existingAppointments) {

            if (existing.getAppointmentId() == excludedAppointmentId) {
                continue;
            }

            if (existing.getDentistId() != appointment.getDentistId()) {
                continue;
            }

            if ("Cancelled".equals(existing.getAppointmentStatus())) {
                continue;
            }

            if (existing.getAppointmentTime().equals(
                    appointment.getAppointmentTime())) {
                return true;
            }
        }

        return false;
    }
}
