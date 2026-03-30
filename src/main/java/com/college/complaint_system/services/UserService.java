package com.college.complaint_system.services;

import com.college.complaint_system.models.User;
import com.college.complaint_system.utils.AuthException;
import com.college.complaint_system.utils.IdGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired private PasswordEncoder passwordEncoder;

    @Value("${admin.email}")
    private String adminEmail;

    private final List<User> users = new ArrayList<>();

    // Default admin is created when service starts
    public UserService() {}

    // Called after @Value is injected
    @jakarta.annotation.PostConstruct
    public void init() {
        users.add(new User(
            IdGenerator.generateUserId(),
            "System Administrator",
            adminEmail,
            passwordEncoder.encode("Admin@1234"),
            "ADMIN"
        ));
        System.out.println("✔ Default admin: " + adminEmail + " / Admin@1234");
    }

    public User registerUser(String name, String email, String plainPassword) throws AuthException {
        if (name == null || name.isBlank())
            throw new AuthException("Name cannot be empty.");
        if (email == null || !email.contains("@"))
            throw new AuthException("Enter a valid email address.");
        if (plainPassword == null || plainPassword.length() < 6)
            throw new AuthException("Password must be at least 6 characters.");

        String norm = email.trim().toLowerCase();
        for (User u : users)
            if (u.getEmail().equals(norm))
                throw new AuthException("An account with this email already exists.");

        User user = new User(
            IdGenerator.generateUserId(),
            name.trim(),
            norm,
            passwordEncoder.encode(plainPassword),
            "USER"
        );
        users.add(user);
        return user;
    }

    public User login(String email, String plainPassword) throws AuthException {
        if (email == null || plainPassword == null)
            throw new AuthException("Email and password are required.");

        String norm = email.trim().toLowerCase();
        for (User u : users) {
            if (u.getEmail().equals(norm)) {
                if (!passwordEncoder.matches(plainPassword, u.getPassword()))
                    throw new AuthException("Incorrect password.");
                return u;
            }
        }
        throw new AuthException("No account found for: " + email);
    }

    public List<User> getAllUsers() { return new ArrayList<>(users); }

    public long getStudentCount() {
        return users.stream().filter(u -> !u.isAdmin()).count();
    }

    public long getTotalUserCount() { return users.size(); }
}