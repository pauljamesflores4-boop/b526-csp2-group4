
package com.dentalclinic.repository;

import com.dentalclinic.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {

    // Retrieve all users
    List<User> findAll();

    // Retrieve a user by ID
    Optional<User> findById(int userId);

    // Find a user by username
    Optional<User> findByUsername(String username);

    // Save a new user
    boolean save(User user);

    // Update an existing user
    boolean update(User user);

    // Delete a user
    boolean delete(int userId);
}
