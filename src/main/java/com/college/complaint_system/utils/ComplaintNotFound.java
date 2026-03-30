package com.college.complaint_system.utils;

public class ComplaintNotFound extends Exception {
    public ComplaintNotFound(String id) {
        super("No complaint found with ID: " + id);
    }
}