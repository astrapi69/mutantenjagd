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
        assertFalse(policy.accepts("Abcdefgh1x", "user")); // 10
        assertTrue(policy.accepts("Abcdefghi1x", "user")); // 11
        assertTrue(policy.accepts("Abcdefghij1x", "user")); // 12
        assertFalse(policy.accepts("", "user"));
    }

    @Test
    void requiresDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "user"));
    }

    @Test
    void requiresUpperCase() {
        assertFalse(policy.accepts("abcdefghij1k", "user"));
    }

    @Test
    void digitAndUpperCaseAtEdges() {
        assertTrue(policy.accepts("1bcdefghijK", "user"));
        assertTrue(policy.accepts("Kbcdefghij1", "user"));
        assertTrue(policy.accepts("abcdefghiK1", "user"));
    }

    @Test
    void digitOnlyAndUpperOnlyRejected() {
        assertFalse(policy.accepts("12345678901", "user"));
        assertFalse(policy.accepts("ABCDEFGHIJK", "user"));
    }

    @Test
    void nullOrEmptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1", "cdef"));
        assertFalse(policy.accepts("Abcdefghij1", "Abcdefghij1"));
    }

    @Test
    void userNameCheckIsCaseInsensitive() {
        assertFalse(policy.accepts("Abcdefghij1", "ABCDEF"));
        assertFalse(policy.accepts("ABCdefghij1", "abc"));
    }

    @Test
    void unrelatedUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "xyz"));
    }
}
