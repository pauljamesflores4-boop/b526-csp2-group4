
package com.dentalclinic.service;

import com.dentalclinic.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientService {

    // Retrieve all patients
    List<Patient> getAllPatients();

    // Find patient by ID
    Optional<Patient> getPatientById(int patientId);

    // Find patient by email
    Optional<Patient> getPatientByEmail(String email);

    // Register a new patient
    boolean registerPatient(Patient patient);

    // Update patient information
    boolean updatePatient(Patient patient);

    // Delete patient record
    boolean deletePatient(int patientId);
}
