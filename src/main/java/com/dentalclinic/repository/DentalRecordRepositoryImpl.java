
package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.DentalRecord;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DentalRecordRepositoryImpl implements DentalRecordRepository {

    @Override
    public List<DentalRecord> findAll() {

        List<DentalRecord> records = new ArrayList<>();

        String sql = """
                SELECT * FROM dental_records
                ORDER BY record_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                records.add(mapResultSetToDentalRecord(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    @Override
    public Optional<DentalRecord> findById(int recordId) {

        String sql = """
                SELECT * FROM dental_records
                WHERE record_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, recordId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToDentalRecord(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<DentalRecord> findByPatientId(int patientId) {

        List<DentalRecord> records = new ArrayList<>();

        String sql = """
                SELECT * FROM dental_records
                WHERE patient_id = ?
                ORDER BY record_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patientId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    records.add(mapResultSetToDentalRecord(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    @Override
    public List<DentalRecord> findByDentistId(int dentistId) {

        List<DentalRecord> records = new ArrayList<>();

        String sql = """
                SELECT * FROM dental_records
                WHERE dentist_id = ?
                ORDER BY record_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, dentistId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    records.add(mapResultSetToDentalRecord(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return records;
    }

    @Override
    public Optional<DentalRecord> findByAppointmentId(int appointmentId) {

        String sql = """
                SELECT * FROM dental_records
                WHERE appointment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToDentalRecord(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public boolean save(DentalRecord dentalRecord) {

        String sql = """
                INSERT INTO dental_records
                (patient_id, dentist_id, appointment_id,
                 tooth_number, diagnosis, prescription,
                 treatment_notes, record_date)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, dentalRecord.getPatientId());
            statement.setInt(2, dentalRecord.getDentistId());
            statement.setInt(3, dentalRecord.getAppointmentId());
            statement.setString(4, dentalRecord.getToothNumber());
            statement.setString(5, dentalRecord.getDiagnosis());
            statement.setString(6, dentalRecord.getPrescription());
            statement.setString(7, dentalRecord.getTreatmentNotes());
            statement.setDate(8, Date.valueOf(dentalRecord.getRecordDate()));

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean update(DentalRecord dentalRecord) {

        String sql = """
                UPDATE dental_records
                SET patient_id = ?,
                    dentist_id = ?,
                    appointment_id = ?,
                    tooth_number = ?,
                    diagnosis = ?,
                    prescription = ?,
                    treatment_notes = ?,
                    record_date = ?
                WHERE record_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, dentalRecord.getPatientId());
            statement.setInt(2, dentalRecord.getDentistId());
            statement.setInt(3, dentalRecord.getAppointmentId());
            statement.setString(4, dentalRecord.getToothNumber());
            statement.setString(5, dentalRecord.getDiagnosis());
            statement.setString(6, dentalRecord.getPrescription());
            statement.setString(7, dentalRecord.getTreatmentNotes());
            statement.setDate(8, Date.valueOf(dentalRecord.getRecordDate()));
            statement.setInt(9, dentalRecord.getRecordId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean delete(int recordId) {

        String sql = """
                DELETE FROM dental_records
                WHERE record_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, recordId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    @Override
    public Optional<DentalRecord> findByIdAndDentistId(
            int recordId,
            int dentistId) {

        String sql = """
            SELECT * FROM dental_records
            WHERE record_id = ?
            AND dentist_id = ?
            """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, recordId);
            statement.setInt(2, dentistId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToDentalRecord(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public boolean saveForDentist(
            DentalRecord dentalRecord,
            int dentistId) {

        if (dentalRecord.getDentistId() != dentistId) {
            return false;
        }

        String sql = """
            INSERT INTO dental_records
            (patient_id, dentist_id, appointment_id,
             tooth_number, diagnosis, prescription,
             treatment_notes, record_date)
            SELECT ?, ?, ?, ?, ?, ?, ?, ?
            WHERE EXISTS (
                SELECT 1 FROM appointments
                WHERE appointment_id = ?
                AND dentist_id = ?
                AND patient_id = ?
            )
            """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, dentalRecord.getPatientId());
            statement.setInt(2, dentistId);
            statement.setInt(3, dentalRecord.getAppointmentId());
            statement.setString(4, dentalRecord.getToothNumber());
            statement.setString(5, dentalRecord.getDiagnosis());
            statement.setString(6, dentalRecord.getPrescription());
            statement.setString(7, dentalRecord.getTreatmentNotes());
            statement.setDate(8, Date.valueOf(dentalRecord.getRecordDate()));

            statement.setInt(9, dentalRecord.getAppointmentId());
            statement.setInt(10, dentistId);
            statement.setInt(11, dentalRecord.getPatientId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateForDentist(
            DentalRecord dentalRecord,
            int dentistId) {

        if (dentalRecord.getDentistId() != dentistId) {
            return false;
        }

        String sql = """
            UPDATE dental_records
            SET patient_id = ?,
                appointment_id = ?,
                tooth_number = ?,
                diagnosis = ?,
                prescription = ?,
                treatment_notes = ?,
                record_date = ?
            WHERE record_id = ?
            AND dentist_id = ?
            AND EXISTS (
                SELECT 1 FROM appointments
                WHERE appointment_id = ?
                AND dentist_id = ?
                AND patient_id = ?
            )
            """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, dentalRecord.getPatientId());
            statement.setInt(2, dentalRecord.getAppointmentId());
            statement.setString(3, dentalRecord.getToothNumber());
            statement.setString(4, dentalRecord.getDiagnosis());
            statement.setString(5, dentalRecord.getPrescription());
            statement.setString(6, dentalRecord.getTreatmentNotes());
            statement.setDate(7, Date.valueOf(dentalRecord.getRecordDate()));

            statement.setInt(8, dentalRecord.getRecordId());
            statement.setInt(9, dentistId);

            statement.setInt(10, dentalRecord.getAppointmentId());
            statement.setInt(11, dentistId);
            statement.setInt(12, dentalRecord.getPatientId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean deleteForDentist(
            int recordId,
            int dentistId) {

        String sql = """
            DELETE FROM dental_records
            WHERE record_id = ?
            AND dentist_id = ?
            """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, recordId);
            statement.setInt(2, dentistId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }


    private DentalRecord mapResultSetToDentalRecord(ResultSet resultSet)
            throws SQLException {

        DentalRecord record = new DentalRecord();

        record.setRecordId(resultSet.getInt("record_id"));
        record.setPatientId(resultSet.getInt("patient_id"));
        record.setDentistId(resultSet.getInt("dentist_id"));
        record.setAppointmentId(resultSet.getInt("appointment_id"));
        record.setToothNumber(resultSet.getString("tooth_number"));
        record.setDiagnosis(resultSet.getString("diagnosis"));
        record.setPrescription(resultSet.getString("prescription"));
        record.setTreatmentNotes(resultSet.getString("treatment_notes"));
        record.setRecordDate(
                resultSet.getDate("record_date").toLocalDate()
        );

        return record;
    }
}
