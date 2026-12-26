
package com.dentalclinic.service;

import com.dentalclinic.model.User;
import com.dentalclinic.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;
import java.util.Optional;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> getUserById(int userId) {

        if (userId <= 0) {
            return Optional.empty();
        }

        return userRepository.findById(userId);
    }

    @Override
    public Optional<User> getUserByUsername(String username) {

        if (username == null || username.isBlank()) {
            return Optional.empty();
        }

        return userRepository.findByUsername(username.trim());
    }

    @Override
    public boolean registerUser(User user) {

        if (user == null) {
            return false;
        }

        if (user.getFullName() == null ||
                user.getFullName().isBlank()) {
            return false;
        }

        if (user.getUsername() == null ||
                user.getUsername().isBlank()) {
            return false;
        }

        if (user.getPassword() == null ||
                user.getPassword().isBlank()) {
            return false;
        }

        if (user.getEmail() == null ||
                user.getEmail().isBlank()) {
            return false;
        }

        if (!isValidEmail(user.getEmail())) {
            return false;
        }

        if (!isValidRole(user.getRole())) {
            return false;
        }

        if (!isValidStatus(user.getStatus())) {
            return false;
        }

        if (userRepository.findByUsername(
                user.getUsername().trim()).isPresent()) {
            return false;
        }

        String hashedPassword = BCrypt.hashpw(
                user.getPassword(),
                BCrypt.gensalt(12)
        );

        user.setFullName(user.getFullName().trim());
        user.setUsername(user.getUsername().trim());
        user.setEmail(user.getEmail().trim());
        user.setPassword(hashedPassword);

        return userRepository.save(user);
    }

    @Override
    public boolean updateUser(User user) {

        if (user == null || user.getUserId() <= 0) {
            return false;
        }

        if (user.getFullName() == null ||
                user.getFullName().isBlank()) {
            return false;
        }

        if (user.getUsername() == null ||
                user.getUsername().isBlank()) {
            return false;
        }

        if (user.getEmail() == null ||
                user.getEmail().isBlank()) {
            return false;
        }

        if (!isValidEmail(user.getEmail()) ||
                !isValidRole(user.getRole()) ||
                !isValidStatus(user.getStatus())) {
            return false;
        }

        Optional<User> existingUser =
                userRepository.findById(user.getUserId());

        if (existingUser.isEmpty()) {
            return false;
        }

        Optional<User> usernameOwner =
                userRepository.findByUsername(user.getUsername().trim());

        if (usernameOwner.isPresent() &&
                usernameOwner.get().getUserId() != user.getUserId()) {
            return false;
        }

        user.setPassword(existingUser.get().getPassword());
        user.setFullName(user.getFullName().trim());
        user.setUsername(user.getUsername().trim());
        user.setEmail(user.getEmail().trim());

        return userRepository.update(user);
    }

    @Override
    public boolean deleteUser(int userId) {
        if (userId <= 0) {
            return false;
        }

        if (userRepository.findById(userId).isEmpty()) {
            return false;
        }

        return userRepository.delete(userId);
    }


    @Override
    public Optional<User> login(String username, String password) {

        if (username == null || username.isBlank() ||
                password == null || password.isBlank()) {
            return Optional.empty();
        }

        Optional<User> userOptional =
                userRepository.findByUsername(username.trim());

        if (userOptional.isEmpty()) {
            return Optional.empty();
        }

        User user = userOptional.get();

        if (!"Active".equalsIgnoreCase(user.getStatus())) {
            return Optional.empty();
        }

        String storedPassword = user.getPassword();

        if (storedPassword == null || storedPassword.isBlank()) {
            return Optional.empty();
        }

        try {

            // Check whether the stored password is BCrypt
            if (storedPassword.startsWith("$2a$") ||
                    storedPassword.startsWith("$2b$") ||
                    storedPassword.startsWith("$2y$")) {

                if (BCrypt.checkpw(password, storedPassword)) {
                    return Optional.of(user);
                }

                return Optional.empty();
            }

            // Legacy plain-text password migration
            if (java.security.MessageDigest.isEqual(
                    password.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                    storedPassword.getBytes(java.nio.charset.StandardCharsets.UTF_8))) {

                String hashedPassword = BCrypt.hashpw(
                        password,
                        BCrypt.gensalt(12)
                );

                user.setPassword(hashedPassword);

                // Save the migrated BCrypt password
                if (userRepository.update(user)) {
                    return Optional.of(user);
                }
            }

        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }

        return Optional.empty();
    }


    @Override
    public boolean changePassword(
            int userId,
            String oldPassword,
            String newPassword) {

        if (userId <= 0 ||
                oldPassword == null ||
                oldPassword.isBlank() ||
                newPassword == null ||
                newPassword.isBlank()) {
            return false;
        }

        if (newPassword.length() < 8) {
            return false;
        }

        Optional<User> userOptional =
                userRepository.findById(userId);

        if (userOptional.isEmpty()) {
            return false;
        }

        User user = userOptional.get();

        try {
            if (!BCrypt.checkpw(oldPassword, user.getPassword())) {
                return false;
            }
        } catch (IllegalArgumentException e) {
            return false;
        }

        String newHashedPassword = BCrypt.hashpw(
                newPassword,
                BCrypt.gensalt(12)
        );

        user.setPassword(newHashedPassword);

        return userRepository.update(user);
    }

    @Override
    public boolean resetPassword(int userId, String newPassword) {

        if (userId <= 0 ||
                newPassword == null ||
                newPassword.isBlank() ||
                newPassword.length() < 8) {
            return false;
        }

        Optional<User> userOptional =
                userRepository.findById(userId);

        if (userOptional.isEmpty()) {
            return false;
        }

        User user = userOptional.get();

        // Restrict this reset to the Dentist test account.
        if (!"dentist01".equals(user.getUsername()) ||
                !"Dentist".equals(user.getRole())) {
            return false;
        }

        String hashedPassword = BCrypt.hashpw(
                newPassword,
                BCrypt.gensalt(12)
        );

        return userRepository.updatePassword(
                userId,
                hashedPassword
        );
    }

    private boolean isValidEmail(String email) {

        return email != null &&
                email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                );
    }

    private boolean isValidRole(String role) {

        return "Admin".equals(role) ||
                "Dentist".equals(role) ||
                "Receptionist".equals(role);
    }

    private boolean isValidStatus(String status) {

        return "Active".equals(status) ||
                "Inactive".equals(status);
    }
}
