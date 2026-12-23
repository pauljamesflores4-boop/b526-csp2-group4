
package com.dentalclinic.repository;

import com.dentalclinic.config.DbConnection;
import com.dentalclinic.model.Dentist;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class DentistRepositoryImpl implements DentistRepository {

    // 1. FIND ALL DENTISTS
    @Override
    public List<Dentist> findAll() {

        List<Dentist> dentists = new ArrayList<>();

        String sql = """
                SELECT * FROM dentists
                ORDER BY dentist_id ASC
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                dentists.add(mapResultSetToDentist(resultSet));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return dentists;
    }

    // 2. FIND DENTIST BY ID
    @Override
    public Optional<Dentist> findById(int dentistId) {

        String sql = """
                SELECT * FROM dentists
                WHERE dentist_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, dentistId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToDentist(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    // 3. FIND DENTIST BY USER ID
    @Override
    public Optional<Dentist> findByUserId(int userId) {

        String sql = """
                SELECT * FROM dentists
                WHERE user_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return Optional.of(
                            mapResultSetToDentist(resultSet)
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return Optional.empty();
    }

    // 4. SAVE DENTIST
    @Override
    public boolean save(Dentist dentist) {

        String sql = """
                INSERT INTO dentists
                (user_id, specialization, license_number, availability)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, dentist.getUserId());
            statement.setString(2, dentist.getSpecialization());
            statement.setString(3, dentist.getLicenseNumber());
            statement.setString(4, dentist.getAvailability());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 5. UPDATE DENTIST
    @Override
    public boolean update(Dentist dentist) {

        String sql = """
                UPDATE dentists
                SET user_id = ?,
                    specialization = ?,
                    license_number = ?,
                    availability = ?
                WHERE dentist_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, dentist.getUserId());
            statement.setString(2, dentist.getSpecialization());
            statement.setString(3, dentist.getLicenseNumber());
            statement.setString(4, dentist.getAvailability());
            statement.setInt(5, dentist.getDentistId());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 6. DELETE DENTIST
    @Override
    public boolean delete(int dentistId) {

        String sql = """
                DELETE FROM dentists
                WHERE dentist_id = ?
                """;

        try (Connection connection = DbConnection.connect();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, dentistId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // 7. MAP RESULT SET TO DENTIST OBJECT
    private Dentist mapResultSetToDentist(ResultSet resultSet)
            throws SQLException {

        Dentist dentist = new Dentist();

        dentist.setDentistId(resultSet.getInt("dentist_id"));
        dentist.setUserId(resultSet.getInt("user_id"));
        dentist.setSpecialization(
                resultSet.getString("specialization")
        );
        dentist.setLicenseNumber(
                resultSet.getString("license_number")
        );
        dentist.setAvailability(
                resultSet.getString("availability")
        );

        return dentist;
    }
}
