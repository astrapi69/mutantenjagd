package io.github.astrapi69.mutantenjagd.ainodoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
    void acceptsStrongPasswordUnrelatedToUserName() {
        assertTrue(passwordPolicy.accepts("Sunshine2024!", "alice"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "alice"));
        assertFalse(passwordPolicy.accepts(null, null));
    }

    @ParameterizedTest(name = "length boundary: \"{0}\" -> {1}")
    @CsvSource({
        "'',            false",
        "A1,            false",
        "Abcdefghi1,    false",
        "Abcdefghij1,   true",
        "Abcdefghijk1,  true"
    })
    void requiresAtLeastElevenCharacters(String password, boolean expected) {
        assertEquals(expected, passwordPolicy.accepts(password, "zed"));
    }

    @ParameterizedTest(name = "\"{0}\" lacks a digit or an upper case letter")
    @ValueSource(strings = {
        "Abcdefghijk",
        "abcdefghij1",
        "abcdefghijk",
        "12345678901",
        "!!!!!!!!!!!"
    })
    void requiresBothDigitAndUpperCase(String password) {
        assertFalse(passwordPolicy.accepts(password, "zed"));
    }

    @ParameterizedTest(name = "\"{0}\" has digit and upper case in any position")
    @ValueSource(strings = {
        "1Abcdefghij",
        "Abcdefghij1",
        "abcdefghi1A",
        "A1bcdefghij",
        "bcdefghijA1"
    })
    void findsDigitAndUpperCaseAnywhereInThePassword(String password) {
        assertTrue(passwordPolicy.accepts(password, "zed"));
    }

    @ParameterizedTest(name = "user name \"{0}\" imposes no restriction")
    @NullAndEmptySource
    void missingUserNameDoesNotRestrictPassword(String userName) {
        assertTrue(passwordPolicy.accepts("Abcdefghij1", userName));
    }

    @ParameterizedTest(name = "password \"{0}\" contains user name \"{1}\"")
    @CsvSource({
        "Alice2024abc, alice",
        "Alice2024abc, ALICE",
        "xxALICE2024x, Alice",
        "Pass1234Bob!, bob",
        "Abcdefghij1,  Abcdefghij1",
        "Abcdefghij1,  a"
    })
    void rejectsPasswordContainingUserNameIgnoringCase(String password, String userName) {
        assertFalse(passwordPolicy.accepts(password, userName));
    }

    @ParameterizedTest(name = "password \"{0}\" does not contain user name \"{1}\"")
    @CsvSource({
        "Alic2024abcd, alice",
        "Abcdefghij1,  Abcdefghij12",
        "Abcdefghij1,  z"
    })
    void acceptsPasswordNotContainingUserName(String password, String userName) {
        assertTrue(passwordPolicy.accepts(password, userName));
    }

    @Test
    void userNameCheckDoesNotRescueWeakPassword() {
        assertFalse(passwordPolicy.accepts("abcdefghijk", null));
        assertFalse(passwordPolicy.accepts("Abc1", ""));
    }
}
