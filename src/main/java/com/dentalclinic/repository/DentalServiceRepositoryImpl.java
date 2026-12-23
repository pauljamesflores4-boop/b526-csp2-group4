
package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.DentalService;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DentalServiceRepositoryImpl implements DentalServiceRepository {

    // 1. FIND ALL DENTAL SERVICES
    @Override
    public List<DentalService> findAll() {

        List<DentalService> services = new ArrayList<>();

        String sql = """
                SELECT * FROM dental_services
                ORDER BY service_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                services.add(mapResultSetToDentalService(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return services;
    }

    // 2. FIND DENTAL SERVICE BY ID
    @Override
    public Optional<DentalService> findById(int serviceId) {

        String sql = """
                SELECT * FROM dental_services
                WHERE service_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, serviceId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToDentalService(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    // 3. FIND DENTAL SERVICES BY STATUS
    @Override
    public List<DentalService> findByStatus(String status) {

        List<DentalService> services = new ArrayList<>();

        String sql = """
                SELECT * FROM dental_services
                WHERE status = ?
                ORDER BY service_name ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, status);

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    services.add(mapResultSetToDentalService(resultSet));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return services;
    }

    // 4. FIND DENTAL SERVICE BY NAME
    @Override
    public Optional<DentalService> findByName(String serviceName) {

        String sql = """
                SELECT * FROM dental_services
                WHERE service_name = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, serviceName);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToDentalService(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    // 5. SAVE DENTAL SERVICE
    @Override
    public boolean save(DentalService dentalService) {

        String sql = """
                INSERT INTO dental_services
                (service_name, description, service_fee, status)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, dentalService.getServiceName());
            statement.setString(2, dentalService.getDescription());
            statement.setBigDecimal(3, dentalService.getServiceFee());
            statement.setString(4, dentalService.getStatus());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 6. UPDATE DENTAL SERVICE
    @Override
    public boolean update(DentalService dentalService) {

        String sql = """
                UPDATE dental_services
                SET service_name = ?,
                    description = ?,
                    service_fee = ?,
                    status = ?
                WHERE service_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, dentalService.getServiceName());
            statement.setString(2, dentalService.getDescription());
            statement.setBigDecimal(3, dentalService.getServiceFee());
            statement.setString(4, dentalService.getStatus());
            statement.setInt(5, dentalService.getServiceId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 7. DELETE DENTAL SERVICE
    @Override
    public boolean delete(int serviceId) {

        String sql = """
                DELETE FROM dental_services
                WHERE service_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, serviceId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 8. MAP RESULT SET TO DENTAL SERVICE OBJECT
    private DentalService mapResultSetToDentalService(ResultSet resultSet)
            throws SQLException {

        DentalService dentalService = new DentalService();

        dentalService.setServiceId(resultSet.getInt("service_id"));
        dentalService.setServiceName(resultSet.getString("service_name"));
        dentalService.setDescription(resultSet.getString("description"));
        dentalService.setServiceFee(resultSet.getBigDecimal("service_fee"));
        dentalService.setStatus(resultSet.getString("status"));

        return dentalService;
    }
}
