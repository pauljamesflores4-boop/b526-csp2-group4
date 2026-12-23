
package com.dentalclinic.repository;

import com.dentalclinic.model.Appointment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    List<Appointment> findAll();

    Optional<Appointment> findById(int appointmentId);

    List<Appointment> findByPatientId(int patientId);

    List<Appointment> findByDentistId(int dentistId);

    List<Appointment> findByDate(LocalDate appointmentDate);

    boolean save(Appointment appointment);

    boolean update(Appointment appointment);

    boolean delete(int appointmentId);
}
