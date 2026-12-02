package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    // --- Mindestlänge (Standard 12) ---

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", "user"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(defaultPolicy.accepts("Abcdefghi12", "user"));
    }

    @Test
    void smallerConfiguredMinimumDoesNotLowerDefault() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertFalse(policy.accepts("Abcdefghi12", "user"));
        assertTrue(policy.accepts("Abcdefghij12", "user"));
    }

    @Test
    void configuredMinimumOfTwelveBehavesLikeDefault() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertFalse(policy.accepts("Abcdefghi12", "user"));
        assertTrue(policy.accepts("Abcdefghij12", "user"));
    }

    // --- Konfigurierte längere Mindestlänge ---

    @Test
    void largerConfiguredMinimumIsEnforced() {
        PasswordPolicy policy = new PasswordPolicy(15);
        assertFalse(policy.accepts("Abcdefghijkl12", "user"));   // 14
        assertTrue(policy.accepts("Abcdefghijklm12", "user"));   // 15
    }

    @Test
    void configuredMinimumOfThirteenIsEnforced() {
        PasswordPolicy policy = new PasswordPolicy(13);
        assertFalse(policy.accepts("Abcdefghij12", "user"));     // 12
        assertTrue(policy.accepts("Abcdefghijk12", "user"));     // 13
    }

    // --- null ---

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, "user"));
    }

    // --- Ziffer und Großbuchstabe ---

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy.accepts("Abcdefghijklmn", "user"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghij1234", "user"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijklmn", "user"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtEnd() {
        assertTrue(defaultPolicy.accepts("abcdefghijk1Z", "user"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtStart() {
        assertTrue(defaultPolicy.accepts("Z1abcdefghijk", "user"));
    }

    // --- Benutzername ---

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("Xx9aliceSecret", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("Xx9ALICEsecret", "Alice"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(defaultPolicy.accepts("Xx9bobbySecret", "alice"));
    }
}
