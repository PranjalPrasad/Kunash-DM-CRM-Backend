package com.DM.CRM.util;


import com.DM.CRM.exception.ValidationException;

/**
 * Password rules from the security settings screen: at least 10 characters with upper case,
 * lower case and a digit. The server checks again, it never trusts the browser.
 */
public final class PasswordPolicy {

    public static final int MIN_LENGTH = 10;

    private PasswordPolicy() {
    }

    public static void validate(String password) {
        if (password == null || password.length() < MIN_LENGTH) {
            throw new ValidationException("Password must be at least " + MIN_LENGTH + " characters");
        }
        boolean upper = false;
        boolean lower = false;
        boolean digit = false;
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            if (Character.isUpperCase(ch)) {
                upper = true;
            } else if (Character.isLowerCase(ch)) {
                lower = true;
            } else if (Character.isDigit(ch)) {
                digit = true;
            }
        }
        if (!(upper && lower && digit)) {
            throw new ValidationException("Password must contain an upper case letter, a lower case letter and a digit");
        }
    }
}
