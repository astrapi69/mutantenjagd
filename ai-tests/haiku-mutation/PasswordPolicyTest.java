package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    private static String passwordOfLength(int length) {
        return "Ab1" + "x".repeat(length - 3);
    }

    @Test
    void acceptsTwelveCharactersWithDigitAndUpperCaseWithoutUserName() {
        assertTrue(passwordPolicy.accepts("abcdefghijA1", null));
    }

    @ParameterizedTest
    @ValueSource(ints = {12, 13, 64})
    void acceptsPasswordsOfTwelveOrMoreCharacters(int length) {
        assertTrue(passwordPolicy.accepts(passwordOfLength(length), null));
    }

    @ParameterizedTest
    @ValueSource(ints = {3, 11})
    void rejectsPasswordsShorterThanTwelveCharactersEvenWithDigitAndUpperCase(int length) {
        assertFalse(passwordPolicy.accepts(passwordOfLength(length), null));
    }

    @Test
    void rejectsElevenCharacterPasswordWithDigitAndUpperCase() {
        assertFalse(passwordPolicy.accepts("abcdefghiA1", null));
    }

    @Test
    void rejectsNullAndEmptyPassword() {
        assertFalse(passwordPolicy.accepts(null, "john"));
        assertFalse(passwordPolicy.accepts("", null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcdefghijA0", "abcdefghijA9", "1Abcdefghijk"})
    void acceptsDigitsZeroNineAndAnywhereInThePassword(String password) {
        assertTrue(passwordPolicy.accepts(password, null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcdefghijA/", "abcdefghijA:"})
    void rejectsCharactersJustOutsideTheDigitRange(String password) {
        assertFalse(passwordPolicy.accepts(password, null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcdefghij1A", "abcdefghij1Z", "Abcdefghijk1"})
    void acceptsUpperCaseAOrZAnywhereInThePassword(String password) {
        assertTrue(passwordPolicy.accepts(password, null));
    }

    @ParameterizedTest
    @ValueSource(strings = {"abcdefghij1@", "abcdefghij1[", "abcdefghij1a", "abcdefghij1`", "abcdefghij1{"})
    void rejectsCharactersJustOutsideTheUpperCaseRange(String password) {
        assertFalse(passwordPolicy.accepts(password, null));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(passwordPolicy.accepts("abcdefghijk1", null));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordPolicy.accepts("ABCDEFGHIJKL", null));
    }

    @Test
    void acceptsNullUserName() {
        assertTrue(passwordPolicy.accepts("Mallory1234A", null));
    }

    @Test
    void acceptsEmptyUserNameInsteadOfRejectingEveryPassword() {
        assertTrue(passwordPolicy.accepts("Mallory1234A", ""));
    }

    @ParameterizedTest
    @ValueSource(strings = {"mallory", "Mallory", "MALLORY", "allo", "ory1234a", "Mallory1234A"})
    void rejectsPasswordContainingUserNameIgnoringCase(String userName) {
        assertFalse(passwordPolicy.accepts("Mallory1234A", userName));
    }

    @ParameterizedTest
    @ValueSource(strings = {"bob", "mallorys", "mallory2"})
    void acceptsPasswordNotContainingUserName(String userName) {
        assertTrue(passwordPolicy.accepts("Mallory1234A", userName));
    }

    @Test
    void rejectsUpperCaseUserNameFoundInLowerCasePassword() {
        assertFalse(passwordPolicy.accepts("mallory1234Aa", "MALLORY"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseRegardlessOfUserName() {
        assertFalse(passwordPolicy.accepts("mallory1234a", "bob"));
    }
}
