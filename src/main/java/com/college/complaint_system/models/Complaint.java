package com.college.complaint_system.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Complaint {

    public enum Status { PENDING, IN_PROGRESS, RESOLVED, REJECTED }
    public enum Category { INFRASTRUCTURE, ACADEMIC, HOSTEL, ADMINISTRATION, OTHER }

    private static final DateTimeFormatter HUMAN_FORMAT =
            DateTimeFormatter.ofPattern("MMM dd, yyyy 'at' hh:mm a");

    private final String id;
    private final int userId;
    private final String userName;
    private final String userEmail;
    private final String title;
    private final String description;
    private final Category category;
    private final LocalDateTime registeredAt;
    private Status status;
    private String adminRemarks;

    public Complaint(String id, int userId, String userName, String userEmail,
                     String title, String description, Category category) {
        this.id = Objects.requireNonNull(id);
        this.userId = userId;
        this.userName = Objects.requireNonNull(userName);
        this.userEmail = userEmail;
        this.title = (title == null || title.trim().isEmpty()) ? "Untitled" : title;
        this.description = description;
        this.category = (category == null) ? Category.OTHER : category;
        this.status = Status.PENDING;
        this.registeredAt = LocalDateTime.now();
        this.adminRemarks = "Waiting for admin review...";
    }

    public void updateProgress(Status newStatus, String remarks) {
        this.status = newStatus;
        this.adminRemarks = (remarks == null || remarks.trim().isEmpty())
                ? "Status updated to " + newStatus : remarks;
    }

    // --- Getters ---
    public String getId() { return id; }
    public int getUserId() { return userId; }
    public String getUserName() { return userName; }
    public String getUserEmail() { return userEmail; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public Status getStatus() { return status; }
    public String getAdminRemarks() { return adminRemarks; }
    public String getRegisteredAt() { return registeredAt.format(HUMAN_FORMAT); }
}