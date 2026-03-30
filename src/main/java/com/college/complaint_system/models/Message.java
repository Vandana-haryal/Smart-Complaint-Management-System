package com.college.complaint_system.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Message {
    private static int counter = 0;

    private final int id;
    private final String complaintId;
    private final String senderName;
    private final String senderRole; // "USER" or "ADMIN"
    private final String content;
    private final String sentAt;

    public Message(String complaintId, String senderName, String senderRole, String content) {
        this.id = ++counter;
        this.complaintId = complaintId;
        this.senderName = senderName;
        this.senderRole = senderRole;
        this.content = content;
        this.sentAt = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("MMM dd, hh:mm a"));
    }

    public int getId() { return id; }
    public String getComplaintId() { return complaintId; }
    public String getSenderName() { return senderName; }
    public String getSenderRole() { return senderRole; }
    public String getContent() { return content; }
    public String getSentAt() { return sentAt; }
}