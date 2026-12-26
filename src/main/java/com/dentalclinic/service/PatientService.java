
package com.dentalclinic.service;

import com.dentalclinic.model.Patient;

import java.util.List;
import java.util.Optional;

public interface PatientService {

    List<Patient> getAllPatients();
    Optional<Patient> getPatientById(int patientId);
    Optional<Patient> getPatientByEmail(String email);
    List<Patient> getPatientsByDentistId(int dentistId);
    boolean registerPatient(Patient patient);
    boolean updatePatient(Patient patient);
    boolean deletePatient(int patientId);
}
