
package com.dentalclinic.repository;

import com.dentalclinic.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientRepository {

    // Retrieve all patients
    List<Patient> findAll();

    // Retrieve a patient by ID
    Optional<Patient> findById(int patientId);

    // Search patient by email
    Optional<Patient> findByEmail(String email);

    // Save a new patient
    boolean save(Patient patient);

    // Update an existing patient
    boolean update(Patient patient);

    // Delete a patient
    boolean delete(int patientId);
}
