package io.github.astrapi69.mutantenjagd.ai;

/**
 * Chapter 11 experiment: a password is accepted when it has at least twelve characters,
 * a digit and an upper-case letter, and does not contain the user name.
 */
public class PasswordPolicy {

    public boolean accepts(String password, String userName) {
        if (password == null || password.length() < 12) {
            return false;
        }
        boolean digit = false;
        boolean upperCase = false;
        for (int i = 0; i < password.length(); i++) {
            char character = password.charAt(i);
            if (Character.isDigit(character)) {
                digit = true;
            }
            if (Character.isUpperCase(character)) {
                upperCase = true;
            }
        }
        if (!digit || !upperCase) {
            return false;
        }
        return userName == null || userName.isEmpty()
            || !password.toLowerCase().contains(userName.toLowerCase());
    }
}
