package io.github.astrapi69.mutantenjagd.password;

/**
 * A password is accepted when it has at least twelve characters, or more where a longer
 * minimum is configured, a digit and an upper-case letter, and does not contain the user name.
 */
public class PasswordPolicy {

    private static final int DEFAULT_MINIMUM_LENGTH = 12;

    private final int configuredMinimum;

    public PasswordPolicy(int configuredMinimum) {
        this.configuredMinimum = configuredMinimum;
    }

    public boolean accepts(String password, String userName) {
        int minimum = Math.max(DEFAULT_MINIMUM_LENGTH, configuredMinimum);
        if (password == null || password.length() < minimum) {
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
