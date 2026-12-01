package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithExactlyTwelveCharactersDigitAndUpperCase() {
        assertTrue(policy.accepts("Abcdefghijk1", "bob"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklmn", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk123", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijklmn", "bob"));
    }

    @ParameterizedTest(name = "accepted: {0}")
    @ValueSource(strings = {
        "1abcdefghijK",   // digit first, upper case last
        "Kabcdefghij1",   // upper case first, digit last
        "abcde1Kfghij",   // both in the middle
        "ABCDEFGHIJK9"    // many upper case letters
    })
    void findsDigitAndUpperCaseAtAnyPosition(String password) {
        assertTrue(policy.accepts(password, "zed"));
    }

    @ParameterizedTest(name = "user name ''{0}'' imposes no restriction")
    @NullAndEmptySource
    void acceptsWhenUserNameIsNullOrEmpty(String userName) {
        assertTrue(policy.accepts("Abcdefghijk1", userName));
    }

    @ParameterizedTest(name = "password {0} contains user name {1}")
    @CsvSource({
        "Alice2024Secret, alice",
        "my1SecretALICE, alice",
        "my1SecretAlice, ALICE",
        "Xy9aliceAbcdef, Alice"
    })
    void rejectsPasswordContainingUserNameIgnoringCase(String password, String userName) {
        assertFalse(policy.accepts(password, userName));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Alic3Wonderland", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameEvenWhenOtherRulesHold() {
        assertTrue(policy.accepts("Secret123Word", "carol"));
        assertFalse(policy.accepts("Secret123Word", "word"));
    }
}
