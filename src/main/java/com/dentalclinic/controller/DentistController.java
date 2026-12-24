package com.dentalclinic.controller;

import com.dentalclinic.model.Dentist;
import com.dentalclinic.service.DentistService;
import com.dentalclinic.view.DentistView;

import java.util.List;
import java.util.Optional;

public class DentistController {

    private final DentistService dentistService;
    private final DentistView dentistView;

    public DentistController(
            DentistService dentistService,
            DentistView dentistView) {
        this.dentistService = dentistService;
        this.dentistView = dentistView;
    }

    public void manageDentists() {
        int choice;
        do {
            dentistView.displayDentistMenu();
            choice = dentistView.getMenuChoice();
            switch (choice) {
                case 1:
                    addDentist();
                    break;
                case 2:
                    viewAllDentists();
                    break;
                case 3:
                    searchDentist();
                    break;
                case 4:
                    updateDentist();
                    break;
                case 5:
                    deleteDentist();
                    break;
                case 0:
                    break;
                default:
                    dentistView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }
        } while (choice != 0);
    }

    private void addDentist() {
        Dentist dentist = dentistView.getDentistDetails();
        if (dentist == null) {
            dentistView.displayErrorMessage(
                    "Invalid dentist information."
            );
            return;
        }

        boolean success = dentistService.addDentist(dentist);

        if (success) {
            dentistView.displaySuccessMessage(
                    "Dentist added successfully!"
            );
        } else {
            dentistView.displayErrorMessage(
                    "Failed to add dentist. Check the information or User ID."
            );
        }
    }

    private void viewAllDentists() {
        List<Dentist> dentists =
                dentistService.getAllDentists();
        dentistView.displayAllDentists(dentists);
    }

    private void searchDentist() {
        int dentistId = dentistView.getDentistId();
        if (dentistId <= 0) {
            dentistView.displayErrorMessage(
                    "Invalid dentist ID."
            );
            return;
        }

        Optional<Dentist> dentist =
                dentistService.getDentistById(dentistId);
        dentistView.displayDentist(dentist.orElse(null));
    }

    private void updateDentist() {

        int dentistId = dentistView.getDentistId();

        if (dentistId <= 0) {
            dentistView.displayErrorMessage(
                    "Invalid dentist ID."
            );
            return;
        }

        Optional<Dentist> existingDentist =
                dentistService.getDentistById(dentistId);

        if (existingDentist.isEmpty()) {
            dentistView.displayErrorMessage(
                    "Dentist not found."
            );
            return;
        }

        Dentist updatedDentist =
                dentistView.getDentistDetails();

        if (updatedDentist == null) {
            dentistView.displayErrorMessage(
                    "Invalid dentist information."
            );
            return;
        }

        updatedDentist.setDentistId(dentistId);
        boolean success =
                dentistService.updateDentist(updatedDentist);

        if (success) {
            dentistView.displaySuccessMessage(
                    "Dentist information updated successfully!"
            );
        } else {
            dentistView.displayErrorMessage(
                    "Failed to update dentist information."
            );
        }
    }

    private void deleteDentist() {
        int dentistId = dentistView.getDentistId();
        if (dentistId <= 0) {
            dentistView.displayErrorMessage(
                    "Invalid dentist ID."
            );
            return;
        }
        boolean success =
                dentistService.deleteDentist(dentistId);
        if (success) {
            dentistView.displaySuccessMessage(
                    "Dentist deleted successfully!"
            );
        } else {
            dentistView.displayErrorMessage(
                    "Failed to delete dentist."
            );
        }
    }
}
