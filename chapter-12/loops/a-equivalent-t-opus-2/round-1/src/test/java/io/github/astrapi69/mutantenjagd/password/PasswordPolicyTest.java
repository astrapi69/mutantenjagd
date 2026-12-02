package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    // --- Mindestlänge (Zeile 20) ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1x", "bob"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(defaultPolicy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, "bob"));
    }

    // --- konfiguriertes Minimum (Zeile 17/18) ---

    @Test
    void smallerConfiguredMinimumDoesNotLowerTheDefaultOfTwelve() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
        assertTrue(policy.accepts("Abcdefghij1x", "bob"));
    }

    @Test
    void largerConfiguredMinimumRaisesTheRequiredLength() {
        PasswordPolicy policy = new PasswordPolicy(20);
        assertFalse(policy.accepts("Abcdefghij1xyzuvwrs", "bob"));   // 19 Zeichen
        assertTrue(policy.accepts("Abcdefghij1xyzuvwrst", "bob"));   // 20 Zeichen
    }

    @Test
    void configuredMinimumOfThirteenIsApplied() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertFalse(policy.accepts("Abcdefghij1x", "bob"));          // 12 Zeichen
        assertTrue(policy.accepts("Abcdefghij1xy", "bob"));          // 13 Zeichen
    }

    @Test
    void configuredMinimumOfTwelveBehavesLikeDefault() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
        assertTrue(policy.accepts("Abcdefghij1x", "bob"));
    }

    // --- Ziffer und Großbuchstabe (Zeilen 25-34) ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(defaultPolicy.accepts("abcdefghij1x", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCaseLetter() {
        assertFalse(defaultPolicy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void findsDigitAndUpperCaseLetterAtTheEnd() {
        assertTrue(defaultPolicy.accepts("abcdefghijA1", "bob"));
    }

    @Test
    void findsDigitAndUpperCaseLetterAtTheStart() {
        assertTrue(defaultPolicy.accepts("1Abcdefghijk", "bob"));
    }

    // --- Benutzername (Zeile 37/38) ---

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1x", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1x", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("xxbobxxxxA1x", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("xxBOBxxxxA1x", "bOb"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(defaultPolicy.accepts("Abcdefghij1x", "alice"));
    }
}
