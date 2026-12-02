package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // ---- Länge (Grenzwert 11) ----

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "bob"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void shortPasswordIsRejectedEvenWithValidComposition() {
        assertFalse(policy.accepts("Ab1", null));
    }

    @Test
    void tenCharactersIsRejectedBoundary() {
        // 10 Zeichen, sonst gültig
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void elevenCharactersIsAcceptedBoundary() {
        // genau 11 Zeichen, sonst gültig
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void longerPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    // ---- Ziffer (digit) ----

    @Test
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void digitAtFirstPositionIsAccepted() {
        assertTrue(policy.accepts("1Abcdefghij", null));
    }

    @Test
    void digitAtLastPositionIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void digitInMiddleIsAccepted() {
        assertTrue(policy.accepts("Abcde1fghij", null));
    }

    // ---- Großbuchstabe (upperCase) ----

    @Test
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    void passwordWithOnlyUpperCaseAndNoDigitIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJK", null));
    }

    @Test
    void passwordWithoutDigitAndUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    void upperCaseAtFirstPositionIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void upperCaseAtLastPositionIsAccepted() {
        assertTrue(policy.accepts("abcdefghijK1", null));
    }

    @Test
    void upperCaseInMiddleIsAccepted() {
        assertTrue(policy.accepts("abcdeFghij1", null));
    }

    // ---- Benutzername (userName) ----

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void userNameNotContainedIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void userNameLongerThanPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "someveryveryverylongusername"));
    }

    @Test
    void userNameContainedIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1", "cdef"));
    }

    @Test
    void userNameAtStartIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1", "Abcde"));
    }

    @Test
    void userNameAtEndIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1", "ghij1"));
    }

    @Test
    void userNameEqualToPasswordIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1", "Abcdefghij1"));
    }

    @Test
    void userNameCheckIsCaseInsensitiveForUpperCaseUserName() {
        assertFalse(policy.accepts("Abcdefghij1", "CDEF"));
    }

    @Test
    void userNameCheckIsCaseInsensitiveForUpperCasePassword() {
        assertFalse(policy.accepts("ABCDEFGHIJ1", "cdefghij"));
    }
}
