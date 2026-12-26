
package com.dentalclinic.service;

import com.dentalclinic.model.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> getAllUsers();
    Optional<User> getUserById(int userId);
    Optional<User> getUserByUsername(String username);
    boolean registerUser(User user);
    boolean updateUser(User user);
    boolean deleteUser(int userId);
    Optional<User> login(String username, String password);
    boolean changePassword(
            int userId,
            String oldPassword,
            String newPassword
    );
    boolean resetPassword(int userId, String newPassword);
}
