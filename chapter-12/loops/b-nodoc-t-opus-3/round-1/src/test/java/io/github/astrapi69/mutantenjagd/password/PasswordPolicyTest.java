package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tests fuer {@link PasswordPolicy}.
 * <p>
 * Fuer PasswordPolicy existiert keine Beschreibung (kein Javadoc, keine
 * Dokumentation im Projekt). Saemtliche Erwartungen in dieser Klasse sind
 * daher aus dem Code abgelesen und jeder Test ist mit
 * {@code @Tag("ist-verhalten")} gekennzeichnet. Sie halten das aktuelle
 * Verhalten fest, nicht ein spezifiziertes Soll-Verhalten.
 */
class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Null und Laenge -------------------------------------------------

    @Test
    @Tag("ist-verhalten")
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithTenCharacters() {
        // 10 Zeichen, Ziffer und Grossbuchstabe vorhanden
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsPasswordWithExactlyElevenCharacters() {
        // 11 Zeichen, Ziffer und Grossbuchstabe vorhanden
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "bob"));
    }

    // --- Ziffer und Grossbuchstabe ---------------------------------------

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij12", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsPasswordWithNeitherDigitNorUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsDigitAndUpperCaseLetterAtTheEnd() {
        // beide Pflichtzeichen stehen erst an den letzten Positionen
        assertTrue(policy.accepts("abcdefghijA1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void acceptsDigitAndUpperCaseLetterAtTheStart() {
        assertTrue(policy.accepts("1Abcdefghijk", "bob"));
    }

    // --- Benutzername ----------------------------------------------------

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
    void acceptsWhenPasswordDoesNotContainUserName() {
        assertTrue(policy.accepts("Xyzuvwxyz12", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsWhenPasswordContainsUserName() {
        assertFalse(policy.accepts("Abobcdefg12", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsWhenPasswordContainsUserNameInDifferentCase() {
        assertFalse(policy.accepts("XBOBxyzuvw1", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void rejectsWhenUserNameInUpperCaseIsContainedInLowerCase() {
        assertFalse(policy.accepts("Xbobxyzuvw1", "BOB"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameIsNotCheckedWhenPasswordIsTooShort() {
        // Laengenpruefung greift vor der Benutzernamenpruefung
        assertFalse(policy.accepts("Abcdefgh1", null));
    }
}
