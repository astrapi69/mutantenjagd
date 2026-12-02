package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Laenge ---------------------------------------------------------

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "max"));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefgh12", "max"));
    }

    /**
     * ACHTUNG: Haelt das IST-Verhalten fest, nicht die Spezifikation.
     * Das Javadoc verlangt mindestens zwoelf Zeichen, der Code prueft
     * {@code length() < 11} und akzeptiert damit schon elf Zeichen.
     * Wird der Code auf zwoelf korrigiert, muss dieser Test auf
     * assertFalse umgestellt und ein Test fuer genau zwoelf Zeichen
     * als Grenzfall ergaenzt werden.
     */
    @Test
    void currentlyAcceptsPasswordWithElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghi12", "max"));
    }

    @Test
    void acceptsPasswordWithTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghij12", "max"));
    }

    // --- Ziffer und Grossbuchstabe --------------------------------------

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "max"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij12", "max"));
    }

    @Test
    void acceptsDigitAndUpperCaseLetterAtLastPositions() {
        assertTrue(policy.accepts("abcdefghij1Z", "max"));
        assertTrue(policy.accepts("abcdefghijZ1", "max"));
    }

    // --- Benutzername ---------------------------------------------------

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("xxmaxPower12", "max"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("MaxPower1234", "max"));
        assertFalse(policy.accepts("maxPower1234", "MAX"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("MaxPower1234", "moritz"));
    }
}
