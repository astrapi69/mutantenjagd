package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsValidPasswordWithoutUserName() {
        assertTrue(policy.accepts("Abcdefghij12", null));
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }

    @Test
    void acceptsValidPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, null));
        assertFalse(policy.accepts(null, "bob"));
    }

    @Test
    void lengthBoundaryIsTwelve() {
        assertFalse(policy.accepts("Abcdefghi12", null)); // 11
        assertTrue(policy.accepts("Abcdefghij12", null)); // 12
        assertTrue(policy.accepts("Abcdefghijk12", null)); // 13
        assertFalse(policy.accepts("", null));
        assertFalse(policy.accepts("A1", null));
    }

    @Test
    void elevenCharactersWithDigitAndUpperCaseAreRejected() {
        assertFalse(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", null));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void digitOnlyAtLastPositionIsFound() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void digitOnlyAtFirstPositionIsFound() {
        assertTrue(policy.accepts("1Bcdefghijkl", null));
    }

    @Test
    void upperCaseOnlyAtLastPositionIsFound() {
        assertTrue(policy.accepts("abcdefghij1K", null));
    }

    @Test
    void upperCaseOnlyAtFirstPositionIsFound() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void digitAndUpperCaseInMiddleAreFound() {
        assertTrue(policy.accepts("abcde1Fghijkl", null));
    }

    @Test
    void upperCaseWithoutDigitStaysRejectedEvenWithLaterLowerCase() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", null));
    }

    @Test
    void digitsOnlyAreRejected() {
        assertFalse(policy.accepts("123456789012", null));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Abcdefghij12", "def"));
    }

    @Test
    void rejectsUserNameAtStartAndEnd() {
        assertFalse(policy.accepts("Abcdefghij12", "Abc"));
        assertFalse(policy.accepts("Abcdefghij12", "12"));
    }

    @Test
    void userNameMatchIgnoresCaseWhenPasswordHasUpperCase() {
        // password lower-cased contains "abc", raw password does not
        assertFalse(policy.accepts("ABCdefghij12", "abc"));
        assertFalse(policy.accepts("xxABCxxxxx12", "abc"));
    }

    @Test
    void userNameMatchIgnoresCaseWhenUserNameHasUpperCase() {
        // user name lower-cased is contained, raw user name is not
        assertFalse(policy.accepts("Xabcdefghi12", "ABC"));
        assertFalse(policy.accepts("Xabcdefghi12", "AbC"));
    }

    @Test
    void userNameThatIsNotContainedIsAcceptedRegardlessOfCase() {
        assertTrue(policy.accepts("Abcdefghij12", "XYZ"));
        assertTrue(policy.accepts("Abcdefghij12", "xyz"));
    }

    @ParameterizedTest(name = "empty or null user name never blocks: {0}")
    @ValueSource(strings = {"", "Abcdefghij12", "A1bcdefghijklmno"})
    void emptyUserNameDoesNotBlockPassword(String password) {
        assertTrue(policy.accepts(password, ""));
        assertTrue(policy.accepts(password, null));
    }

    @Test
    void userNameEqualToWholePasswordIsRejected() {
        assertFalse(policy.accepts("Abcdefghij12", "abcdefghij12"));
    }

    @Test
    void weakPasswordIsRejectedBeforeUserNameCheck() {
        assertFalse(policy.accepts("abcdefghijkl", "zzz"));
        assertFalse(policy.accepts("short1A", "zzz"));
    }
}
