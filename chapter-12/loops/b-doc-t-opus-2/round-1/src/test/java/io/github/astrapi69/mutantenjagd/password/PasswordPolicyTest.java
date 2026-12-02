package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Erwartungen aus der Klassenbeschreibung:
 * "A password is accepted when it has at least twelve characters,
 * a digit and an upper-case letter, and does not contain the user name."
 *
 * Tests mit @Tag("ist-verhalten") prüfen Verhalten, das die Beschreibung
 * nicht festlegt und das nur aus dem Code abgelesen wurde.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Aus der Beschreibung abgeleitet ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharactersDigitAndUpperCase() {
        String password = "Abcdefghij1k"; // 12 Zeichen
        assertTrue(policy.accepts(password, "raptis"));
    }

    @Test
    void acceptsLongerPasswordMeetingAllRules() {
        assertTrue(policy.accepts("Sommerwiese2026xyz", "raptis"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        // Beschreibung: mindestens zwölf Zeichen -> elf Zeichen sind zu kurz.
        String password = "Abcdefghi1k"; // 11 Zeichen
        assertFalse(policy.accepts(password, "raptis"));
    }

    @Test
    void rejectsVeryShortPassword() {
        assertFalse(policy.accepts("Ab1", "raptis"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklmn", "raptis"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij12mn", "raptis"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijklmn", "raptis"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreAtTheEnd() {
        assertTrue(policy.accepts("abcdefghijkl9Z", "raptis"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xyraptis2026Q", "raptis"));
    }

    @Test
    void rejectsPasswordEqualToUserNameMeetingOtherRules() {
        assertFalse(policy.accepts("Raptis2026abc", "Raptis2026abc"));
    }

    // --- Nur aus dem Code abgelesen (Beschreibung schweigt) ---

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "raptis"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij1k", null));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij1k", ""));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordContainingUserNameInDifferentCase() {
        assertFalse(policy.accepts("XyRAPTIS2026q", "Raptis"));
    }
}
