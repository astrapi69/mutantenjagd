package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsValidPasswordWithoutUserName() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    void acceptsValidPasswordWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }

    @Test
    void acceptsValidPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefgh12", null));
    }

    /*
     * ACHTUNG: Laut Javadoc sind mindestens zwoelf Zeichen verlangt, der Code
     * prueft aber "length() < 11" und akzeptiert damit bereits elf Zeichen.
     * Dieser Test haelt das aktuelle Verhalten fest (und toetet den
     * Grenzwert-Mutanten). Wird der Code auf "< 12" korrigiert, muss dieser
     * Test auf assertFalse umgestellt und ein Test mit genau zwoelf Zeichen
     * als Grenzfall verwendet werden.
     */
    @Test
    void acceptsPasswordWithElevenCharacters_currentBehaviourDeviatesFromJavadoc() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij12", null));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalice123456", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("XALICE123456", "Alice"));
    }
}
