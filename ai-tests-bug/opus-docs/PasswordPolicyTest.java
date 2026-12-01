package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithTwelveCharactersDigitAndUpperCase() {
        assertTrue(policy.accepts("Abcdefghijk1", "maria"));
    }

    @ParameterizedTest(name = "length {0} accepted")
    @ValueSource(strings = {"Abcdefghijk1", "Abcdefghijkl1", "Abcdefghijklmnopqrstuvwxyz0123456789"})
    void acceptsTwelveOrMoreCharacters(String password) {
        assertTrue(policy.accepts(password, "maria"));
    }

    @ParameterizedTest(name = "too short: \"{0}\"")
    @ValueSource(strings = {"", "A1", "Abcdefghij1", "Abcdefghi1"})
    void rejectsFewerThanTwelveCharacters(String password) {
        assertFalse(policy.accepts(password, "maria"));
    }

    @Test
    void rejectsElevenCharactersEvenWithDigitAndUpperCase() {
        assertFalse(policy.accepts("Abcdefghij1", "maria"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "maria"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "maria"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", "maria"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "maria"));
    }

    @ParameterizedTest(name = "\"{0}\" contains user name \"{1}\"")
    @CsvSource({
        "mariaXyz12345, maria",
        "Xyz12345maria, maria",
        "Xyz1maria2345, maria"
    })
    void rejectsPasswordContainingUserName(String password, String userName) {
        assertFalse(policy.accepts(password, userName));
    }

    @Test
    void acceptsSamePasswordForUserNameItDoesNotContain() {
        assertTrue(policy.accepts("mariaXyz12345", "peter"));
    }

    @Test
    void digitAndUpperCaseMayStandAnywhere() {
        assertTrue(policy.accepts("1bcdefghijkL", "maria"));
        assertTrue(policy.accepts("abcde9ghiJkl", "maria"));
    }
}
