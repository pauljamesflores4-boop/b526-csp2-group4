
package com.dentalclinic.service;

import com.dentalclinic.model.User;
import com.dentalclinic.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;
import java.util.Optional;

public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // Constructor
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // 1. GET ALL USERS
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // 2. GET USER BY ID
    @Override
    public Optional<User> getUserById(int userId) {

        if (userId <= 0) {
            return Optional.empty();
        }

        return userRepository.findById(userId);
    }

    // 3. GET USER BY USERNAME
    @Override
    public Optional<User> getUserByUsername(String username) {

        if (username == null || username.isBlank()) {
            return Optional.empty();
        }

        return userRepository.findByUsername(username.trim());
    }

    // 4. REGISTER USER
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

        // Hash password before saving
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

    // 5. UPDATE USER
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

        // Check whether the user exists
        Optional<User> existingUser =
                userRepository.findById(user.getUserId());

        if (existingUser.isEmpty()) {
            return false;
        }

        // Prevent duplicate usernames
        Optional<User> usernameOwner =
                userRepository.findByUsername(user.getUsername().trim());

        if (usernameOwner.isPresent() &&
                usernameOwner.get().getUserId() != user.getUserId()) {
            return false;
        }

        // Preserve the existing hashed password
        user.setPassword(existingUser.get().getPassword());

        user.setFullName(user.getFullName().trim());
        user.setUsername(user.getUsername().trim());
        user.setEmail(user.getEmail().trim());

        return userRepository.update(user);
    }

    // 6. DELETE USER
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

    // 7. LOGIN
    @Override
    public Optional<User> login(
            String username,
            String password) {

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

        // Only active accounts can log in
        if (!"Active".equals(user.getStatus())) {
            return Optional.empty();
        }

        // Verify hashed password
        try {
            if (BCrypt.checkpw(password, user.getPassword())) {
                return Optional.of(user);
            }
        } catch (IllegalArgumentException e) {
            // Reject passwords that are not stored as valid BCrypt hashes
            return Optional.empty();
        }

        return Optional.empty();
    }

    // 8. CHANGE PASSWORD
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

        // Verify old password
        try {
            if (!BCrypt.checkpw(oldPassword, user.getPassword())) {
                return false;
            }
        } catch (IllegalArgumentException e) {
            return false;
        }

        // Hash new password
        String newHashedPassword = BCrypt.hashpw(
                newPassword,
                BCrypt.gensalt(12)
        );

        user.setPassword(newHashedPassword);

        return userRepository.update(user);
    }

    // 9. EMAIL VALIDATION
    private boolean isValidEmail(String email) {

        return email != null &&
                email.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                );
    }

    // 10. ROLE VALIDATION
    private boolean isValidRole(String role) {

        return "Admin".equals(role) ||
                "Dentist".equals(role) ||
                "Receptionist".equals(role);
    }

    // 11. STATUS VALIDATION
    private boolean isValidStatus(String status) {

        return "Active".equals(status) ||
                "Inactive".equals(status);
    }
}
