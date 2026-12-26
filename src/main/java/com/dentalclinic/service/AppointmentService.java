package com.dentalclinic.service;

import com.dentalclinic.model.Appointment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentService {

    List<Appointment> getAllAppointments();
    Optional<Appointment> getAppointmentById(int appointmentId);
    List<Appointment> getAppointmentsByPatientId(int patientId);
    List<Appointment> getAppointmentsByDentistId(int dentistId);
    List<Appointment> getAppointmentsByDate(LocalDate appointmentDate);
    boolean scheduleAppointment(Appointment appointment);
    boolean updateAppointment(Appointment appointment);
    boolean updateAppointmentStatus(
            int appointmentId,
            String appointmentStatus
    );

    boolean updateDentistAppointmentStatus(
            int appointmentId,
            int dentistId,
            String appointmentStatus
    );
    boolean cancelAppointment(int appointmentId);
    boolean deleteAppointment(int appointmentId);


}
