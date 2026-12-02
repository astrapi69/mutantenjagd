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
        assertFalse(policy.accepts("Abcdefgh12", "bob")); // 10
        assertTrue(policy.accepts("Abcdefghi12", "bob")); // 11
        assertTrue(policy.accepts("Abcdefghij12", "bob")); // 12
        assertFalse(policy.accepts("", "bob"));
    }

    @Test
    void requiresDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void requiresUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", "bob"));
    }

    @Test
    void requiresNeither() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitOnlyAtEndAndUpperOnlyAtStart() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void upperOnlyAtEndAndDigitOnlyAtStart() {
        assertTrue(policy.accepts("1bcdefghijkZ", "bob"));
    }

    @Test
    void digitAtEndOnlyWithoutUpper() {
        assertFalse(policy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void upperAtEndOnlyWithoutDigit() {
        assertFalse(policy.accepts("abcdefghijkZ", "bob"));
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
        assertFalse(policy.accepts("Xbobabcdef12", "bob"));
    }

    @Test
    void userNameMatchIsCaseInsensitiveForPassword() {
        assertFalse(policy.accepts("XyzSecret123", "xyz"));
    }

    @Test
    void userNameMatchIsCaseInsensitiveForUserName() {
        assertFalse(policy.accepts("XyzSecret123", "XYZ"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", "bob"));
    }
}
