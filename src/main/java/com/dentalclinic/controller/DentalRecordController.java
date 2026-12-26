package com.dentalclinic.controller;

import com.dentalclinic.model.DentalRecord;
import com.dentalclinic.service.DentalRecordService;
import com.dentalclinic.view.DentalRecordView;

import java.util.List;
import java.util.Optional;

public class DentalRecordController {
    private final DentalRecordService dentalRecordService;
    private final DentalRecordView dentalRecordView;
    public DentalRecordController(
            DentalRecordService dentalRecordService,
            DentalRecordView dentalRecordView) {
        this.dentalRecordService = dentalRecordService;
        this.dentalRecordView = dentalRecordView;
    }
    public void manageDentalRecords() {
        int choice;
        do {
            dentalRecordView.displayDentalRecordMenu();
            choice = dentalRecordView.getMenuChoice();
            switch (choice) {
                case 1:
                    createDentalRecord();
                    break;
                case 2:
                    viewAllDentalRecords();
                    break;
                case 3:
                    searchDentalRecord();
                    break;
                case 4:
                    updateDentalRecord();
                    break;
                case 5:
                    deleteDentalRecord();
                    break;
                case 0:
                    break;
                default:
                    dentalRecordView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }
        } while (choice != 0);
    }

    public void manageDentistDentalRecords(int dentistId) {

        if (dentistId <= 0) {
            dentalRecordView.displayErrorMessage("Invalid dentist ID.");
            return;
        }

        int choice;

        do {
            dentalRecordView.displayDentistDentalRecordMenu();
            choice = dentalRecordView.getMenuChoice();

            switch (choice) {
                case 1:
                    createDentistDentalRecord(dentistId);
                    break;

                case 2:
                    viewDentistDentalRecords(dentistId);
                    break;

                case 3:
                    searchDentistDentalRecord(dentistId);
                    break;

                case 4:
                    updateDentistDentalRecord(dentistId);
                    break;

                case 5:
                    deleteDentistDentalRecord(dentistId);
                    break;

                case 0:
                    break;

                default:
                    dentalRecordView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }

        } while (choice != 0);
    }

