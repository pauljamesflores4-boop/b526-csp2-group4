package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.Appointment;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AppointmentRepositoryImpl implements AppointmentRepository {

    @Override
    public List<Appointment> findAll() {

        List<Appointment> appointments = new ArrayList<>();

        String sql = """
                SELECT * FROM appointments
                ORDER BY appointment_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                appointments.add(mapResultSetToAppointment(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointments;
    }

    @Override
    public Optional<Appointment> findById(int appointmentId) {

        String sql = """
                SELECT * FROM appointments
                WHERE appointment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToAppointment(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    @Override
    public List<Appointment> findByPatientId(int patientId) {

        List<Appointment> appointments = new ArrayList<>();

        String sql = """
                SELECT * FROM appointments
                WHERE patient_id = ?
                ORDER BY appointment_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patientId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    appointments.add(
                            mapResultSetToAppointment(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointments;
    }

    @Override
    public List<Appointment> findByDentistId(int dentistId) {

        List<Appointment> appointments = new ArrayList<>();

        String sql = """
                SELECT * FROM appointments
                WHERE dentist_id = ?
                ORDER BY appointment_date DESC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, dentistId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    appointments.add(
                            mapResultSetToAppointment(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointments;
    }

    @Override
    public List<Appointment> findByDate(LocalDate appointmentDate) {

        List<Appointment> appointments = new ArrayList<>();

        String sql = """
                SELECT * FROM appointments
                WHERE appointment_date = ?
                ORDER BY appointment_time ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setDate(1, Date.valueOf(appointmentDate));

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    appointments.add(
                            mapResultSetToAppointment(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointments;
    }

    @Override
    public boolean save(Appointment appointment) {

        String sql = """
                INSERT INTO appointments
                (patient_id, dentist_id, appointment_date,
                 appointment_time, appointment_status, notes)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, appointment.getPatientId());
            statement.setInt(2, appointment.getDentistId());
            statement.setDate(3, Date.valueOf(appointment.getAppointmentDate()));
            statement.setTime(4, Time.valueOf(appointment.getAppointmentTime()));
            statement.setString(5, appointment.getAppointmentStatus());
            statement.setString(6, appointment.getNotes());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean update(Appointment appointment) {

        String sql = """
                UPDATE appointments
                SET patient_id = ?,
                    dentist_id = ?,
                    appointment_date = ?,
                    appointment_time = ?,
                    appointment_status = ?,
                    notes = ?
                WHERE appointment_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, appointment.getPatientId());
            statement.setInt(2, appointment.getDentistId());
            statement.setDate(3, Date.valueOf(appointment.getAppointmentDate()));
            statement.setTime(4, Time.valueOf(appointment.getAppointmentTime()));
            statement.setString(5, appointment.getAppointmentStatus());
            statement.setString(6, appointment.getNotes());
            statement.setInt(7, appointment.getAppointmentId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateStatusForDentist(
            int appointmentId,
            int dentistId,
            String appointmentStatus) {

        String sql = """
            UPDATE appointments
            SET appointment_status = ?
            WHERE appointment_id = ?
            AND dentist_id = ?
            """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, appointmentStatus);
            statement.setInt(2, appointmentId);
            statement.setInt(3, dentistId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean delete(int appointmentId) {

        String sql = """
            DELETE FROM appointments
            WHERE appointment_id = ?
            """;

        System.out.println("[DEBUG] Repository delete() called.");
        System.out.println("[DEBUG] Appointment ID: " + appointmentId);

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentId);

            int affectedRows = statement.executeUpdate();

            System.out.println("[DEBUG] Affected rows: " + affectedRows);

            return affectedRows > 0;

        } catch (SQLException e) {
            System.out.println("[DEBUG] SQL Exception occurred.");
            System.out.println("SQL Error Code: " + e.getErrorCode());
            System.out.println("SQL State: " + e.getSQLState());
            System.out.println("SQL Message: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }
    private Appointment mapResultSetToAppointment(ResultSet resultSet)
            throws SQLException {

        Appointment appointment = new Appointment();

        appointment.setAppointmentId(
                resultSet.getInt("appointment_id")
        );
        appointment.setPatientId(
                resultSet.getInt("patient_id")
        );
        appointment.setDentistId(
                resultSet.getInt("dentist_id")
        );
        appointment.setAppointmentDate(
                resultSet.getDate("appointment_date").toLocalDate()
        );
        appointment.setAppointmentTime(
                resultSet.getTime("appointment_time").toLocalTime()
        );
        appointment.setAppointmentStatus(
                resultSet.getString("appointment_status")
        );
        appointment.setNotes(
                resultSet.getString("notes")
        );

        return appointment;
    }
}
