package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tests für {@link PasswordPolicy}.
 *
 * <p>Im Projekt existiert keine Beschreibung der Klasse (weder Javadoc noch Dokumentation).
 * Alle Erwartungen sind daher aus dem Code abgelesen und mit {@code @Tag("ist-verhalten")}
 * markiert.
 */
class PasswordPolicyTest {

    /** 11 Zeichen, eine Ziffer, ein Großbuchstabe. */
    private static final String VALID = "Abcdefghij1";

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithTenCharactersIsRejected() {
        // 10 Zeichen, sonst gültig: Ziffer und Großbuchstabe vorhanden
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithElevenCharactersIsAccepted() {
        assertTrue(policy.accepts(VALID, null));
    }

    @Test
    @Tag("ist-verhalten")
    void longValidPasswordIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutDigitIsRejected() {
        // 12 Zeichen, nur Buchstaben, Großbuchstabe vorhanden
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutUpperCaseIsRejected() {
        // 11 Zeichen, Ziffer vorhanden, kein Großbuchstabe
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordOnlyDigitsIsRejected() {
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
    void userNameNotContainedIsAccepted() {
        assertTrue(policy.accepts(VALID, "xyz"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameContainedInPasswordIsRejected() {
        assertFalse(policy.accepts(VALID, "bcd"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameEqualToPasswordIsRejected() {
        assertFalse(policy.accepts(VALID, VALID));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameContainedAtEndIsRejected() {
        assertFalse(policy.accepts(VALID, "ij1"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseOfUserName() {
        // "ABCDEFGHIJ" passt nach Kleinschreibung in das Passwort
        assertFalse(policy.accepts(VALID, "ABCDEFGHIJ"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseOfPassword() {
        // Passwort ist komplett groß (Ziffer und Großbuchstaben), Benutzername klein
        assertFalse(policy.accepts("ABCDEFGHIJ1", "abcd"));
    }
}
