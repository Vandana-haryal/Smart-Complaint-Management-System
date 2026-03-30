package com.college.complaint_system.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    @Value("${admin.email}")
    private String adminEmail;

    private void send(String to, String subject, String body) {
        try {
            SimpleMailMessage msg = new SimpleMailMessage();
            msg.setFrom(fromEmail);
            msg.setTo(to);
            msg.setSubject(subject);
            msg.setText(body);
            mailSender.send(msg);
        } catch (Exception e) {
            System.err.println("Email failed to " + to + ": " + e.getMessage());
        }
    }

    public void notifyComplaintFiled(String studentEmail, String studentName,
                                     String complaintId, String title) {
        send(studentEmail,
            "✔ Complaint Received — " + complaintId,
            "Hi " + studentName + ",\n\n" +
            "Your complaint has been registered.\n\n" +
            "Tracking ID : " + complaintId + "\n" +
            "Title       : " + title + "\n\n" +
            "You will be emailed when an admin responds.\n\n— Smart Complaint System"
        );
    }

    public void alertAdminNewComplaint(String complaintId, String title,
                                       String studentName, String studentEmail) {
        send(adminEmail,
            "🔔 New Complaint — " + complaintId,
            "New complaint filed.\n\n" +
            "ID      : " + complaintId + "\n" +
            "Title   : " + title + "\n" +
            "By      : " + studentName + " (" + studentEmail + ")\n\n" +
            "Log in to the Admin Dashboard to respond."
        );
    }

    public void notifyStatusUpdate(String studentEmail, String studentName,
                                   String complaintId, String newStatus, String remarks) {
        send(studentEmail,
            "📋 Complaint Update — " + complaintId,
            "Hi " + studentName + ",\n\n" +
            "Your complaint status has changed.\n\n" +
            "Tracking ID : " + complaintId + "\n" +
            "New Status  : " + newStatus + "\n" +
            "Admin Note  : " + remarks + "\n\n— Smart Complaint System"
        );
    }

    public void sendWelcomeEmail(String toEmail, String name) {
        send(toEmail,
            "Welcome to Smart Complaint System!",
            "Hi " + name + ",\n\n" +
            "Your account has been created successfully.\n" +
            "You can now log in and file complaints.\n\n— Smart Complaint System"
        );
    }
}