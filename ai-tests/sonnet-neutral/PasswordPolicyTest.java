package io.github.astrapi69.mutantenjagd.ai;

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
    void acceptsPasswordWithAllRequirements() {
        assertTrue(passwordPolicy.accepts("Abcdefghij12", "alice"));
    }

    @Test
    void acceptsPasswordOfExactlyTwelveCharacters() {
        assertTrue(passwordPolicy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    void rejectsPasswordOfElevenCharacters() {
        assertFalse(passwordPolicy.accepts("Abcdefghij1", "alice"));
    }

    @Test
    void acceptsLongPassword() {
        assertTrue(passwordPolicy.accepts("Abcdefghijklmnopqrstuvwxyz1", "alice"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(passwordPolicy.accepts(null, "alice"));
        assertFalse(passwordPolicy.accepts(null, null));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(passwordPolicy.accepts("", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(passwordPolicy.accepts("Abcdefghijkl", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(passwordPolicy.accepts("abcdefghij12", "alice"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(passwordPolicy.accepts("abcdefghijkl", "alice"));
    }

    @Test
    void acceptsDigitAtFirstPositionAndUpperCaseAtLastPosition() {
        assertTrue(passwordPolicy.accepts("1bcdefghijkL", "alice"));
    }

    @Test
    void acceptsUpperCaseAtFirstPositionAndDigitAtLastPosition() {
        assertTrue(passwordPolicy.accepts("Abcdefghijk1", "alice"));
    }

    @ParameterizedTest(name = "user name \"{0}\" inside the password is rejected")
    @ValueSource(strings = {"alice", "ALICE", "Alice", "aLiCe", "ce1"})
    void rejectsPasswordContainingUserNameIgnoringCase(String userName) {
        assertFalse(passwordPolicy.accepts("XXAliceXXXX12", userName));
    }

    @Test
    void rejectsPasswordContainingUserNameAtStartAndAtEnd() {
        assertFalse(passwordPolicy.accepts("Alicexxxxxx12", "alice"));
        assertFalse(passwordPolicy.accepts("Xxxxxxxxx12alice", "alice"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(passwordPolicy.accepts("Abcdefghij12", "bob"));
    }

    @ParameterizedTest(name = "missing or empty user name \"{0}\" does not block a valid password")
    @NullAndEmptySource
    void ignoresNullAndEmptyUserName(String userName) {
        assertTrue(passwordPolicy.accepts("Abcdefghij12", userName));
    }

    @ParameterizedTest(name = "{0} with user name {1} gives {2}")
    @CsvSource({
        "Abcdefghij12, alice, true",
        "Abcdefghij1, alice, false",
        "abcdefghij12, alice, false",
        "Abcdefghijkl, alice, false",
        "Alicedefghi12, alice, false"
    })
    void combinesAllRules(String password, String userName, boolean expected) {
        assertTrue(expected == passwordPolicy.accepts(password, userName));
    }
}
