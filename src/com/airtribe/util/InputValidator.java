package com.airtribe.util;

import com.airtribe.exception.InvalidInputException;
import java.util.regex.Pattern;

public class InputValidator {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    /**
     * Validates that string is not null or empty
     */
    public static void validateNotEmpty(String input, String fieldName) throws InvalidInputException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty");
        }
    }

    /**
     * Validates email format
     */
    public static void validateEmail(String email) throws InvalidInputException {
        validateNotEmpty(email, "Email");
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new InvalidInputException("Invalid email format: " + email);
        }
    }

    /**
     * Validates that string length is within acceptable range
     */
    public static void validateLength(String input, String fieldName, int minLength, int maxLength)
            throws InvalidInputException {
        validateNotEmpty(input, fieldName);
        if (input.length() < minLength || input.length() > maxLength) {
            throw new InvalidInputException(fieldName + " must be between " + minLength +
                    " and " + maxLength + " characters");
        }
    }

    /**
     * Validates that integer is positive
     */
    public static void validatePositive(int value, String fieldName) throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number");
        }
    }

    /**
     * Validates that string matches date pattern (YYYY-MM-DD)
     */
    public static void validateDateFormat(String date) throws InvalidInputException {
        validateNotEmpty(date, "Date");
        String dateRegex = "^\\d{4}-\\d{2}-\\d{2}$";
        if (!date.matches(dateRegex)) {
            throw new InvalidInputException("Date must be in YYYY-MM-DD format");
        }
    }
}
