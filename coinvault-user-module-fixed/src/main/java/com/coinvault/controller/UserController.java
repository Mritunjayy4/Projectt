
package com.coinvault.controller;

import com.coinvault.entity.User;
import com.coinvault.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@Controller
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping({"/", "/login"})
    public String showLogin() {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String email,
                          @RequestParam String password,
                          Model model) {
        Optional<User> u = userService.authenticate(email, password);
        if (u.isPresent()) {
            model.addAttribute("userName", u.get().getFullName());
            model.addAttribute("userEmail", u.get().getEmail());
            return "dashboard";
        } else {
            model.addAttribute("error", "Invalid credentials");
            return "login";
        }
    }

    @PostMapping("/signup")
    public String doSignup(@RequestParam Map<String, String> params, Model model) {
        String fullName = params.getOrDefault("fullName", params.get("name"));
        String email = params.get("email");
        String password = params.get("password");
        String confirm = params.get("confirmPassword");
        if (fullName == null || email == null || password == null) {
            model.addAttribute("error", "Missing required fields");
            return "login";
        }
        if (!password.equals(confirm)) {
            model.addAttribute("error", "Passwords do not match");
            model.addAttribute("signupOpen", true);
            return "login";
        }
        try {
            userService.register(fullName, email, password);
            model.addAttribute("success", "Account created. Please log in.");
            return "login";
        } catch (IllegalArgumentException ex) {
            model.addAttribute("error", ex.getMessage());
            model.addAttribute("signupOpen", true);
            return "login";
        }
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String email, Model model) {
        boolean exists = userService.initiatePasswordReset(email);
        if (exists) {
            // In real app: send email. Here we show message.
            model.addAttribute("success", "Password reset link has been (simulated) sent to " + email);
        } else {
            model.addAttribute("error", "No user found with that email");
        }
        return "login";
    }
}
