package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    @Test
    void acceptsAPasswordWithTwelveCharactersDigitAndUpperCase() {
        assertTrue(passwordPolicy.accepts("Secret12345A", "alice"));
    }

    @ParameterizedTest(name = "password \"{0}\" with a digit and upper case is still too short")
    @ValueSource(strings = {"", "A1", "Abcdefghij1"})
    void rejectsPasswordsShorterThanTwelveCharacters(String password) {
        assertFalse(passwordPolicy.accepts(password, "alice"));
    }

    @Test
    void acceptsTwelveCharacterBoundary() {
        assertTrue(passwordPolicy.accepts("abcdefghijA1", "alice"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordPolicy.accepts("Secretpassword", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(passwordPolicy.accepts("secret12345a", "alice"));
    }

    @Test
    void acceptsAnyPasswordWhenUserNameIsNull() {
        assertTrue(passwordPolicy.accepts("Secret12345A", null));
    }

    @Test
    void acceptsAnyPasswordWhenUserNameIsEmpty() {
        assertTrue(passwordPolicy.accepts("Secret12345A", ""));
    }

    @ParameterizedTest(name = "password containing user name {0} is rejected")
    @CsvSource({
        "alice,xAlicex99Pass",
        "ALICE,xalicex99Pass",
        "Alice,Pass99ALICE!!"
    })
    void rejectsPasswordContainingTheUserNameIgnoringCase(String userName, String password) {
        assertFalse(passwordPolicy.accepts(password, userName));
    }

    @Test
    void acceptsPasswordThatDoesNotContainTheUserName() {
        assertTrue(passwordPolicy.accepts("Secret12345A", "bob"));
    }
}
