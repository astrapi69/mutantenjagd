package io.github.astrapi69.mutantenjagd.password;

public class PasswordPolicy {

    static final int MIN_LENGTH = 12;

    public boolean accepts(String password, String userName) {
        if (password == null || password.length() < MIN_LENGTH) {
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
