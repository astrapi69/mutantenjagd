package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private static final String USER_NAME = "alice";

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithTwelveCharactersDigitAndUpperCaseLetter() {
        assertTrue(passwordPolicy.accepts("Secretpass1A", USER_NAME));
    }

    @ParameterizedTest(name = "accepts \"{0}\"")
    @ValueSource(strings = {"Abcdefghijk1", "ABCDEFGHIJK1", "Secretpass1A", "Passw0rd-Long"})
    void acceptsPasswordsAtAndAboveTheLengthBoundary(String password) {
        assertTrue(passwordPolicy.accepts(password, USER_NAME));
    }

    @ParameterizedTest(name = "rejects \"{0}\"")
    @ValueSource(strings = {
        "",
        "Ab1",
        "Abcdefghij1",
        "Abcdefghijkl",
        "abcdefghijk1",
        "ABCDEFGHIJK!"
    })
    void rejectsPasswordsThatMissALengthDigitOrUpperCaseRequirement(String password) {
        assertFalse(passwordPolicy.accepts(password, USER_NAME));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, USER_NAME));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(passwordPolicy.accepts("Alice-Secret1", USER_NAME));
    }

    @Test
    void rejectsPasswordContainingUserNameInDifferentCase() {
        assertFalse(passwordPolicy.accepts("xxALICExxSecret1", "Alice"));
    }

    @Test
    void rejectsPasswordThatEqualsUserName() {
        assertFalse(passwordPolicy.accepts("Alicealice1A", "alicealice1a"));
    }

    @Test
    void skipsUserNameCheckWhenUserNameIsNull() {
        assertTrue(passwordPolicy.accepts("Secretpass1A", null));
    }

    @Test
    void skipsUserNameCheckWhenUserNameIsEmpty() {
        assertTrue(passwordPolicy.accepts("Secretpass1A", ""));
    }

    @Test
    void acceptsPasswordWhenUserNameIsNotContained() {
        assertTrue(passwordPolicy.accepts("Secretpass1A", "bob"));
    }
}
