package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    // --- null handling -------------------------------------------------

    @Test
    void rejectsNull() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsNullPasswordWithUserName() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", null));
    }

    // --- length boundary (minimum 12) -----------------------------------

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
    void acceptsThirteenCharacters() {
        assertTrue(policy.accepts("Abcdefghijkl1", null));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Abcdefghijklmnop1", null));
    }

    // --- digit requirement ----------------------------------------------

    @Test
    void rejectsWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", null));
    }

    @Test
    void acceptsDigitAtFirstPosition() {
        assertTrue(policy.accepts("1Abcdefghijk", null));
    }

    @Test
    void acceptsDigitInMiddle() {
        assertTrue(policy.accepts("Abcde1ghijkl", null));
    }

    // --- upper-case requirement -----------------------------------------

    @Test
    void rejectsWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghijk1", null));
    }

    @Test
    void rejectsWithoutUpperCaseAndWithoutDigit() {
        assertFalse(policy.accepts("abcdefghijkl", null));
    }

    @Test
    void rejectsUpperCaseOnlyWithoutDigit() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", null));
    }

    @Test
    void acceptsUpperCaseAtLastPosition() {
        assertTrue(policy.accepts("abcdefghijk1B", null));
    }

    // --- user name check ------------------------------------------------

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghijk1", ""));
    }

    @Test
    void rejectsWhenUserNameIsContainedIgnoringCase() {
        assertFalse(policy.accepts("xxAlicexxxx1", "aLICE"));
    }

    @Test
    void rejectsWhenUserNameIsContainedInUpperCasePassword() {
        assertFalse(policy.accepts("ALICEabcdef1", "alice"));
    }

    @Test
    void rejectsWhenUserNameIsAtStart() {
        assertFalse(policy.accepts("Alice1xxxxxx", "alice"));
    }

    @Test
    void rejectsWhenUserNameIsAtEnd() {
        assertFalse(policy.accepts("Passwordxxx1Bob", "bob"));
    }

    @Test
    void rejectsWhenPasswordEqualsUserName() {
        assertFalse(policy.accepts("Alice1234567", "alice1234567"));
    }

    @Test
    void acceptsWhenUserNameIsNotContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alice"));
    }

    @Test
    void acceptsWhenUserNameIsOnlyPartiallyContained() {
        assertTrue(policy.accepts("Abcdefghijk1", "alicia"));
    }
}
