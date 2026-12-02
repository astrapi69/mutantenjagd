package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void rejectsPasswordWithElevenCharacters() {
        assertFalse(policy.accepts("Abcdefghi12", "alice"));
    }

    @Test
    void acceptsPasswordWithExactlyTwelveCharacters() {
        assertTrue(policy.accepts("Abcdefghij12", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijklm", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCaseLetter() {
        assertFalse(policy.accepts("abcdefghij123", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xyzalice12345", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("XyzALICE12345", "Alice"));
    }

    @Test
    void acceptsPasswordWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij12", null));
    }

    @Test
    void acceptsPasswordWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij12", ""));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Abcdefghij12", "bob"));
    }
}
