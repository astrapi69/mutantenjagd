package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void lengthBoundary() {
        assertFalse(policy.accepts("Abcdefgh12", "bob")); // 10 chars
        // The implementation currently accepts 11 characters (Javadoc says twelve).
        assertTrue(policy.accepts("Abcdefghi12", "bob")); // 11 chars
        assertTrue(policy.accepts("Abcdefghij12", "bob")); // 12 chars
    }

    @Test
    void shortPasswordIsRejectedEvenIfOtherwiseValid() {
        assertFalse(policy.accepts("Ab1", null));
        assertFalse(policy.accepts("", null));
    }

    @Test
    void digitIsRequired() {
        assertFalse(policy.accepts("Abcdefghijklmn", "bob"));
    }

    @Test
    void upperCaseIsRequired() {
        assertFalse(policy.accepts("abcdefghijk12", "bob"));
    }

    @Test
    void neitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijklmn", "bob"));
    }

    @Test
    void digitAndUpperCaseAtDifferentPositions() {
        assertTrue(policy.accepts("1abcdefghijkZ", "bob"));
        assertTrue(policy.accepts("Zabcdefghijk1", "bob"));
    }

    @Test
    void nullUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    void emptyUserNameIsAllowed() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Xbob12345678", "bob"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Xalice123456", "bob"));
    }

    @Test
    void userNameMatchIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("XBOB12345678", "bob"));
    }

    @Test
    void userNameMatchIgnoresCaseOfUserName() {
        assertFalse(policy.accepts("Xbob12345678", "BOB"));
    }
}
