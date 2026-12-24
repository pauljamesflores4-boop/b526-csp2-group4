package com.dentalclinic.controller;

import com.dentalclinic.model.User;
import com.dentalclinic.service.UserService;
import com.dentalclinic.view.LoginView;

import java.util.Optional;

public class LoginController {
    private final UserService userService;
    private final LoginView loginView;

    public LoginController(
            UserService userService,
            LoginView loginView) {
        this.userService = userService;
        this.loginView = loginView;
    }

    public Optional<User> login() {
        loginView.displayLoginHeader();
        String username = loginView.promptUsername();
        String password = loginView.promptPassword();
        Optional<User> authenticatedUser =
                userService.login(username, password);

        if (authenticatedUser.isPresent()) {
            User user = authenticatedUser.get();
            loginView.displayLoginSuccess(user);
            return Optional.of(user);
        }

        loginView.displayLoginFailed();
        return Optional.empty();
    }

    public void logout() {
        loginView.displayLogoutMessage();
    }

    public void exitApplication() {
        loginView.displayExitMessage();
    }
}
