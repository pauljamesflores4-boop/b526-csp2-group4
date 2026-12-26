
package com.dentalclinic.repository;

import com.dentalclinic.model.DentalRecord;

import java.util.List;
import java.util.Optional;

public interface DentalRecordRepository {

    List<DentalRecord> findAll();

    Optional<DentalRecord> findById(int recordId);

    List<DentalRecord> findByPatientId(int patientId);

    List<DentalRecord> findByDentistId(int dentistId);

    Optional<DentalRecord> findByAppointmentId(int appointmentId);

    boolean save(DentalRecord dentalRecord);

    boolean update(DentalRecord dentalRecord);

    boolean delete(int recordId);


    Optional<DentalRecord> findByIdAndDentistId(
            int recordId,
            int dentistId
    );

    boolean saveForDentist(
            DentalRecord dentalRecord,
            int dentistId
    );

    boolean updateForDentist(
            DentalRecord dentalRecord,
            int dentistId
    );

    boolean deleteForDentist(
            int recordId,
            int dentistId
    );

}
