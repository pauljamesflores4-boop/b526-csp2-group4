
package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.AppointmentService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AppointmentServiceRepositoryImpl
        implements AppointmentServiceRepository {

    // 1. FIND ALL APPOINTMENT SERVICES
    @Override
    public List<AppointmentService> findAll() {

        List<AppointmentService> appointmentServices =
                new ArrayList<>();

        String sql = """
                SELECT * FROM appointment_services
                ORDER BY appointment_service_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                appointmentServices.add(
                        mapResultSetToAppointmentService(resultSet)
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointmentServices;
    }

    // 2. FIND APPOINTMENT SERVICE BY ID
    @Override
    public Optional<AppointmentService> findById(
            int appointmentServiceId) {

        String sql = """
                SELECT * FROM appointment_services
                WHERE appointment_service_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentServiceId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToAppointmentService(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    // 3. FIND SERVICES BY APPOINTMENT ID
    @Override
    public List<AppointmentService> findByAppointmentId(
            int appointmentId) {

        List<AppointmentService> appointmentServices =
                new ArrayList<>();

        String sql = """
                SELECT * FROM appointment_services
                WHERE appointment_id = ?
                ORDER BY appointment_service_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    appointmentServices.add(
                            mapResultSetToAppointmentService(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointmentServices;
    }

    // 4. FIND APPOINTMENTS BY SERVICE ID
    @Override
    public List<AppointmentService> findByServiceId(int serviceId) {

        List<AppointmentService> appointmentServices =
                new ArrayList<>();

        String sql = """
                SELECT * FROM appointment_services
                WHERE service_id = ?
                ORDER BY appointment_service_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, serviceId);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    appointmentServices.add(
                            mapResultSetToAppointmentService(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return appointmentServices;
    }

    // 5. SAVE APPOINTMENT SERVICE
    @Override
    public boolean save(AppointmentService appointmentService) {

        String sql = """
                INSERT INTO appointment_services
                (appointment_id, service_id, quantity, service_price)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentService.getAppointmentId());
            statement.setInt(2, appointmentService.getServiceId());
            statement.setInt(3, appointmentService.getQuantity());
            statement.setBigDecimal(4, appointmentService.getServicePrice());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 6. UPDATE APPOINTMENT SERVICE
    @Override
    public boolean update(AppointmentService appointmentService) {

        String sql = """
                UPDATE appointment_services
                SET appointment_id = ?,
                    service_id = ?,
                    quantity = ?,
                    service_price = ?
                WHERE appointment_service_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentService.getAppointmentId());
            statement.setInt(2, appointmentService.getServiceId());
            statement.setInt(3, appointmentService.getQuantity());
            statement.setBigDecimal(4, appointmentService.getServicePrice());
            statement.setInt(5, appointmentService.getAppointmentServiceId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 7. DELETE APPOINTMENT SERVICE
    @Override
    public boolean delete(int appointmentServiceId) {

        String sql = """
                DELETE FROM appointment_services
                WHERE appointment_service_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, appointmentServiceId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 8. MAP RESULT SET TO APPOINTMENT SERVICE OBJECT
    private AppointmentService mapResultSetToAppointmentService(
            ResultSet resultSet) throws SQLException {

        AppointmentService appointmentService =
                new AppointmentService();

        appointmentService.setAppointmentServiceId(
                resultSet.getInt("appointment_service_id")
        );

        appointmentService.setAppointmentId(
                resultSet.getInt("appointment_id")
        );

        appointmentService.setServiceId(
                resultSet.getInt("service_id")
        );

        appointmentService.setQuantity(
                resultSet.getInt("quantity")
        );

        appointmentService.setServicePrice(
                resultSet.getBigDecimal("service_price")
        );

        return appointmentService;
    }
}
