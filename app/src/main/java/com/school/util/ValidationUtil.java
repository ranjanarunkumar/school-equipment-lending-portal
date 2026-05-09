package com.school.util;

import org.apache.commons.lang3.StringUtils;

public class ValidationUtil {

    private static final int MIN_USERNAME_LENGTH = 3;
    private static final int MAX_USERNAME_LENGTH = 50;
    private static final int MIN_PASSWORD_LENGTH = 6;
    private static final int MAX_PASSWORD_LENGTH = 100;
    private static final int MIN_NAME_LENGTH = 2;
    private static final int MAX_NAME_LENGTH = 255;
    private static final int MAX_DESCRIPTION_LENGTH = 1000;

    /**
     * Validate username
     */
    public static void validateUsername(String username) throws IllegalArgumentException {
        if (StringUtils.isBlank(username)) {
            throw new IllegalArgumentException("Username cannot be empty");
        }
        if (username.length() < MIN_USERNAME_LENGTH || username.length() > MAX_USERNAME_LENGTH) {
            throw new IllegalArgumentException("Username must be between 3 and 50 characters");
        }
        if (!username.matches("^[a-zA-Z0-9_-]+$")) {
            throw new IllegalArgumentException("Username can only contain letters, numbers, underscore and hyphen");
        }
    }

    /**
     * Validate password
     */
    public static void validatePassword(String password) throws IllegalArgumentException {
        if (StringUtils.isBlank(password)) {
            throw new IllegalArgumentException("Password cannot be empty");
        }
        if (password.length() < MIN_PASSWORD_LENGTH || password.length() > MAX_PASSWORD_LENGTH) {
            throw new IllegalArgumentException("Password must be between 6 and 100 characters");
        }
    }

    /**
     * Validate email
     */
    public static void validateEmail(String email) throws IllegalArgumentException {
        if (StringUtils.isNotBlank(email)) {
            String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
            if (!email.matches(emailRegex)) {
                throw new IllegalArgumentException("Invalid email format");
            }
        }
    }

    /**
     * Validate equipment name
     */
    public static void validateEquipmentName(String name) throws IllegalArgumentException {
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException("Equipment name cannot be empty");
        }
        if (name.length() < MIN_NAME_LENGTH || name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("Equipment name must be between 2 and 255 characters");
        }
    }

    /**
     * Validate equipment category
     */
    public static void validateCategory(String category) throws IllegalArgumentException {
        if (StringUtils.isBlank(category)) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        if (category.length() < MIN_NAME_LENGTH || category.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("Category must be between 2 and 255 characters");
        }
    }

    /**
     * Validate quantity
     */
    public static void validateQuantity(Integer quantity) throws IllegalArgumentException {
        if (quantity == null || quantity < 0) {
            throw new IllegalArgumentException("Quantity must be a positive number");
        }
        if (quantity > 10000) {
            throw new IllegalArgumentException("Quantity exceeds maximum limit");
        }
    }

    /**
     * Validate equipment data
     */
    public static void validateEquipment(String name, String category, Integer quantity,
                                         Integer availableQuantity, String description) throws IllegalArgumentException {
        validateEquipmentName(name);
        validateCategory(category);
        validateQuantity(quantity);
        validateQuantity(availableQuantity);

        if (availableQuantity > quantity) {
            throw new IllegalArgumentException("Available quantity cannot exceed total quantity");
        }

        if (StringUtils.isNotBlank(description) && description.length() > MAX_DESCRIPTION_LENGTH) {
            throw new IllegalArgumentException("Description is too long (max 1000 characters)");
        }
    }
}