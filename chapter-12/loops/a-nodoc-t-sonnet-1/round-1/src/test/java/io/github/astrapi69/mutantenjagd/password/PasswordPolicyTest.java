package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "user"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void lengthBoundary() {
        assertFalse(policy.accepts("Abcdefgh12", "x")); // 10
        assertTrue(policy.accepts("Abcdefghi12", "x")); // 11
        assertTrue(policy.accepts("Abcdefghij12", "x")); // 12
    }

    @Test
    void requiresDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "x"));
    }

    @Test
    void requiresUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", "x"));
    }

    @Test
    void requiresBoth() {
        assertFalse(policy.accepts("abcdefghijkl", "x"));
    }

    @Test
    void digitOnlyAtLastPosition() {
        assertTrue(policy.accepts("Abcdefghijk1", "x"));
    }

    @Test
    void upperCaseOnlyAtLastPosition() {
        assertTrue(policy.accepts("abcdefghij1K", "x"));
    }

    @Test
    void digitOnlyAtFirstPositionWithUpperLast() {
        assertTrue(policy.accepts("1bcdefghijkL", "x"));
    }

    @Test
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xxuserxxxx12", "user"));
    }

    @Test
    void containsCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("USERname1234", "username"));
    }

    @Test
    void containsCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("Xxuserxxxx12", "USER"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", "other"));
    }
}
