package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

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
    void rejectsShortPasswordEvenIfComplex() {
        assertFalse(policy.accepts("Ab1", null));
    }

    @Test
    void rejectsTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", null));
    }

    @Test
    void rejectsElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnop1234", null));
    }

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsWithoutDigitWhenOnlySymbolsAndLetters() {
        assertFalse(policy.accepts("Abcdefghijk!", null));
    }

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void acceptsDigitAndUpperCaseAtAnyPosition() {
        assertTrue(policy.accepts("1abcdefghijK", null));
    }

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
    void rejectsWhenUserNameIsWholePasswordIgnoringCase() {
        assertFalse(policy.accepts("Abcdefghijk1", "abcdefghijk1"));
    }

    @Test
    void rejectsWhenUserNameIsUpperCaseAndPasswordLowerCaseMatch() {
        assertFalse(policy.accepts("xxalicexxxx1A", "ALICE"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}
