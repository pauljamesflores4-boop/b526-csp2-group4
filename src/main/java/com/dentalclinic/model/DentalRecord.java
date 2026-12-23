
package com.dentalclinic.model;

import java.time.LocalDate;

public class DentalRecord {

    private int recordId;
    private int patientId;
    private int dentistId;
    private int appointmentId;
    private String toothNumber;
    private String diagnosis;
    private String prescription;
    private String treatmentNotes;
    private LocalDate recordDate;

    // Default constructor
    public DentalRecord() {
    }

    // Parameterized constructor
    public DentalRecord(int recordId, int patientId, int dentistId,
                        int appointmentId, String toothNumber,
                        String diagnosis, String prescription,
                        String treatmentNotes, LocalDate recordDate) {
        this.recordId = recordId;
        this.patientId = patientId;
        this.dentistId = dentistId;
        this.appointmentId = appointmentId;
        this.toothNumber = toothNumber;
        this.diagnosis = diagnosis;
        this.prescription = prescription;
        this.treatmentNotes = treatmentNotes;
        this.recordDate = recordDate;
    }

    // Getters and Setters
    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getDentistId() {
        return dentistId;
    }

    public void setDentistId(int dentistId) {
        this.dentistId = dentistId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public void setAppointmentId(int appointmentId) {
        this.appointmentId = appointmentId;
    }

    public String getToothNumber() {
        return toothNumber;
    }

    public void setToothNumber(String toothNumber) {
        this.toothNumber = toothNumber;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public String getPrescription() {
        return prescription;
    }

    public void setPrescription(String prescription) {
        this.prescription = prescription;
    }

    public String getTreatmentNotes() {
        return treatmentNotes;
    }

    public void setTreatmentNotes(String treatmentNotes) {
        this.treatmentNotes = treatmentNotes;
    }

    public LocalDate getRecordDate() {
        return recordDate;
    }

    public void setRecordDate(LocalDate recordDate) {
        this.recordDate = recordDate;
    }

    @Override
    public String toString() {
        return "DentalRecord{" +
                "recordId=" + recordId +
                ", patientId=" + patientId +
                ", dentistId=" + dentistId +
                ", appointmentId=" + appointmentId +
                ", toothNumber='" + toothNumber + '\'' +
                ", diagnosis='" + diagnosis + '\'' +
                ", prescription='" + prescription + '\'' +
                ", treatmentNotes='" + treatmentNotes + '\'' +
                ", recordDate=" + recordDate +
                '}';
    }
}
