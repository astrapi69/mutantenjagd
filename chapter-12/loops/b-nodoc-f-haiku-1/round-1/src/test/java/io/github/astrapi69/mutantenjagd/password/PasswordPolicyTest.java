package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Hinweis: Im Projekt existiert keine Beschreibung der Klasse {@link PasswordPolicy}
 * (weder README noch Javadoc). Alle Erwartungen dieser Tests sind deshalb aus dem
 * Code abgelesen und sind mit {@code ist-verhalten} markiert.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // Passwort mit 11 Zeichen, Großbuchstabe und Ziffer
    private static final String VALID = "Abcdefghij12";

    @Test
    @Tag("ist-verhalten")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @Tag("ist-verhalten")
    void nullPasswordIsRejectedEvenWithUserName() {
        assertFalse(policy.accepts(null, "mallory"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithTenCharactersIsRejected() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithElevenCharactersIsAccepted() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void longValidPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithOnlyLowerCaseLettersIsRejected() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithOnlyDigitsIsRejected() {
        assertFalse(policy.accepts("12345678901", null));
    }

    @Test
    @Tag("ist-verhalten")
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameContainedInPasswordIsRejected() {
        assertFalse(policy.accepts(VALID, "fghij"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameContainedInPasswordIsRejectedIgnoringCase() {
        assertFalse(policy.accepts(VALID, "ABCDEF"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameConsistingOfDigitsContainedInPasswordIsRejected() {
        assertFalse(policy.accepts(VALID, "12"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameEqualToPasswordIsRejected() {
        assertFalse(policy.accepts(VALID, VALID));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameNotContainedInPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, "mallory"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameLongerThanPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, "Abcdefghij12xyz"));
    }

    @Test
    @Tag("ist-verhalten")
    void invalidPasswordIsRejectedWithUserName() {
        assertFalse(policy.accepts("abcdefghijk", "mallory"));
    }
}
