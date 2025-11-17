package com.bankingsystem.util;

import java.util.Random;

public class AccountNumberGenerator {

    private static final Random random = new Random();

    // Generates an account number using name initials + random 4-digit number
    public static String generate(String fullName) {

        if (fullName == null || fullName.trim().isEmpty()) {
            return "XX" + (1000 + random.nextInt(9000)); // fallback
        }

        fullName = fullName.trim();
        String[] parts = fullName.split("\\s+");

        String initials = "";

        if (parts.length == 1) {
            // Single word name: use first 2 letters
            String p = parts[0];
            if (p.length() >= 2) {
                initials = ("" + p.charAt(0) + p.charAt(1)).toUpperCase();
            } else {
                initials = ("" + p.charAt(0) + 'X').toUpperCase();
            }
        } else {
            // Multi-word name: use first letter of first + last name
            char first = parts[0].charAt(0);
            char last = parts[parts.length - 1].charAt(0);
            initials = ("" + first + last).toUpperCase();
        }

        int number = 1000 + random.nextInt(9000); // 4-digit random number (1000–9999)

        return initials + number;
    }
}

