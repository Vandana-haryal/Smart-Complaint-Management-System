package com.college.complaint_system.utils;

public class Validator {
    private Validator() {}

    public static boolean isNotEmpty(String value) {
        return value != null && !value.trim().isEmpty();
    }

    public static int parseIntSafe(String input) {
        if (input == null) return -1;
        try { return Integer.parseInt(input.trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    public static boolean isInRange(int value, int min, int max) {
        return value >= min && value <= max;
    }
}