package com.example.workerapp;

import android.util.Patterns;

public class ValidationUtils {

    /**
     * Checks if a field is empty.
     */
    public static boolean isEmpty(String text) {
        return text == null || text.trim().isEmpty();
    }

    /**
     * Checks for a valid email format.
     */
    public static boolean isValidEmail(String email) {
        return !isEmpty(email) && Patterns.EMAIL_ADDRESS.matcher(email).matches();
    }

    /**
     * Checks for a valid 10-digit mobile number.
     */
    public static boolean isValidMobile(String mobile) {
        return !isEmpty(mobile) && mobile.length() == 10 && mobile.matches("\\d+");
    }

    /**
     * Checks if password meets minimum length.
     */
    public static boolean isValidPassword(String password) {
        return !isEmpty(password) && password.length() >= 6;
    }

    /**
     * Checks if age is within a reasonable range (18-100).
     */
    public static boolean isValidAge(String ageStr) {
        try {
            int age = Integer.parseInt(ageStr);
            return age >= 18 && age <= 100;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
