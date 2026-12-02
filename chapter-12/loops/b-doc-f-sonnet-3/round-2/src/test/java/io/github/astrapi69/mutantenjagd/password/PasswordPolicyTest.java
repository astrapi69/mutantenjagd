package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- aus der Beschreibung abgeleitet ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghij1k", "bob"));
    }

    @Test
    void acceptsLongPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", "bob"));
    }

    // Beschreibung: mindestens zwoelf Zeichen. Der Code prueft < 11 und nimmt
    // daher 11 Zeichen an -> dieser Test bleibt rot (Abweichung Code/Beschreibung).
    @Tag("bekannte-abweichung")
    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1k", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void rejectsShortPassword() {
        assertFalse(policy.accepts("Ab1", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void acceptsDigitAsLastCharacter() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void acceptsUpperCaseAsLastCharacter() {
        assertTrue(policy.accepts("abcdefghij1K", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Abcbobefgh12", "bob"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    // --- nur aus dem Code abgelesen (Beschreibung schweigt) ---

    @Tag("ist-verhalten")
    @Test
    void userNameMatchIgnoresCaseWhenPasswordIsUpperCase() {
        assertFalse(policy.accepts("Xx1USERabcdef", "user"));
    }

    @Tag("ist-verhalten")
    @Test
    void userNameMatchIgnoresCaseWhenUserNameIsUpperCase() {
        assertFalse(policy.accepts("Xx1userabcdef", "USER"));
    }

    @Tag("ist-verhalten")
    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Tag("ist-verhalten")
    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }
}
