package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    @Test
    void acceptsValidPassword() {
        assertTrue(passwordPolicy.accepts("Abcdefghij12", "alice"));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "eleven characters, Abcdefghi12",
        "ten characters, Abcdefgh12",
        "one character, A"
    })
    void rejectsPasswordsShorterThanTwelveCharacters(String caseName, String password) {
        assertFalse(passwordPolicy.accepts(password, "alice"));
    }

    @ParameterizedTest(name = "{0}")
    @CsvSource({
        "exactly twelve characters, Abcdefghij12",
        "thirteen characters, Abcdefghijk12"
    })
    void acceptsPasswordsFromTwelveCharacters(String caseName, String password) {
        assertTrue(passwordPolicy.accepts(password, "alice"));
    }

    @ParameterizedTest
    @NullAndEmptySource
    void rejectsNullAndEmptyPassword(String password) {
        assertFalse(passwordPolicy.accepts(password, "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordPolicy.accepts("Abcdefghijkl", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(passwordPolicy.accepts("abcdefghij12", "alice"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(passwordPolicy.accepts("abcdefghijkl", "alice"));
    }

    @Test
    void acceptsDigitAtFirstAndUpperCaseAtLastPosition() {
        assertTrue(passwordPolicy.accepts("1bcdefghijkL", "alice"));
    }

    @ParameterizedTest(name = "user name {0}")
    @ValueSource(strings = {"alice", "ALICE", "AlIcE", "lic"})
    void rejectsPasswordContainingUserNameIgnoringCase(String userName) {
        assertFalse(passwordPolicy.accepts("XaliceYZ1234", userName));
    }

    @Test
    void rejectsPasswordContainingUpperCaseUserNameWithLowerCaseSpelling() {
        assertFalse(passwordPolicy.accepts("XALICEYZ1234", "alice"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(passwordPolicy.accepts("Abcdefghij12", "bob"));
    }

    @ParameterizedTest(name = "user name [{0}]")
    @NullAndEmptySource
    void ignoresMissingOrEmptyUserName(String userName) {
        assertTrue(passwordPolicy.accepts("Abcdefghij12", userName));
    }

    @Test
    void userNameCheckStillAppliesWhenLengthDigitAndUpperCaseAreFine() {
        assertFalse(passwordPolicy.accepts("Bob12345678x", "bob"));
    }
}
