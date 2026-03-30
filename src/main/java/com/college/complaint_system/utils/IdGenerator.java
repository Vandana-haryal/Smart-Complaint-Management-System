package com.college.complaint_system.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class IdGenerator {
    private static int complaintCounter = 0;
    private static int userCounter = 1000;
    private IdGenerator() {}

    public static String generateComplaintId() {
        complaintCounter++;
        String date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        return String.format("CMP-%s-%04d", date, complaintCounter);
    }

    public static int generateUserId() {
        return ++userCounter;
    }
}