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
    void validPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijk1lmn", "bob"));
    }

    @Test
    void lengthBoundary() {
        // 10 characters: rejected
        assertFalse(policy.accepts("Abcdefgh12", "bob"));
        // 11 characters: accepted by the current implementation (limit is "< 11")
        assertTrue(policy.accepts("Abcdefghi12", "bob"));
        // 12 characters: accepted
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void digitIsRequired() {
        assertFalse(policy.accepts("Abcdefghijklmn", "bob"));
    }

    @Test
    void upperCaseIsRequired() {
        assertFalse(policy.accepts("abcdefghijk1lmn", "bob"));
    }

    @Test
    void digitAndUpperCaseAtDifferentEnds() {
        assertTrue(policy.accepts("Abcdefghijklm1", "bob"));
        assertTrue(policy.accepts("1bcdefghijklmN", "bob"));
    }

    @Test
    void nullUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghijk1lmn", null));
    }

    @Test
    void emptyUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghijk1lmn", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("XXbobXXXXXXX1A", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("XXBOBXXXXXXX1A", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("XXbobXXXXXXX1A", "BOB"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("XXalXXXXXXXX1A", "bob"));
    }
}
