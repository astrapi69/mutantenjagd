package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Zu PasswordPolicy gibt es keine Beschreibung (kein Javadoc, keine Dokumentation
 * im Projekt). Alle Erwartungen in dieser Klasse sind deshalb aus dem Code
 * abgelesen und jeder Test ist mit {@code @Tag("ist-verhalten")} markiert.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithTenCharacters() {
        // 10 Zeichen, Ziffer und Großbuchstabe vorhanden
        assertFalse(policy.accepts("Abcdefghi1", "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWithElevenCharacters() {
        // 11 Zeichen, genau an der Grenze
        assertTrue(policy.accepts("Abcdefghij1", "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsDigitAndUpperCaseOnlyAtLastPositions() {
        // Ziffer und Großbuchstabe stehen erst ganz am Ende
        assertTrue(policy.accepts("bcdefghijkA1", "anna"));
        assertTrue(policy.accepts("bcdefghijk1A", "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsDigitAndUpperCaseOnlyAtFirstPositions() {
        assertTrue(policy.accepts("1Abcdefghijk", "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("xxannaxxXX1", "anna"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("xxANNAxxxX1", "anna"));
        assertFalse(policy.accepts("xxannaxxxX1", "AnNa"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghij1", "zorro"));
    }
}
