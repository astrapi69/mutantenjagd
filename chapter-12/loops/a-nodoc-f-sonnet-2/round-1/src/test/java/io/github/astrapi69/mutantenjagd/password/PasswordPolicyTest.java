package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "bob"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void lengthBoundary() {
        assertFalse(policy.accepts("Abcdefghi1", "bob")); // 10
        assertTrue(policy.accepts("Abcdefghij1", "bob")); // 11
        assertTrue(policy.accepts("Abcdefghijk1", "bob")); // 12
    }

    @Test
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void missingUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void missingBothIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitAndUpperCaseAtEnd() {
        assertTrue(policy.accepts("abcdefghij1A", "bob"));
        assertTrue(policy.accepts("1abcdefghijA", "bob"));
    }

    @Test
    void nullOrEmptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xxbobxxxxx1", "bob"));
    }

    @Test
    void userNameCheckIgnoresCase() {
        assertFalse(policy.accepts("Abcdefgh1xx", "ABCDEFGH"));
        assertFalse(policy.accepts("Xxxxxxxxx1BOB", "bob"));
        assertFalse(policy.accepts("Xxxxxxxxx1bob", "BOB"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "alice"));
    }
}
