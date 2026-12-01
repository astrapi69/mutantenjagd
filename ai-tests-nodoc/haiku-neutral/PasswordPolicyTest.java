package io.github.astrapi69.mutantenjagd.ainodoc;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("PasswordPolicy")
class PasswordPolicyTest {

    private final PasswordPolicy passwordPolicy = new PasswordPolicy();

    @Test
    void acceptsPasswordWithDigitUppercaseAndExactlyElevenCharacters() {
        assertTrue(passwordPolicy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsPasswordLongerThanTheMinimumLength() {
        assertTrue(passwordPolicy.accepts("Abcdefghijkl1", null));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "alice"));
    }

    @ParameterizedTest(name = "password \"{0}\" is rejected for being shorter than 11 characters")
    @ValueSource(strings = {"", "A1", "Abcdefgh1", "Abcdefghi1"})
    void rejectsPasswordsShorterThanElevenCharacters(String password) {
        assertFalse(passwordPolicy.accepts(password, null));
    }

    @ParameterizedTest(name = "password \"{0}\" is rejected without a digit")
    @ValueSource(strings = {"Abcdefghijkl", "ABCDEFGHIJKL"})
    void rejectsPasswordWithoutDigit(String password) {
        assertFalse(passwordPolicy.accepts(password, null));
    }

    @ParameterizedTest(name = "password \"{0}\" is rejected without an uppercase letter")
    @ValueSource(strings = {"abcdefghij1k", "1234567890123"})
    void rejectsPasswordWithoutUppercaseLetter(String password) {
        assertFalse(passwordPolicy.accepts(password, null));
    }

    @Test
    void acceptsNonAsciiUppercaseLetterAsUppercase() {
        assertTrue(passwordPolicy.accepts("Ümlautpass12", null));
    }

    @ParameterizedTest(name = "password \"{0}\" is rejected when it contains user name \"{1}\"")
    @CsvSource({
        "Secret-Alice1, alice",
        "Secret-alice1, ALICE",
        "Secret-ALICE1, alice",
        "Secret-Alice1, Secret-Alice1"
    })
    void rejectsPasswordContainingTheUserNameIgnoringCase(String password, String userName) {
        assertFalse(passwordPolicy.accepts(password, userName));
    }

    @Test
    void acceptsPasswordThatDoesNotContainTheUserName() {
        assertTrue(passwordPolicy.accepts("Secret-Alice1", "bob"));
    }

    @ParameterizedTest(name = "a null or empty user name does not restrict the password")
    @NullAndEmptySource
    void ignoresMissingUserName(String userName) {
        assertTrue(passwordPolicy.accepts("Secret-Alice1", userName));
    }

    @Test
    void rejectsPasswordWithoutDigitWhateverTheUserName() {
        assertFalse(passwordPolicy.accepts("Secretpassword", "bob"));
    }
}
