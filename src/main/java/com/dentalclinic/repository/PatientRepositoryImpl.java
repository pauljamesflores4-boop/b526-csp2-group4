package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.Patient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PatientRepositoryImpl implements PatientRepository {

    @Override
    public List<Patient> findAll() {
        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT * FROM patients ORDER BY patient_id ASC";

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                patients.add(mapResultSetToPatient(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patients;
    }

    @Override
    public Optional<Patient> findById(int patientId) {
        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patientId);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapResultSetToPatient(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public Optional<Patient> findByEmail(String email) {
        String sql = "SELECT * FROM patients WHERE email = ?";

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(mapResultSetToPatient(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<Patient> findByDentistId(int dentistId) {

        List<Patient> patients = new ArrayList<>();

        String sql = """
            SELECT DISTINCT p.*
            FROM patients p
            INNER JOIN appointments a
                ON p.patient_id = a.patient_id
            WHERE a.dentist_id = ?
            ORDER BY p.patient_id ASC
            """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, dentistId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    patients.add(mapResultSetToPatient(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return patients;
    }

    @Override
    public boolean save(Patient patient) {
        String sql = """
                INSERT INTO patients
                (first_name, last_name, birth_date, gender,
                 contact_number, address, email)
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, patient.getFirstName());
            statement.setString(2, patient.getLastName());
            statement.setDate(3, Date.valueOf(patient.getBirthDate()));
            statement.setString(4, patient.getGender());
            statement.setString(5, patient.getContactNumber());
            statement.setString(6, patient.getAddress());
            statement.setString(7, patient.getEmail());

            statement.executeUpdate();
            return true;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean update(Patient patient) {
        String sql = """
                UPDATE patients
                SET first_name = ?,
                    last_name = ?,
                    birth_date = ?,
                    gender = ?,
                    contact_number = ?,
                    address = ?,
                    email = ?
                WHERE patient_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, patient.getFirstName());
            statement.setString(2, patient.getLastName());
            statement.setDate(3, Date.valueOf(patient.getBirthDate()));
            statement.setString(4, patient.getGender());
            statement.setString(5, patient.getContactNumber());
            statement.setString(6, patient.getAddress());
            statement.setString(7, patient.getEmail());
            statement.setInt(8, patient.getPatientId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean delete(int patientId) {
        String sql = "DELETE FROM patients WHERE patient_id = ?";

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patientId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    private Patient mapResultSetToPatient(ResultSet resultSet)
            throws SQLException {

        Patient patient = new Patient();

        patient.setPatientId(resultSet.getInt("patient_id"));
        patient.setFirstName(resultSet.getString("first_name"));
        patient.setLastName(resultSet.getString("last_name"));
        patient.setBirthDate(
                resultSet.getDate("birth_date").toLocalDate()
        );
        patient.setGender(resultSet.getString("gender"));
        patient.setContactNumber(resultSet.getString("contact_number"));
        patient.setAddress(resultSet.getString("address"));
        patient.setEmail(resultSet.getString("email"));

        return patient;
    }
}
