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
    void rejectsElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void rejectsWithoutDigitAndWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void acceptsDigitAndUpperCaseAtTheEnd() {
        assertTrue(policy.accepts("abcdefghijA1", null));
    }

    @Test
    void acceptsDigitAndUpperCaseAtTheStart() {
        assertTrue(policy.accepts("1Abcdefghijk", null));
    }

    @Test
    void acceptsLongPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", null));
    }

    @Test
    void rejectsEmptyPassword() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    void rejectsWhenUserNameEqualsPasswordPartAtStart() {
        assertFalse(policy.accepts("alicexxxxxX1", "alice"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }
}
