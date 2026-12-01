package io.github.astrapi69.mutantenjagd.ainodoc;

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
    void acceptsPasswordWithDigitUpperCaseAndEnoughLength() {
        assertTrue(passwordPolicy.accepts("Abcdefghij1", "bob"));
    }

    @ParameterizedTest(name = "password \"{0}\" is rejected as too short")
    @ValueSource(strings = {"", "A1", "Abcdefgh1", "Abcdefghi1"})
    void rejectsPasswordsShorterThanElevenCharacters(String password) {
        assertFalse(passwordPolicy.accepts(password, "bob"));
    }

    @Test
    void acceptsPasswordOfExactlyElevenCharacters() {
        assertTrue(passwordPolicy.accepts("Abcdefghij1", null));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "bob"));
        assertFalse(passwordPolicy.accepts(null, null));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordPolicy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(passwordPolicy.accepts("abcdefghij1k", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(passwordPolicy.accepts("abcdefghijkl", "bob"));
    }

    @ParameterizedTest(name = "password \"{0}\" is accepted wherever the required characters sit")
    @ValueSource(strings = {"Abcdefghij1", "1bcdefghijA", "abcdefAhij1", "1abcdefghiA", "A1abcdefghi"})
    void findsDigitAndUpperCaseAtFirstAndLastPosition(String password) {
        assertTrue(passwordPolicy.accepts(password, "zed"));
    }

    @ParameterizedTest(name = "digit at the end only: \"{0}\"")
    @ValueSource(strings = {"abcdefghijA", "abcdefghij1", "Abcdefghijk", "abcdefghij9"})
    void rejectsWhenOnlyOneRequirementIsMetAtTheEndOfThePassword(String password) {
        assertFalse(passwordPolicy.accepts(password, null));
    }

    @ParameterizedTest(name = "password contains user name \"{0}\"")
    @CsvSource({
        "bob, Xbob1234567",
        "bob, XBOB1234567",
        "BOB, Xbob1234567",
        "Bob, 1234567bobX",
        "bob, Abcdefghbob1"
    })
    void rejectsPasswordContainingUserNameIgnoringCase(String userName, String password) {
        assertFalse(passwordPolicy.accepts(password, userName));
    }

    @ParameterizedTest(name = "user name \"{0}\" does not block the password")
    @CsvSource({
        "alice",
        "bobby",
        "Abcdefghij1x"
    })
    void acceptsPasswordNotContainingUserName(String userName) {
        assertTrue(passwordPolicy.accepts("Xbob1234567", userName));
    }

    @ParameterizedTest(name = "missing user name [{0}] imposes no restriction")
    @NullAndEmptySource
    void acceptsAnyValidPasswordWhenUserNameIsNullOrEmpty(String userName) {
        assertTrue(passwordPolicy.accepts("Abcdefghij1", userName));
    }

    @Test
    void rejectsTooShortPasswordEvenWithoutUserName() {
        assertFalse(passwordPolicy.accepts("Abc1", ""));
    }

    @Test
    void userNameEqualToWholePasswordIsRejected() {
        assertFalse(passwordPolicy.accepts("Abcdefghij1", "abcdefghij1"));
    }
}
