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
    void tooShortPasswordIsRejected() {
        assertFalse(policy.accepts("Abcdefgh1x", "bob")); // 10 characters
    }

    // NOTE: Javadoc says "at least twelve", but the implementation checks < 11,
    // so 11 characters are currently accepted. This test pins the actual behavior.
    @Test
    void passwordOfElevenCharactersIsAcceptedByCurrentImplementation() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void longValidPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijk1", "bob"));
    }

    @Test
    void passwordWithNeitherDigitNorUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void digitAtLastPositionAndUpperCaseAtFirstPositionAreFound() {
        assertTrue(policy.accepts("Zbcdefghijk9", "bob"));
    }

    @Test
    void upperCaseAtLastPositionAndDigitAtFirstPositionAreFound() {
        assertTrue(policy.accepts("1bcdefghijkZ", "bob"));
    }

    @Test
    void nullUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void emptyUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xbobabcdefg1", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("XBOBabcdefg1", "bob"));
    }

    @Test
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("Xbobabcdefg1", "BOB"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}
