
package com.dentalclinic.service;

import com.dentalclinic.model.Appointment;
import com.dentalclinic.model.DentalRecord;
import com.dentalclinic.repository.AppointmentRepository;
import com.dentalclinic.repository.DentalRecordRepository;
import com.dentalclinic.repository.DentistRepository;
import com.dentalclinic.repository.PatientRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class DentalRecordServiceImpl implements DentalRecordService {

    private final DentalRecordRepository dentalRecordRepository;
    private final PatientRepository patientRepository;
    private final DentistRepository dentistRepository;
    private final AppointmentRepository appointmentRepository;

    public DentalRecordServiceImpl(
            DentalRecordRepository dentalRecordRepository,
            PatientRepository patientRepository,
            DentistRepository dentistRepository,
            AppointmentRepository appointmentRepository) {

        this.dentalRecordRepository = dentalRecordRepository;
        this.patientRepository = patientRepository;
        this.dentistRepository = dentistRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @Override
    public List<DentalRecord> getAllDentalRecords() {
        return dentalRecordRepository.findAll();
    }

    @Override
    public Optional<DentalRecord> getDentalRecordById(int recordId) {
        if (recordId <= 0) {
            throw new IllegalArgumentException("Invalid dental record ID.");
        }

        return dentalRecordRepository.findById(recordId);
    }

    @Override
    public List<DentalRecord> getDentalRecordsByPatientId(int patientId) {
        if (patientId <= 0 ||
                patientRepository.findById(patientId).isEmpty()) {
            throw new IllegalArgumentException("Patient does not exist.");
        }

        return dentalRecordRepository.findByPatientId(patientId);
    }

    @Override
    public List<DentalRecord> getDentalRecordsByDentistId(int dentistId) {
        if (dentistId <= 0 ||
                dentistRepository.findById(dentistId).isEmpty()) {
            throw new IllegalArgumentException("Dentist does not exist.");
        }

        return dentalRecordRepository.findByDentistId(dentistId);
    }

    @Override
    public Optional<DentalRecord> getDentalRecordByAppointmentId(
            int appointmentId) {

        if (appointmentId <= 0 ||
                appointmentRepository.findById(appointmentId).isEmpty()) {
            throw new IllegalArgumentException("Appointment does not exist.");
        }

        return dentalRecordRepository.findByAppointmentId(appointmentId);
    }

    @Override
    public boolean createDentalRecord(DentalRecord dentalRecord) {
        validateDentalRecord(dentalRecord);

        if (dentalRecordRepository
                .findByAppointmentId(dentalRecord.getAppointmentId())
                .isPresent()) {
            throw new IllegalArgumentException(
                    "A dental record already exists for this appointment.");
        }

        return dentalRecordRepository.save(dentalRecord);
    }

    @Override
    public boolean updateDentalRecord(DentalRecord dentalRecord) {
        validateDentalRecord(dentalRecord);

        if (dentalRecord.getRecordId() <= 0 ||
                dentalRecordRepository.findById(
                        dentalRecord.getRecordId()).isEmpty()) {
            throw new IllegalArgumentException(
                    "Dental record does not exist.");
        }

        Optional<DentalRecord> existingRecord =
                dentalRecordRepository.findByAppointmentId(
                        dentalRecord.getAppointmentId());

        if (existingRecord.isPresent() &&
                existingRecord.get().getRecordId()
                        != dentalRecord.getRecordId()) {
            throw new IllegalArgumentException(
                    "Another dental record already uses this appointment.");
        }

        return dentalRecordRepository.update(dentalRecord);
    }

    @Override
    public boolean deleteDentalRecord(int recordId) {
        if (recordId <= 0 ||
                dentalRecordRepository.findById(recordId).isEmpty()) {
            throw new IllegalArgumentException(
                    "Dental record does not exist.");
        }

        return dentalRecordRepository.delete(recordId);
    }

    private void validateDentalRecord(DentalRecord dentalRecord) {

        if (dentalRecord == null) {
            throw new IllegalArgumentException(
                    "Dental record cannot be null.");
        }

        if (dentalRecord.getPatientId() <= 0 ||
                patientRepository.findById(
                        dentalRecord.getPatientId()).isEmpty()) {
            throw new IllegalArgumentException("Invalid patient.");
        }

        if (dentalRecord.getDentistId() <= 0 ||
                dentistRepository.findById(
                        dentalRecord.getDentistId()).isEmpty()) {
            throw new IllegalArgumentException("Invalid dentist.");
        }

        if (dentalRecord.getAppointmentId() <= 0) {
            throw new IllegalArgumentException("Invalid appointment ID.");
        }

        Appointment appointment = appointmentRepository
                .findById(dentalRecord.getAppointmentId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Appointment does not exist."));

        if (appointment.getPatientId() != dentalRecord.getPatientId()) {
            throw new IllegalArgumentException(
                    "Patient does not match the appointment.");
        }

        if (appointment.getDentistId() != dentalRecord.getDentistId()) {
            throw new IllegalArgumentException(
                    "Dentist does not match the appointment.");
        }

        if (dentalRecord.getRecordDate() == null) {
            throw new IllegalArgumentException(
                    "Record date is required.");
        }

        if (dentalRecord.getRecordDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Record date cannot be in the future.");
        }

        if (dentalRecord.getToothNumber() != null &&
                dentalRecord.getToothNumber().length() > 10) {
            throw new IllegalArgumentException(
                    "Tooth number cannot exceed 10 characters.");
        }
    }
}
