package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Für PasswordPolicy existiert keine Beschreibung (kein Javadoc, keine Spezifikation).
 * Alle Erwartungen in dieser Klasse sind daher aus dem Code abgelesen und mit
 * {@code @Tag("ist-verhalten")} gekennzeichnet.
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
        // 10 Zeichen, enthält Ziffer und Großbuchstaben
        assertFalse(policy.accepts("Abcdefghi1", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWithElevenCharacters() {
        // 11 Zeichen, enthält Ziffer und Großbuchstaben
        assertTrue(policy.accepts("Abcdefghij1", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsWhenDigitAndUpperCaseAreOnlyAtTheEnd() {
        assertTrue(policy.accepts("abcdefghiZ1", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsWhenDigitAndUpperCaseAreOnlyAtTheStart() {
        assertTrue(policy.accepts("1Zabcdefghi", "alice"));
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
        assertFalse(policy.accepts("xxaliceXX12", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("xxALICExx12", "aLiCe"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Secret12345", "bob"));
    }
}
