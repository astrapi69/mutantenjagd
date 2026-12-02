package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // Gültiges Basispasswort: 11 Zeichen, mindestens eine Ziffer, mindestens ein Großbuchstabe.
    private static final String VALID = "Abcdefghij1";

    // ---- Null- und Längenprüfung ----

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void passwordOfLength10IsRejectedEvenIfOtherwiseValid() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void passwordOfLength11IsAcceptedWhenOtherwiseValid() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void longValidPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijk12", null));
    }

    // ---- Ziffern- und Großbuchstabenprüfung ----

    @Test
    void passwordWithoutDigitIsRejected() {
        // Enthält Großbuchstaben, aber keine Ziffer.
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void passwordWithOnlyUppercaseLettersAndNoDigitIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", null));
    }

    @Test
    void passwordWithoutUppercaseIsRejected() {
        // Enthält Ziffer, aber keinen Großbuchstaben.
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    void passwordWithoutAnyDigitOrUppercaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void passwordWithOnlyDigitsIsRejected() {
        assertFalse(policy.accepts("12345678901", null));
    }

    @Test
    void lowercaseLettersAreNotRequired() {
        assertTrue(policy.accepts("ABCDEFGHIJ1", null));
    }

    // ---- Benutzername-Prüfung ----

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    void userNameNotContainedInPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, "alice"));
    }

    @Test
    void userNameContainedInPasswordIsRejected() {
        assertFalse(policy.accepts(VALID, "bcdefg"));
    }

    @Test
    void userNameContainedAtEndIsRejected() {
        assertFalse(policy.accepts(VALID, "1"));
    }

    @Test
    void userNameContainmentIsCaseInsensitiveForUserName() {
        assertFalse(policy.accepts(VALID, "ABCDEF"));
    }

    @Test
    void userNameContainmentIsCaseInsensitiveForPassword() {
        assertFalse(policy.accepts("ABCDEFGHIJ1", "abcdef"));
    }

    @Test
    void userNameEqualToWholePasswordIsRejected() {
        assertFalse(policy.accepts(VALID, VALID));
    }
}
