package com.school.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordUtil {

    private static final int SALT_LENGTH = 16;

    /**
     * Hash password with salt using SHA-256
     */
    public static String hashPassword(String password) throws NoSuchAlgorithmException {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[SALT_LENGTH];
        random.nextBytes(salt);

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt);
        byte[] hashedBytes = md.digest(password.getBytes());

        // Combine salt and hash
        byte[] combined = new byte[salt.length + hashedBytes.length];
        System.arraycopy(salt, 0, combined, 0, salt.length);
        System.arraycopy(hashedBytes, 0, combined, salt.length, hashedBytes.length);

        return Base64.getEncoder().encodeToString(combined);
    }

    /**
     * Verify password against hash
     */
    public static boolean verifyPassword(String password, String hash) throws NoSuchAlgorithmException {
        byte[] combined = Base64.getDecoder().decode(hash);
        byte[] salt = new byte[SALT_LENGTH];
        byte[] hashedBytes = new byte[combined.length - SALT_LENGTH];

        System.arraycopy(combined, 0, salt, 0, SALT_LENGTH);
        System.arraycopy(combined, SALT_LENGTH, hashedBytes, 0, hashedBytes.length);

        MessageDigest md = MessageDigest.getInstance("SHA-256");
        md.update(salt);
        byte[] newHash = md.digest(password.getBytes());

        return MessageDigest.isEqual(hashedBytes, newHash);
    }
}