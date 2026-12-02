package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // Beschreibung: mindestens zwölf Zeichen, eine Ziffer, ein Großbuchstabe, ohne Benutzernamen.

    @Test
    void acceptsValidPasswordWithTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnop1234", "bob"));
    }

    /** Abweichung: Code verlangt nur 11 Zeichen, Beschreibung verlangt 12. Dieser Test bleibt rot. */
    @Test
    @Tag("spec-abweichung")
    void rejectsElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghi12", "bob"));
    }

    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefgh12", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void acceptsDigitAtEndAndUpperCaseAtStart() {
        assertTrue(policy.accepts("Aabcdefghij1", "bob"));
    }

    @Test
    void acceptsUpperCaseAtEndAndDigitAtStart() {
        assertTrue(policy.accepts("1abcdefghijK", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("XXbobXXXXX1A", "bob"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghij12", "alice"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseWhenPasswordHasUpperCase() {
        assertFalse(policy.accepts("XXBOBxxxxx12", "bob"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckIgnoresCaseWhenUserNameHasUpperCase() {
        assertFalse(policy.accepts("Xxbobxxxxx12", "BOB"));
    }

    @Test
    @Tag("ist-verhalten")
    void nullUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }
}
