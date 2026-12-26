
package com.dentalclinic.repository;

import com.dentalclinic.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {

    List<Patient> findAll();

    Optional<Patient> findById(int patientId);

    Optional<Patient> findByEmail(String email);

    List<Patient> findByDentistId(int dentistId);

    boolean save(Patient patient);

    boolean update(Patient patient);

    boolean delete(int patientId);
}
