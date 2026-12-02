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
    void rejectsPasswordWithTenCharacters() {
        assertFalse(policy.accepts("Abcdefghi1", "alice"));
    }

    @Test
    void acceptsPasswordWithExactlyElevenCharacters() {
        assertTrue(policy.accepts("Abcdefghij1", "alice"));
    }

    @Test
    void acceptsLongerPassword() {
        assertTrue(policy.accepts("Xyzxyzxyzxyz9876", "alice"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreAtTheEnd() {
        assertTrue(policy.accepts("abcdefghij1Z", "alice"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreAtTheStart() {
        assertTrue(policy.accepts("1Zabcdefghij", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijk", "alice"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijk", "alice"));
    }

    @Test
    void acceptsWithNullUserName() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsWithEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("xxAlice1234", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("Bob12345678", "BOB"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Secret12345", "bob"));
    }
}
