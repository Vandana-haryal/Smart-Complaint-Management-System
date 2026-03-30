package com.college.complaint_system.utils;

public class AuthException extends Exception {
    public AuthException(String message) {
        super("Access Denied: " + message);
    }
}