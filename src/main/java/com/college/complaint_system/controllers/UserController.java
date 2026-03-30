package com.college.complaint_system.controllers;

import com.college.complaint_system.models.Complaint;
import com.college.complaint_system.models.Complaint.Category;
import com.college.complaint_system.services.ComplaintService;
import com.college.complaint_system.services.EmailService;
import com.college.complaint_system.utils.ComplaintNotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired private ComplaintService complaintService;
    @Autowired private EmailService emailService;

    @PostMapping
    public ResponseEntity<?> fileComplaint(@RequestBody Map<String, String> body) {
        try {
            int userId     = Integer.parseInt(body.get("userId"));
            String name    = body.get("userName");
            String email   = body.get("userEmail");
            String title   = body.get("title");
            String desc    = body.get("description");
            Category cat   = Category.valueOf(body.getOrDefault("category", "OTHER"));

            Complaint c = complaintService.registerComplaint(userId, name, email, title, desc, cat);

            // Trigger emails
            emailService.notifyComplaintFiled(email, name, c.getId(), c.getTitle());
            emailService.alertAdminNewComplaint(c.getId(), c.getTitle(), name, email);

            return ResponseEntity.ok(Map.of(
                "id",       c.getId(),
                "title",    c.getTitle(),
                "status",   c.getStatus().toString(),
                "category", c.getCategory().toString(),
                "message",  "Complaint filed! Confirmation sent to your email."
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/my/{userId}")
    public ResponseEntity<List<Complaint>> getMyComplaints(@PathVariable int userId) {
        return ResponseEntity.ok(complaintService.getComplaintsByUser(userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> trackById(@PathVariable String id,
                                        @RequestParam int userId) {
        try {
            Complaint c = complaintService.findById(id);
            if (c.getUserId() != userId)
                return ResponseEntity.status(403).body(Map.of("error", "Access denied."));
            return ResponseEntity.ok(c);
        } catch (ComplaintNotFound e) {
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }
}