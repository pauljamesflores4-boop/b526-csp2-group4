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