    private void createDentistDentalRecord(int dentistId) {

        DentalRecord record =
                dentalRecordView.getDentistDentalRecordDetails();

        if (record == null) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record information."
            );
            return;
        }

        try {
            record.setDentistId(dentistId);

            boolean success =
                    dentalRecordService.createDentalRecordForDentist(
                            record,
                            dentistId
                    );

            if (success) {
                dentalRecordView.displaySuccessMessage(
                        "Dental record created successfully!"
                );
            } else {
                dentalRecordView.displayErrorMessage(
                        "Failed to create dental record."
                );
            }

        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }

    private void viewDentistDentalRecords(int dentistId) {

        try {
            List<DentalRecord> records =
                    dentalRecordService.getDentalRecordsByDentistId(
                            dentistId
                    );

            dentalRecordView.displayAllDentalRecords(records);

        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }

    private void searchDentistDentalRecord(int dentistId) {

        int recordId = dentalRecordView.getRecordId();

        if (recordId <= 0) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record ID."
            );
            return;
        }

        try {
            Optional<DentalRecord> record =
                    dentalRecordService.getDentalRecordByIdForDentist(
                            recordId,
                            dentistId
                    );

            dentalRecordView.displayDentalRecord(
                    record.orElse(null)
            );

        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }

    private void updateDentistDentalRecord(int dentistId) {

        int recordId = dentalRecordView.getRecordId();

        if (recordId <= 0) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record ID."
            );
            return;
        }

        try {
            Optional<DentalRecord> existingRecord =
                    dentalRecordService.getDentalRecordByIdForDentist(
                            recordId,
                            dentistId
                    );

            if (existingRecord.isEmpty()) {
                dentalRecordView.displayErrorMessage(
                        "Dental record not found or does not belong to you."
                );
                return;
            }

            DentalRecord updatedRecord =
                    dentalRecordView.getDentistDentalRecordDetails();

            if (updatedRecord == null) {
                dentalRecordView.displayErrorMessage(
                        "Invalid dental record information."
                );
                return;
            }

            updatedRecord.setRecordId(recordId);
            updatedRecord.setDentistId(dentistId);

            boolean success =
                    dentalRecordService.updateDentalRecordForDentist(
                            updatedRecord,
                            dentistId
                    );

            if (success) {
                dentalRecordView.displaySuccessMessage(
                        "Dental record updated successfully!"
                );
            } else {
                dentalRecordView.displayErrorMessage(
                        "Failed to update dental record."
                );
            }

        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }

    private void deleteDentistDentalRecord(int dentistId) {

        int recordId = dentalRecordView.getRecordId();

        if (recordId <= 0) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record ID."
            );
            return;
        }

        try {
            boolean success =
                    dentalRecordService.deleteDentalRecordForDentist(
                            recordId,
                            dentistId
                    );

            if (success) {
                dentalRecordView.displaySuccessMessage(
                        "Dental record deleted successfully!"
                );
            } else {
                dentalRecordView.displayErrorMessage(
                        "Failed to delete dental record."
                );
            }

        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }

    private void createDentalRecord() {
        DentalRecord record =
                dentalRecordView.getDentalRecordDetails();
        if (record == null) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record information."
            );
            return;
        }
        try {
            boolean success =
                    dentalRecordService.createDentalRecord(record);
            if (success) {
                dentalRecordView.displaySuccessMessage(
                        "Dental record created successfully!"
                );
            } else {
                dentalRecordView.displayErrorMessage(
                        "Failed to create dental record."
                );
            }
        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }
    private void viewAllDentalRecords() {
        List<DentalRecord> records =
                dentalRecordService.getAllDentalRecords();
        dentalRecordView.displayAllDentalRecords(records);
    }
    private void searchDentalRecord() {
        int recordId = dentalRecordView.getRecordId();
        if (recordId <= 0) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record ID."
            );
            return;
        }
        try {
            Optional<DentalRecord> record =
                    dentalRecordService.getDentalRecordById(recordId);
            dentalRecordView.displayDentalRecord(
                    record.orElse(null)
            );
        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }
    private void updateDentalRecord() {
        int recordId = dentalRecordView.getRecordId();
        if (recordId <= 0) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record ID."
            );
            return;
        }
        try {
            Optional<DentalRecord> existingRecord =
                    dentalRecordService.getDentalRecordById(recordId);
            if (existingRecord.isEmpty()) {
                dentalRecordView.displayErrorMessage(
                        "Dental record not found."
                );
                return;
            }
            DentalRecord updatedRecord =
                    dentalRecordView.getDentalRecordDetails();
            if (updatedRecord == null) {
                dentalRecordView.displayErrorMessage(
                        "Invalid dental record information."
                );
                return;
            }
            updatedRecord.setRecordId(recordId);
            boolean success =
                    dentalRecordService.updateDentalRecord(updatedRecord);
            if (success) {
                dentalRecordView.displaySuccessMessage(
                        "Dental record updated successfully!"
                );
            } else {
                dentalRecordView.displayErrorMessage(
                        "Failed to update dental record."
                );
            }
        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }
    private void deleteDentalRecord() {
        int recordId = dentalRecordView.getRecordId();
        if (recordId <= 0) {
            dentalRecordView.displayErrorMessage(
                    "Invalid dental record ID."
            );
            return;
        }
        try {
            boolean success = dentalRecordService.deleteDentalRecord(recordId);
            if (success) {
                dentalRecordView.displaySuccessMessage(
                        "Dental record deleted successfully!"
                );
            } else {
                dentalRecordView.displayErrorMessage(
                        "Failed to delete dental record."
                );
            }
        } catch (IllegalArgumentException e) {
            dentalRecordView.displayErrorMessage(e.getMessage());
        }
    }
}
