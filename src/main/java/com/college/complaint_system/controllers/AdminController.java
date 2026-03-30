package com.college.complaint_system.controllers;

import com.college.complaint_system.models.Complaint;
import com.college.complaint_system.models.Complaint.Status;
import com.college.complaint_system.services.ComplaintService;
import com.college.complaint_system.services.EmailService;
import com.college.complaint_system.services.UserService;
import com.college.complaint_system.utils.ComplaintNotFound;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired private ComplaintService complaintService;
    @Autowired private UserService userService;
    @Autowired private EmailService emailService;

    @GetMapping("/complaints")
    public ResponseEntity<List<Complaint>> getAll() {
        return ResponseEntity.ok(complaintService.getAllComplaints());
    }

    @GetMapping("/complaints/filter")
    public ResponseEntity<List<Complaint>> filterByStatus(@RequestParam String status) {
        try {
            Status s = Status.valueOf(status.toUpperCase());
            return ResponseEntity.ok(complaintService.filterByStatus(s));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/complaints/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable String id,
                                           @RequestBody Map<String, String> body) {
        try {
            Status newStatus = Status.valueOf(body.get("status").toUpperCase());
            String remarks   = body.get("remarks");

            complaintService.updateStatus(id, newStatus, remarks);
            Complaint c = complaintService.findById(id);

            // Email the student about the update
            emailService.notifyStatusUpdate(
                c.getUserEmail(), c.getUserName(), id, newStatus.toString(), remarks
            );

            return ResponseEntity.ok(Map.of("message", "Status updated for " + id));
        } catch (ComplaintNotFound e) {
            return ResponseEntity.status(404).body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/complaints/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        boolean removed = complaintService.deleteComplaint(id);
        if (removed) return ResponseEntity.ok(Map.of("message", "Deleted: " + id));
        return ResponseEntity.status(404).body(Map.of("error", "ID not found."));
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        return ResponseEntity.ok(Map.of(
            "total",      complaintService.getTotalCount(),
            "pending",    complaintService.countByStatus(Status.PENDING),
            "inProgress", complaintService.countByStatus(Status.IN_PROGRESS),
            "resolved",   complaintService.countByStatus(Status.RESOLVED),
            "rejected",   complaintService.countByStatus(Status.REJECTED),
            "totalUsers", userService.getTotalUserCount(),
            "students",   userService.getStudentCount()
        ));
    }
}