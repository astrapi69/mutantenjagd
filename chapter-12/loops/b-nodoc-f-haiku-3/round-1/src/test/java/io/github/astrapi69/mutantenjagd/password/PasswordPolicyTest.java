package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/*
 * Hinweis: Zu PasswordPolicy existiert keine Beschreibung im Projekt (keine Javadoc,
 * keine Spezifikation, keine README). Alle Erwartungen in dieser Klasse sind daher
 * aus dem Code abgeleitet und sind deshalb mit @Tag("ist-verhalten") markiert.
 */
class PasswordPolicyTest {

    /** 11 Zeichen, enthält eine Ziffer und einen Großbuchstaben. */
    private static final String VALID = "Abcdefghij1";

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "alice"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithLength10IsRejectedEvenWithDigitAndUpperCase() {
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithLength11IsAcceptedAtMinimum() {
        assertTrue(policy.accepts(VALID, "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void longerPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop12345", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void digitAsFirstCharacterIsDetected() {
        assertTrue(policy.accepts("1Abcdefghij", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void digitAsLastCharacterIsDetected() {
        assertTrue(policy.accepts("abcdefghijA1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void upperCaseAsLastCharacterIsDetected() {
        assertTrue(policy.accepts("abcdefghij1B", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void nullUserNameDoesNotAffectValidPassword() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyUserNameDoesNotAffectValidPassword() {
        assertTrue(policy.accepts(VALID, ""));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts(VALID, "cdef"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseOfUserName() {
        assertFalse(policy.accepts(VALID, "ABCDEF"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseOfPassword() {
        assertFalse(policy.accepts("ABCDEFGHIJ1", "abcdef"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameEqualToPasswordIsRejected() {
        assertFalse(policy.accepts(VALID, VALID));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameNotContainedInPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, "carol"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameLongerThanPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID, "Abcdefghij1XYZ"));
    }
}
