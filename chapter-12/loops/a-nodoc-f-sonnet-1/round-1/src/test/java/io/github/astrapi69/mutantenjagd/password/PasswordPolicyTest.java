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
        assertFalse(policy.accepts("Abcdefghi1", "user")); // 10
        assertTrue(policy.accepts("Abcdefghij1", "user")); // 11
        assertTrue(policy.accepts("Abcdefghijk1", "user")); // 12
    }

    @Test
    void shortPasswordRejectedEvenWithoutUser() {
        assertFalse(policy.accepts("A1", null));
        assertFalse(policy.accepts("", null));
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
    void requiresBothNeitherPresent() {
        assertFalse(policy.accepts("abcdefghijkl", "user"));
    }

    @Test
    void digitAndUpperCaseAtEndAreFound() {
        assertTrue(policy.accepts("abcdefghij1A", "user"));
        assertTrue(policy.accepts("1Abcdefghijk", "user"));
        assertTrue(policy.accepts("abcdefghijA1", "user"));
    }

    @Test
    void digitOnlyAtEndUpperOnlyAtStart() {
        assertTrue(policy.accepts("Zbcdefghijk9", "user"));
    }

    @Test
    void nullUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Test
    void emptyUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xxuser12345Y", "user"));
    }

    @Test
    void userNameCheckIsCaseInsensitive() {
        assertFalse(policy.accepts("XxUSER12345y", "user"));
        assertFalse(policy.accepts("Xxuser12345Y", "USER"));
        assertFalse(policy.accepts("XxUsEr12345y", "uSeR"));
    }

    @Test
    void userNameNotContainedIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }
}
