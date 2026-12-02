package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(defaultPolicy.accepts("abcdefghij1A", "user"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(defaultPolicy.accepts("abcdefghi1A", "user"));
    }

    @Test
    void configuredMinimumOfTwelveBehavesLikeDefault() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertTrue(policy.accepts("abcdefghij1A", "user"));
        assertFalse(policy.accepts("abcdefghi1A", "user"));
    }

    @Test
    void smallerConfiguredMinimumDoesNotLowerDefault() {
        PasswordPolicy policy = new PasswordPolicy(8);
        assertFalse(policy.accepts("abcdefghi1A", "user"));
    }

    @Test
    void largerConfiguredMinimumIsEnforced() {
        PasswordPolicy policy = new PasswordPolicy(15);
        assertFalse(policy.accepts("abcdefghijk1A", "user"));
        assertFalse(policy.accepts("abcdefghijkl1A", "user"));
        assertTrue(policy.accepts("abcdefghijklm1A", "user"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, "user"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy.accepts("abcdefghijkA", "user"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijk1", "user"));
    }

    @Test
    void detectsDigitAndUpperCaseAtAnyPosition() {
        assertTrue(defaultPolicy.accepts("A1bcdefghijk", "user"));
        assertTrue(defaultPolicy.accepts("bcdefghijkA1", "user"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("xxjohnxxxx1A", "john"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("xxJOHNxxxx1A", "john"));
        assertFalse(defaultPolicy.accepts("xxjohnxxxx1A", "JOHN"));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts("abcdefghij1A", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts("abcdefghij1A", ""));
    }
}
