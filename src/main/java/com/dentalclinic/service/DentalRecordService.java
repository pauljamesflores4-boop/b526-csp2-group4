
package com.dentalclinic.service;

import com.dentalclinic.model.DentalRecord;

import java.util.List;
import java.util.Optional;

public interface DentalRecordService {

    // Retrieve all dental records
    List<DentalRecord> getAllDentalRecords();

    // Retrieve a dental record by ID
    Optional<DentalRecord> getDentalRecordById(int recordId);

    // Retrieve dental records by patient ID
    List<DentalRecord> getDentalRecordsByPatientId(int patientId);

    // Retrieve dental records by dentist ID
    List<DentalRecord> getDentalRecordsByDentistId(int dentistId);

    // Retrieve a dental record by appointment ID
    Optional<DentalRecord> getDentalRecordByAppointmentId(int appointmentId);

    // Create a new dental record
    boolean createDentalRecord(DentalRecord dentalRecord);

    // Update an existing dental record
    boolean updateDentalRecord(DentalRecord dentalRecord);

    // Delete a dental record
    boolean deleteDentalRecord(int recordId);
}
