package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // ---- length -------------------------------------------------------

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "alice"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void tenCharactersAreRejectedEvenWithDigitAndUpperCase() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void elevenCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    void twelveCharactersAreAccepted() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    void longPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnopqrstuvwxyz0123456789", null));
    }

    // ---- digit and upper-case requirements ----------------------------

    @Test
    void digitAtEndIsDetected() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void digitInMiddleIsDetected() {
        assertTrue(policy.accepts("Abcde1ghijk", null));
    }

    @Test
    void digitAtStartIsDetected() {
        assertTrue(policy.accepts("1Abcdefghij", null));
    }

    @Test
    void missingDigitIsRejectedEvenWithUpperCase() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    void missingUpperCaseIsRejectedEvenWithDigit() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    void missingBothDigitAndUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    void upperCaseInMiddleIsDetected() {
        assertTrue(policy.accepts("abcdeFghijk1", null));
    }

    @Test
    void upperCaseAtEndIsDetected() {
        assertTrue(policy.accepts("abcdefghij1K", null));
    }

    @Test
    void symbolsDoNotCountAsDigitOrUpperCase() {
        assertFalse(policy.accepts("abcdefghij!!", null));
    }

    // ---- user name ----------------------------------------------------

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Secret12345", null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Secret12345", ""));
    }

    @Test
    void userNameNotContainedIsAccepted() {
        assertTrue(policy.accepts("Secret12345", "bob"));
    }

    @Test
    void userNameContainedIsRejected() {
        assertFalse(policy.accepts("Secret12345", "Secret"));
    }

    @Test
    void userNameContainedInLowerCasePasswordIsRejected() {
        assertFalse(policy.accepts("Alice12345xy", "alice"));
    }

    @Test
    void upperCaseUserNameIsMatchedCaseInsensitively() {
        assertFalse(policy.accepts("xalice1Xyzw", "ALICE"));
    }

    @Test
    void mixedCaseUserNameIsMatchedAgainstLowerCasePassword() {
        assertFalse(policy.accepts("xalice1Xyzw", "Alice"));
    }

    @Test
    void userNameLongerThanPasswordIsAccepted() {
        assertTrue(policy.accepts("Secret12345", "SecretSecretSecretSecret"));
    }
}
