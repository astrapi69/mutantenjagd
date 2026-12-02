package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "anna"));
    }

    @Test
    void acceptsPasswordWithExactlyMinimumLength() {
        // 11 Zeichen: Grenze der Längenprüfung
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void rejectsPasswordOneBelowMinimumLength() {
        // 10 Zeichen, sonst gültig
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijk", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1", "bob"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreAtTheEnd() {
        assertTrue(policy.accepts("abcdefghij1X", "bob"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreAtTheStart() {
        assertTrue(policy.accepts("1Xabcdefghij", "bob"));
    }

    @Test
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        // Passwort enthält "Anna", Benutzername ist "ANNA":
        // nur bei Kleinschreibung beider Seiten erkannt
        assertFalse(policy.accepts("Hallo1Anna2x", "ANNA"));
    }

    @Test
    void rejectsPasswordContainingUserNameExactly() {
        assertFalse(policy.accepts("Xanna1234567", "anna"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Hallo1Berta2x", "anna"));
    }
}
