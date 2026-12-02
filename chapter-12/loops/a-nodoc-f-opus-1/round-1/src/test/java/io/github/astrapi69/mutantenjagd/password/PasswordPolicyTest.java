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
        // 10 Zeichen, sonst gueltig
        assertFalse(policy.accepts("Abcdefghi1", "bob"));
    }

    @Test
    void acceptsPasswordWithExactlyElevenCharacters() {
        // 11 Zeichen: untere Grenze
        assertTrue(policy.accepts("Abcdefghij1", "bob"));
    }

    @Test
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Xylophon2024Sonne", "bob"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "bob"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij1", "bob"));
    }

    @Test
    void rejectsPasswordWithNeitherDigitNorUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "bob"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreFirstCharacters() {
        assertTrue(policy.accepts("1Abcdefghij", "bob"));
    }

    @Test
    void acceptsWhenDigitAndUpperCaseAreLastCharacters() {
        assertTrue(policy.accepts("abcdefghi1Z", "bob"));
    }

    @Test
    void acceptsNullUserName() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsEmptyUserName() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("Xalice12345", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("xALICE12345", "Alice"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("Xalic123456", "alice"));
    }
}
