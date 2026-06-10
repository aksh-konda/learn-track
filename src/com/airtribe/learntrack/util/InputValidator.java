package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {
    public static void isNotEmpty(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException("Input cannot be empty or null.");
        }
    }

    public static int parseInteger(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Input must be a valid integer.", e);
        }
    }

    public static boolean isValidEmail(String email) {
        // Email is optional - return true if empty/null
        if (email == null || email.trim().isEmpty()) {
            return true;
        }
        // If email is provided, validate format
        return email.contains("@") && email.contains(".");
    }

    public static boolean isInRange(int value, int min, int max) {
        return value >= min && value <= max;
    }
}
