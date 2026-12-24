
package com.dentalclinic.service;

import com.dentalclinic.model.DentalRecord;

import java.util.List;
import java.util.Optional;

public interface DentalRecordService {

    List<DentalRecord> getAllDentalRecords();
    Optional<DentalRecord> getDentalRecordById(int recordId);
    List<DentalRecord> getDentalRecordsByPatientId(int patientId);
    List<DentalRecord> getDentalRecordsByDentistId(int dentistId);
    Optional<DentalRecord> getDentalRecordByAppointmentId(int appointmentId);
    boolean createDentalRecord(DentalRecord dentalRecord);
    boolean updateDentalRecord(DentalRecord dentalRecord);
    boolean deleteDentalRecord(int recordId);
}
