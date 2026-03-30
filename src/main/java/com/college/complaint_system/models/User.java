package com.college.complaint_system.models;

public class User {
    private final long id;
    private final String name;
    private final String email;
    private final String password; // BCrypt hash
    private final String role;

    public User(long id, String name, String email, String password, String role) {
        this.id       = id;
        this.name     = name;
        this.email    = email.trim().toLowerCase();
        this.password = password;
        this.role     = role;
    }

    public boolean isAdmin() { return "ADMIN".equalsIgnoreCase(role); }

    public long   getId()       { return id; }
    public String getName()     { return name; }
    public String getEmail()    { return email; }
    public String getPassword() { return password; }
    public String getRole()     { return role; }
}