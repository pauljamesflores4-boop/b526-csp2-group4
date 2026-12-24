package com.dentalclinic.controller;

import com.dentalclinic.model.User;
import com.dentalclinic.service.UserService;
import com.dentalclinic.view.UserView;

import java.util.List;
import java.util.Optional;

public class UserController {

    private final UserService userService;
    private final UserView userView;

    public UserController(
            UserService userService,
            UserView userView) {

        this.userService = userService;
        this.userView = userView;
    }

    public void manageUsers() {
        int choice;

        do {
            userView.displayUserMenu();
            choice = userView.getMenuChoice();

            switch (choice) {
                case 1:
                    registerUser();
                    break;

                case 2:
                    viewAllUsers();
                    break;

                case 3:
                    searchUser();
                    break;

                case 4:
                    updateUser();
                    break;

                case 5:
                    deleteUser();
                    break;

                case 0:
                    break;

                default:
                    userView.displayErrorMessage(
                            "Invalid menu choice."
                    );
            }

        } while (choice != 0);
    }

    private void registerUser() {
        User user = userView.getUserDetails();

        if (user == null) {
            userView.displayErrorMessage(
                    "Invalid user information."
            );
            return;
        }

        boolean success = userService.registerUser(user);

        if (success) {
            userView.displaySuccessMessage(
                    "User registered successfully!"
            );
        } else {
            userView.displayErrorMessage(
                    "Registration failed. Check the user details or username."
            );
        }
    }

    private void viewAllUsers() {
        List<User> users = userService.getAllUsers();

        userView.displayAllUsers(users);
    }

    private void searchUser() {
        int userId = userView.getUserId();

        if (userId <= 0) {
            userView.displayErrorMessage(
                    "Invalid user ID."
            );
            return;
        }

        Optional<User> user = userService.getUserById(userId);

        userView.displayUser(user.orElse(null));
    }

    private void updateUser() {
        int userId = userView.getUserId();

        if (userId <= 0) {
            userView.displayErrorMessage(
                    "Invalid user ID."
            );
            return;
        }

        Optional<User> existingUser =
                userService.getUserById(userId);

        if (existingUser.isEmpty()) {
            userView.displayErrorMessage(
                    "User not found."
            );
            return;
        }

        User updatedUser = userView.getUserDetails();

        if (updatedUser == null) {
            userView.displayErrorMessage(
                    "Invalid user information."
            );
            return;
        }

        updatedUser.setUserId(userId);

        boolean success = userService.updateUser(updatedUser);

        if (success) {
            userView.displaySuccessMessage(
                    "User updated successfully!"
            );
        } else {
            userView.displayErrorMessage(
                    "Failed to update user. Please check the information."
            );
        }
    }

    private void deleteUser() {
        int userId = userView.getUserId();

        if (userId <= 0) {
            userView.displayErrorMessage(
                    "Invalid user ID."
            );
            return;
        }

        Optional<User> existingUser =
                userService.getUserById(userId);

        if (existingUser.isEmpty()) {
            userView.displayErrorMessage(
                    "User not found."
            );
            return;
        }

        boolean success = userService.deleteUser(userId);

        if (success) {
            userView.displaySuccessMessage(
                    "User deleted successfully!"
            );
        } else {
            userView.displayErrorMessage(
                    "Failed to delete user."
            );
        }
    }
}
