package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PasswordPolicyTest {

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "alice"));
    }

    @Test
    void rejectsNullPasswordWithNullUserName() {
        assertFalse(passwordPolicy.accepts(null, null));
    }

    @ParameterizedTest(name = "accepted: \"{0}\" for user \"{1}\"")
    @CsvSource(value = {
        // exactly twelve characters is the lower boundary
        "Abcdefghij12|alice",
        "Abcdefghijk1|alice",
        // digit only at the last position
        "abcdefghijA1|alice",
        // upper case only at the last position
        "abcdefghij1Z|alice",
        // digit and upper case only at the first positions
        "1Abcdefghijk|alice",
        "A1bcdefghijk|alice",
        // longer password
        "Correct7HorseBatteryStaple|alice",
        // user name null or empty is not checked
        "Abcdefghij12|NULL",
        "Abcdefghij12|''",
        // user name that is not contained
        "Abcdefghij12|bob",
        // user name partially contained only
        "Alicx1234567|alice"
    }, delimiter = '|', nullValues = "NULL")
    void acceptsValidPassword(String password, String userName) {
        assertTrue(passwordPolicy.accepts(password, userName));
    }

    @ParameterizedTest(name = "rejected: \"{0}\" for user \"{1}\"")
    @CsvSource(value = {
        // empty and too short, even with digit and upper case
        "''|alice",
        "A1|alice",
        "Abcdefghij1|alice",
        "Abcdefghij1|NULL",
        // twelve characters but no digit
        "Abcdefghijkl|alice",
        "ABCDEFGHIJKL|alice",
        // twelve characters but no upper case
        "abcdefghij12|alice",
        "123456789012|alice",
        // neither digit nor upper case
        "abcdefghijkl|alice",
        // contains the user name, any case combination
        "Xalice123456|alice",
        "XALICE123456|alice",
        "Xalice123456|ALICE",
        "XaLiCe123456|AlIcE",
        "Alice1234567|alice",
        "Abc123456alice|alice",
        // user name equals the whole password
        "Abcdefghij12|abcdefghij12",
        // single character user name contained
        "Abcdefghij12|b"
    }, delimiter = '|', nullValues = "NULL")
    void rejectsInvalidPassword(String password, String userName) {
        assertFalse(passwordPolicy.accepts(password, userName));
    }

    @Test
    void rejectsElevenCharactersButAcceptsTwelveWithSameComposition() {
        assertFalse(passwordPolicy.accepts("Abcdefghij1", "zed"));
        assertTrue(passwordPolicy.accepts("Abcdefghij1k", "zed"));
    }

    @Test
    void rejectsWhenOnlyDigitIsMissing() {
        assertFalse(passwordPolicy.accepts("Abcdefghijkl", null));
        assertTrue(passwordPolicy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWhenOnlyUpperCaseIsMissing() {
        assertFalse(passwordPolicy.accepts("abcdefghijk1", null));
        assertTrue(passwordPolicy.accepts("Abcdefghijk1", null));
    }

    @Test
    void userNameCheckIsCaseInsensitiveOnBothSides() {
        assertFalse(passwordPolicy.accepts("MyBOBpassword1", "bob"));
        assertFalse(passwordPolicy.accepts("Mybobpassword1", "BOB"));
        assertTrue(passwordPolicy.accepts("Mybopassword1", "BOB"));
    }
}
