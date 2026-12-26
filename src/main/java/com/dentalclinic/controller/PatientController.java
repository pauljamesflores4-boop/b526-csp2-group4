package com.dentalclinic.controller;

import com.dentalclinic.model.Patient;
import com.dentalclinic.service.PatientService;
import com.dentalclinic.view.PatientView;

import java.util.List;
import java.util.Optional;

public class PatientController {

    private final PatientService patientService;
    private final PatientView patientView;

    public PatientController(
            PatientService patientService,
            PatientView patientView) {

        this.patientService = patientService;
        this.patientView = patientView;
    }

    public void managePatients() {

        int choice;

        do {
            patientView.displayPatientMenu();
            choice = patientView.getMenuChoice();

            switch (choice) {
                case 1:
                    registerPatient();
                    break;

                case 2:
                    viewAllPatients();
                    break;

                case 3:
                    searchPatient();
                    break;

                case 4:
                    updatePatient();
                    break;

                case 5:
                    deletePatient();
                    break;

                case 0:
                    break;

                default:
                    patientView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }

        } while (choice != 0);
    }

    public void viewDentistPatients(int dentistId) {

        if (dentistId <= 0) {
            patientView.displayErrorMessage("Invalid dentist ID.");
            return;
        }

        List<Patient> patients =
                patientService.getPatientsByDentistId(dentistId);

        patientView.displayAllPatients(patients);
    }

    private void registerPatient() {

        Patient patient = patientView.getPatientDetails();

        if (patient == null) {
            patientView.displayErrorMessage(
                    "Invalid patient information."
            );
            return;
        }

        boolean success = patientService.registerPatient(patient);

        if (success) {
            patientView.displaySuccessMessage(
                    "Patient registered successfully!"
            );
        } else {
            patientView.displayErrorMessage(
                    "Failed to register patient."
            );
        }
    }

    private void viewAllPatients() {

        List<Patient> patients =
                patientService.getAllPatients();

        patientView.displayAllPatients(patients);
    }

    private void searchPatient() {

        int patientId = patientView.getPatientId();

        if (patientId <= 0) {
            patientView.displayErrorMessage(
                    "Invalid patient ID."
            );
            return;
        }

        Optional<Patient> patient =
                patientService.getPatientById(patientId);

        patientView.displayPatient(patient.orElse(null));
    }

    private void updatePatient() {

        int patientId = patientView.getPatientId();

        if (patientId <= 0) {
            patientView.displayErrorMessage(
                    "Invalid patient ID."
            );
            return;
        }

        Optional<Patient> existingPatient =
                patientService.getPatientById(patientId);

        if (existingPatient.isEmpty()) {
            patientView.displayErrorMessage(
                    "Patient not found."
            );
            return;
        }

        Patient updatedPatient =
                patientView.getPatientDetails();

        if (updatedPatient == null) {
            patientView.displayErrorMessage(
                    "Invalid patient information."
            );
            return;
        }

        updatedPatient.setPatientId(patientId);

        boolean success =
                patientService.updatePatient(updatedPatient);

        if (success) {
            patientView.displaySuccessMessage(
                    "Patient information updated successfully!"
            );
        } else {
            patientView.displayErrorMessage(
                    "Failed to update patient information."
            );
        }
    }

    private void deletePatient() {

        int patientId = patientView.getPatientId();

        if (patientId <= 0) {
            patientView.displayErrorMessage(
                    "Invalid patient ID."
            );
            return;
        }

        boolean success =
                patientService.deletePatient(patientId);

        if (success) {
            patientView.displaySuccessMessage(
                    "Patient deleted successfully!"
            );
        } else {
            patientView.displayErrorMessage(
                    "Failed to delete patient."
            );
        }
    }
}
