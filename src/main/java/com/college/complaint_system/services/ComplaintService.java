package com.college.complaint_system.services;

import com.college.complaint_system.models.Complaint;
import com.college.complaint_system.models.Complaint.Category;
import com.college.complaint_system.models.Complaint.Status;
import com.college.complaint_system.utils.ComplaintNotFound;
import com.college.complaint_system.utils.IdGenerator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ComplaintService {

    private final List<Complaint> complaints = new ArrayList<>();

    public Complaint registerComplaint(int userId, String userName, String userEmail,
                                       String title, String description, Category category) {
        String id = IdGenerator.generateComplaintId();
        Complaint c = new Complaint(id, userId, userName, userEmail, title, description, category);
        complaints.add(c);
        return c;
    }

    public Complaint findById(String id) throws ComplaintNotFound {
        for (Complaint c : complaints)
            if (c.getId().equalsIgnoreCase(id)) return c;
        throw new ComplaintNotFound(id);
    }

    public List<Complaint> getAllComplaints() { return new ArrayList<>(complaints); }

    public List<Complaint> getComplaintsByUser(int userId) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints)
            if (c.getUserId() == userId) result.add(c);
        return result;
    }

    public List<Complaint> filterByStatus(Status status) {
        List<Complaint> result = new ArrayList<>();
        for (Complaint c : complaints)
            if (c.getStatus() == status) result.add(c);
        return result;
    }

    public void updateStatus(String id, Status status, String remarks) throws ComplaintNotFound {
        findById(id).updateProgress(status, remarks);
    }

    public boolean deleteComplaint(String id) {
        return complaints.removeIf(c -> c.getId().equalsIgnoreCase(id));
    }

    public int getTotalCount() { return complaints.size(); }

    public long countByStatus(Status status) {
        return complaints.stream().filter(c -> c.getStatus() == status).count();
    }
}