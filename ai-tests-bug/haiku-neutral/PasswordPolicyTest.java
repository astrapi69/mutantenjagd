package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private static final String VALID_PASSWORD = "Secret-Pass1";

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    @Test
    @DisplayName("accepts a twelve character password with a digit and an upper-case letter")
    void acceptsTwelveCharacterPasswordWithDigitAndUpperCase() {
        assertTrue(passwordPolicy.accepts(VALID_PASSWORD, "alice"));
    }

    @Test
    @DisplayName("rejects an eleven character password, the documented minimum is twelve")
    void rejectsElevenCharacterPassword() {
        assertFalse(passwordPolicy.accepts("Secret-Pas1", "alice"));
    }

    @Test
    @DisplayName("accepts a password exactly at the twelve character minimum with a digit and an upper-case letter")
    void acceptsPasswordAtExactlyTwelveCharacters() {
        assertTrue(passwordPolicy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    @DisplayName("rejects a null password")
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "alice"));
    }

    @ParameterizedTest(name = "rejects too short password \"{0}\"")
    @ValueSource(strings = {"", "A1", "Short-Pa1"})
    @DisplayName("rejects passwords shorter than the minimum length")
    void rejectsTooShortPassword(String password) {
        assertFalse(passwordPolicy.accepts(password, "alice"));
    }

    @Test
    @DisplayName("rejects a long enough password without a digit")
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordPolicy.accepts("Secret-Passs", "alice"));
    }

    @Test
    @DisplayName("rejects a long enough password without an upper-case letter")
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(passwordPolicy.accepts("secret-pass1", "alice"));
    }

    @Test
    @DisplayName("rejects a password containing the user name in any letter case")
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(passwordPolicy.accepts(VALID_PASSWORD, "PASS"));
        assertFalse(passwordPolicy.accepts(VALID_PASSWORD, "secret"));
    }

    @Test
    @DisplayName("rejects a password that equals the user name")
    void rejectsPasswordEqualToUserName() {
        assertFalse(passwordPolicy.accepts(VALID_PASSWORD, VALID_PASSWORD));
    }

    @Test
    @DisplayName("accepts a password that does not contain the user name")
    void acceptsPasswordNotContainingUserName() {
        assertTrue(passwordPolicy.accepts(VALID_PASSWORD, "alice"));
    }

    @ParameterizedTest(name = "accepts when user name is {0}")
    @NullAndEmptySource
    @DisplayName("a null or empty user name does not reject an otherwise valid password")
    void acceptsValidPasswordWithoutUserName(String userName) {
        assertTrue(passwordPolicy.accepts(VALID_PASSWORD, userName));
    }
}
