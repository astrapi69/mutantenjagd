package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Für PasswordPolicy gibt es keine Beschreibung (kein Javadoc, keine Dokumentation
 * im Projekt). Alle Erwartungen in dieser Klasse sind deshalb aus dem Code abgelesen
 * und jeder Test ist mit {@code @Tag("ist-verhalten")} gekennzeichnet.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithTenCharacters() {
        // 10 Zeichen, Ziffer und Großbuchstabe vorhanden
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWithExactlyElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghi12", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsDigitAndUpperCaseAtAnyPosition() {
        assertTrue(policy.accepts("abcdefghij1Z", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalice12345", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameIgnoringCaseOfPassword() {
        assertFalse(policy.accepts("XALICE12345", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameIgnoringCaseOfUserName() {
        assertFalse(policy.accepts("Xalice12345", "ALICE"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghij1", "alice"));
    }
}
