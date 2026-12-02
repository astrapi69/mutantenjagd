package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Für PasswordPolicy gibt es keine Beschreibung (kein Javadoc, keine Doku im Projekt).
 * Alle Erwartungen hier sind deshalb aus dem Code abgelesen und mit "ist-verhalten" markiert.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWithExactlyElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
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
    void acceptsDigitAndUpperCaseAtLastPositions() {
        assertTrue(policy.accepts("abcdefghij1Z", "bob"));
        assertTrue(policy.accepts("abcdefghijZ1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsDigitAndUpperCaseAtFirstPositions() {
        assertTrue(policy.accepts("1Zabcdefghij", "bob"));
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
        assertFalse(policy.accepts("xxalicexx1A", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("xxALICExx1b", "alice"));
        assertFalse(policy.accepts("xxalicexx1B", "ALICE"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("xxalicxx1Ab", "alice"));
    }
}
