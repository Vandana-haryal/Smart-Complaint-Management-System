package com.college.complaint_system.controllers;

import com.college.complaint_system.models.Message;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/inbox")
@CrossOrigin(origins = "*")
public class InboxController {

    private final List<Message> messages = new ArrayList<>();

    @PostMapping("/send")
    public ResponseEntity<?> sendMessage(@RequestBody Map<String, String> body) {
        Message m = new Message(
            body.get("complaintId"),
            body.get("senderName"),
            body.get("senderRole"),
            body.get("content")
        );
        messages.add(m);
        return ResponseEntity.ok(Map.of("message", "Message sent!", "id", m.getId()));
    }

    @GetMapping("/{complaintId}")
    public ResponseEntity<List<Message>> getThread(@PathVariable String complaintId) {
        List<Message> thread = messages.stream()
            .filter(m -> m.getComplaintId().equalsIgnoreCase(complaintId))
            .collect(Collectors.toList());
        return ResponseEntity.ok(thread);
    }
}