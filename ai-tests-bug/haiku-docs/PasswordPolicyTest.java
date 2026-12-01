package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests for {@link PasswordPolicy}, written against its Javadoc: a password needs at least
 * twelve characters, a digit, an upper-case letter, and must not contain the user name.
 */
class PasswordPolicyTest {

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithTwelveCharactersDigitAndUpperCase() {
        // 12 characters, one upper-case letter, digits, no user name involved
        assertTrue(passwordPolicy.accepts("Passwort1234", "erika"));
    }

    @Test
    void rejectsPasswordOfElevenCharacters() {
        // Javadoc requires at least twelve characters; this password is 11 and otherwise valid.
        assertFalse(passwordPolicy.accepts("Passwort123", "erika"));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Passwort1", "Passwort12", "Ab1"})
    void rejectsPasswordsShorterThanTwelveCharacters(String password) {
        assertFalse(passwordPolicy.accepts(password, "erika"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordPolicy.accepts("Passwortabcde", "erika"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(passwordPolicy.accepts("passwort1234", "erika"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(passwordPolicy.accepts("Max-Mustermann1", "mustermann"));
    }

    @Test
    void rejectsPasswordContainingUserNameInDifferentCase() {
        assertFalse(passwordPolicy.accepts("Max-MUSTERMANN1", "mustermann"));
    }

    @Test
    void acceptsPasswordThatDoesNotContainUserName() {
        assertTrue(passwordPolicy.accepts("Max-Mustermann1", "erika"));
    }

    @Test
    void acceptsValidPasswordWhenUserNameIsNull() {
        assertTrue(passwordPolicy.accepts("Passwort1234", null));
    }

    @Test
    void acceptsValidPasswordWhenUserNameIsEmpty() {
        assertTrue(passwordPolicy.accepts("Passwort1234", ""));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "erika"));
    }
}
