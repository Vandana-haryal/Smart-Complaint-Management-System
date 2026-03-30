package com.college.complaint_system.controllers;

import com.college.complaint_system.models.User;
import com.college.complaint_system.services.EmailService;
import com.college.complaint_system.services.UserService;
import com.college.complaint_system.utils.AuthException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired private UserService  userService;
    @Autowired private EmailService emailService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        try {
            User user = userService.login(body.get("email"), body.get("password"));
            return ResponseEntity.ok(Map.of(
                "userId",  user.getId(),
                "name",    user.getName(),
                "email",   user.getEmail(),
                "role",    user.getRole(),
                "isAdmin", user.isAdmin()
            ));
        } catch (AuthException e) {
            return ResponseEntity.status(401).body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        try {
            User user = userService.registerUser(
                body.get("name"),
                body.get("email"),
                body.get("password")
            );
            emailService.sendWelcomeEmail(user.getEmail(), user.getName());
            return ResponseEntity.ok(Map.of(
                "userId",  user.getId(),
                "name",    user.getName(),
                "email",   user.getEmail(),
                "role",    user.getRole(),
                "message", "Account created!"
            ));
        } catch (AuthException e) {
            return ResponseEntity.status(400).body(Map.of("error", e.getMessage()));
        }
    }
}