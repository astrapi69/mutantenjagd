package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- Null- und Längenprüfung ---

    @Test
    void rejectsNull() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsNullPasswordWithUserName() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void acceptsElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsShortPasswordEvenWithDigitAndUpperCase() {
        assertFalse(policy.accepts("A1", null));
    }

    // --- Ziffern ---

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void acceptsDigitAtStart() {
        assertTrue(policy.accepts("1Abcdefghijk", null));
    }

    @Test
    void acceptsDigitAtEnd() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void acceptsDigitInTheMiddle() {
        assertTrue(policy.accepts("Abcde1ghijkl", null));
    }

    @Test
    void rejectsLetterOnlyPasswordWithUpperCaseAndLowerCase() {
        assertFalse(policy.accepts("AbcdefGhijkl", null));
    }

    // --- Großbuchstaben ---

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void acceptsUpperCaseAtStart() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void acceptsUpperCaseAtEnd() {
        assertTrue(policy.accepts("abcdefghijkB1", null));
    }

    @Test
    void acceptsUpperCaseInTheMiddle() {
        assertTrue(policy.accepts("abcdeFghijk1", null));
    }

    @Test
    void rejectsWithoutDigitAndWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void rejectsDigitsAndLowerCaseOnly() {
        assertFalse(policy.accepts("abcdefghij12", null));
    }

    // --- Benutzername ---

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void rejectsWhenLowerCaseUserNameIsContainedInUpperCasePassword() {
        assertFalse(policy.accepts("XXAliceXXXX1", "alice"));
    }

    @Test
    void rejectsWhenUpperCaseUserNameIsContainedInMixedCasePassword() {
        assertFalse(policy.accepts("XXAliceXXXX1", "ALICE"));
    }

    @Test
    void rejectsWhenUserNameIsAtStartOfPassword() {
        assertFalse(policy.accepts("Alicexxxxx1", "alice"));
    }

    @Test
    void rejectsWhenUserNameIsAtEndOfPassword() {
        assertFalse(policy.accepts("Xxxxxxxxalice1", "alice"));
    }

    @Test
    void rejectsWhenUserNameEqualsPassword() {
        assertFalse(policy.accepts("Abcdefghijk1", "Abcdefghijk1"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    void acceptsWhenOnlyPartOfUserNameIsContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alicia"));
    }

    @Test
    void acceptsWhenUserNameIsLongerThanPassword() {
        assertTrue(policy.accepts("Abcdefghijk1", "alexandra-maria"));
    }
}
