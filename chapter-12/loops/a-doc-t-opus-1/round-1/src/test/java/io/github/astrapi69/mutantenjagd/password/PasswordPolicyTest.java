package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Null und Länge ---

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "anna"));
    }

    @Test
    void rejectsNullPasswordWithoutUserName() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        // 10 Zeichen, Ziffer und Großbuchstabe vorhanden
        assertFalse(policy.accepts("Abcdefgh1x", "anna"));
    }

    @Test
    void acceptsPasswordWithElevenCharacters() {
        // ACHTUNG: Hält das IST-Verhalten fest (Prüfung "length() < 11").
        // Laut Javadoc müssten mindestens zwölf Zeichen verlangt werden,
        // ein 11-Zeichen-Passwort also abgelehnt werden. Siehe Hinweis an den Auftraggeber.
        assertTrue(policy.accepts("Abcdefgh1xy", "anna"));
    }

    @Test
    void acceptsPasswordWithTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefgh1xyz", "anna"));
    }

    // --- Ziffer und Großbuchstabe ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "anna"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", "anna"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "anna"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtTheEnd() {
        assertTrue(policy.accepts("abcdefghij1X", "anna"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtTheStart() {
        assertTrue(policy.accepts("1Xabcdefghij", "anna"));
    }

    // --- Benutzername ---

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefgh1xyz", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefgh1xyz", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xyz1annaqwert", "anna"));
    }

    @Test
    void rejectsPasswordContainingUserNameInUpperCase() {
        assertFalse(policy.accepts("Xyz1ANNAqwert", "anna"));
    }

    @Test
    void rejectsPasswordContainingUserNameWrittenInUpperCase() {
        assertFalse(policy.accepts("Xyz1annaqwert", "ANNA"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xyz1bertqwert", "anna"));
    }
}
