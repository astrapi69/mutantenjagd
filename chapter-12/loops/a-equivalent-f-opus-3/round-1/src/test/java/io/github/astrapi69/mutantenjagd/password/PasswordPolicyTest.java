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
    void configuredMinimumEqualToDefaultKeepsTwelve() {
        PasswordPolicy policy = new PasswordPolicy(12);
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
        assertFalse(policy.accepts("Abcdefghi12", "bob"));
    }

    @Test
    void smallerConfiguredMinimumDoesNotLowerTheDefault() {
        PasswordPolicy policy = new PasswordPolicy(8);
        assertFalse(policy.accepts("Abcdefghi12", "bob"));
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }

    @Test
    void largerConfiguredMinimumIsEnforced() {
        PasswordPolicy policy = new PasswordPolicy(16);
        assertFalse(policy.accepts("Abcdefghijklm12", "bob"));
        assertTrue(policy.accepts("Abcdefghijklmn12", "bob"));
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
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghij12", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(defaultPolicy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void findsDigitAndUpperCaseAtTheEnd() {
        assertTrue(defaultPolicy.accepts("abcdefghijk1Z", "bob"));
    }

    @Test
    void findsDigitAndUpperCaseAtTheStart() {
        assertTrue(defaultPolicy.accepts("Z1abcdefghijk", "bob"));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(defaultPolicy.accepts("Abcdefghij12", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(defaultPolicy.accepts("xxbobxxxxx12A", "bob"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(defaultPolicy.accepts("xxBOBxxxxx12A", "bOb"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(defaultPolicy.accepts("xxBOxBxxxx12A", "bob"));
    }
}
