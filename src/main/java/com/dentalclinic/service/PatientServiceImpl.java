
package com.dentalclinic.service;

import com.dentalclinic.model.Patient;
import com.dentalclinic.repository.PatientRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    // Constructor
    public PatientServiceImpl(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // 1. GET ALL PATIENTS
    @Override
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // 2. GET PATIENT BY ID
    @Override
    public Optional<Patient> getPatientById(int patientId) {

        if (patientId <= 0) {
            return Optional.empty();
        }

        return patientRepository.findById(patientId);
    }

    // 3. GET PATIENT BY EMAIL
    @Override
    public Optional<Patient> getPatientByEmail(String email) {

        if (email == null || email.isBlank()) {
            return Optional.empty();
        }

        return patientRepository.findByEmail(email.trim());
    }

    // 4. REGISTER PATIENT
    @Override
    public boolean registerPatient(Patient patient) {

        if (patient == null) {
            return false;
        }

        if (!isValidName(patient.getFirstName()) ||
                !isValidName(patient.getLastName())) {
            return false;
        }

        if (patient.getBirthDate() == null ||
                patient.getBirthDate().isAfter(LocalDate.now())) {
            return false;
        }

        if (!isValidGender(patient.getGender())) {
            return false;
        }

        if (patient.getContactNumber() == null ||
                patient.getContactNumber().isBlank()) {
            return false;
        }

        if (!isValidEmail(patient.getEmail())) {
            return false;
        }

        // Prevent duplicate email addresses
        if (patientRepository.findByEmail(
                patient.getEmail().trim()).isPresent()) {
            return false;
        }

        patient.setFirstName(patient.getFirstName().trim());
        patient.setLastName(patient.getLastName().trim());
        patient.setContactNumber(patient.getContactNumber().trim());
        patient.setEmail(patient.getEmail().trim());

        if (patient.getAddress() != null) {
            patient.setAddress(patient.getAddress().trim());
        }

        return patientRepository.save(patient);
    }

    // 5. UPDATE PATIENT
    @Override
    public boolean updatePatient(Patient patient) {

        if (patient == null || patient.getPatientId() <= 0) {
            return false;
        }

        if (!isValidName(patient.getFirstName()) ||
                !isValidName(patient.getLastName())) {
            return false;
        }

        if (patient.getBirthDate() == null ||
                patient.getBirthDate().isAfter(LocalDate.now())) {
            return false;
        }

        if (!isValidGender(patient.getGender())) {
            return false;
        }

        if (patient.getContactNumber() == null ||
                patient.getContactNumber().isBlank()) {
            return false;
        }

        if (!isValidEmail(patient.getEmail())) {
            return false;
        }

        if (patientRepository.findById(
                patient.getPatientId()).isEmpty()) {
            return false;
        }

        // Prevent another patient from using the same email
        Optional<Patient> emailOwner =
                patientRepository.findByEmail(patient.getEmail().trim());

        if (emailOwner.isPresent() &&
                emailOwner.get().getPatientId() != patient.getPatientId()) {
            return false;
        }

        patient.setFirstName(patient.getFirstName().trim());
        patient.setLastName(patient.getLastName().trim());
        patient.setContactNumber(patient.getContactNumber().trim());
        patient.setEmail(patient.getEmail().trim());

        if (patient.getAddress() != null) {
            patient.setAddress(patient.getAddress().trim());
        }

        return patientRepository.update(patient);
    }

    // 6. DELETE PATIENT
    @Override
    public boolean deletePatient(int patientId) {

        if (patientId <= 0) {
            return false;
        }

        if (patientRepository.findById(patientId).isEmpty()) {
            return false;
        }

        return patientRepository.delete(patientId);
    }

    // 7. VALIDATE NAME
    private boolean isValidName(String name) {

        return name != null &&
                !name.isBlank() &&
                name.trim().length() <= 50;
    }

    // 8. VALIDATE GENDER
    private boolean isValidGender(String gender) {

        return "Male".equals(gender) ||
                "Female".equals(gender) ||
                "Other".equals(gender);
    }

    // 9. VALIDATE EMAIL
    private boolean isValidEmail(String email) {

        // Email is optional in the patient ERD
        if (email == null || email.isBlank()) {
            return true;
        }

        return email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        );
    }
}
