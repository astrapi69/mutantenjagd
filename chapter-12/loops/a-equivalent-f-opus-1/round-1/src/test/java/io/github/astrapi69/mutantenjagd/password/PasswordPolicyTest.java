package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy defaultPolicy = new PasswordPolicy(0);

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(defaultPolicy.accepts("Abcdefghi12", "bob"));
    }

    @Test
    void configuredMinimumBelowTwelveDoesNotLowerTheMinimum() {
        PasswordPolicy policy = new PasswordPolicy(5);
        assertFalse(policy.accepts("Abcdefghi12", "bob"));
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void configuredMinimumOfTwelveBehavesLikeDefault() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertFalse(policy.accepts("Abcdefghi12", "bob"));
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void configuredMinimumAboveTwelveRaisesTheMinimum() {
        PasswordPolicy policy = new PasswordPolicy(15);
        assertFalse(policy.accepts("Abcdefghijkl12", "bob"));
        assertTrue(policy.accepts("Abcdefghijklm12", "bob"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(defaultPolicy.accepts(null, "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(defaultPolicy.accepts("Abcdefghijklm", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(defaultPolicy.accepts("abcdefghij12", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCaseLetter() {
        assertFalse(defaultPolicy.accepts("abcdefghijklm", "bob"));
    }

    @Test
    void detectsDigitAndUpperCaseAtAnyPosition() {
        assertTrue(defaultPolicy.accepts("abcdefghij1X", "bob"));
        assertTrue(defaultPolicy.accepts("X1abcdefghij", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("Abc1bobdefghij", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("Abc1BOBdefghij", "bob"));
        assertFalse(defaultPolicy.accepts("Abc1bobdefghij", "BoB"));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", ""));
    }
}
