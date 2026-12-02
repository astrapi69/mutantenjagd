package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        // 12 characters: boundary of the minimum length
        assertTrue(policy.accepts("Abcdefghij1x", "alice"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghij1", "alice"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "alice"));
    }

    @Test
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Correct7HorseBattery", "alice"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreLastCharacters() {
        assertTrue(policy.accepts("abcdefghijkl9Z", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklm", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1m", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijklm", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalice12345678", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("XALICE12345678", "Alice"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xbob1234567890", "alice"));
    }

    @Test
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Xbob1234567890", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Xbob1234567890", ""));
    }
}
