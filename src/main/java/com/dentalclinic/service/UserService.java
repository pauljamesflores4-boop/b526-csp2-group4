
package com.dentalclinic.service;

import com.dentalclinic.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    // Retrieve all users
    List<User> getAllUsers();

    // Find user by ID
    Optional<User> getUserById(int userId);

    // Find user by username
    Optional<User> getUserByUsername(String username);

    // Register a new user
    boolean registerUser(User user);

    // Update existing user
    boolean updateUser(User user);

    // Delete user
    boolean deleteUser(int userId);

    // Authenticate user login
    Optional<User> login(String username, String password);

    // Change user password
    boolean changePassword(
            int userId,
            String oldPassword,
            String newPassword
    );
}
