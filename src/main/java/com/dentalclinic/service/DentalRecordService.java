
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

    boolean createDentalRecordForDentist(
            DentalRecord dentalRecord,
            int dentistId
    );

    Optional<DentalRecord> getDentalRecordByIdForDentist(
            int recordId,
            int dentistId
    );

    boolean updateDentalRecordForDentist(
            DentalRecord dentalRecord,
            int dentistId
    );

    boolean deleteDentalRecordForDentist(
            int recordId,
            int dentistId
    );
}
