package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void rejectsPasswordWithTenCharacters() {
        // exactly 10 characters, otherwise valid
        assertFalse(policy.accepts("Abcdefghi1", "zorro"));
    }

    @Test
    void acceptsPasswordWithElevenCharacters() {
        // exactly 11 characters: boundary of the minimum length
        assertTrue(policy.accepts("Abcdefghij1", "zorro"));
    }

    @Test
    void acceptsLongValidPassword() {
        assertTrue(policy.accepts("Sommer2024Regen", "alice"));
    }

    @Test
    void rejectsPasswordWithoutDigit() {
        assertFalse(policy.accepts("Abcdefghijkl", "zorro"));
    }

    @Test
    void rejectsPasswordWithoutUpperCase() {
        assertFalse(policy.accepts("abcdefghij12", "zorro"));
    }

    @Test
    void rejectsPasswordWithoutDigitAndUpperCase() {
        assertFalse(policy.accepts("abcdefghijkl", "zorro"));
    }

    @Test
    void acceptsDigitAndUpperCaseAtEndAndStart() {
        // digit only at the last position, upper case only at the first position
        assertTrue(policy.accepts("Xabcdefghij9", "zorro"));
        // upper case only at the last position, digit only at the first position
        assertTrue(policy.accepts("9abcdefghijX", "zorro"));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void acceptsWhenUserNameIsEmpty() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void rejectsPasswordContainingUserName() {
        assertFalse(policy.accepts("xxaliceXX123", "alice"));
    }

    @Test
    void rejectsPasswordContainingUserNameIgnoringCase() {
        assertFalse(policy.accepts("xxALICExx123", "alice"));
        assertFalse(policy.accepts("xxalicexX123", "ALICE"));
    }

    @Test
    void acceptsPasswordNotContainingUserName() {
        assertTrue(policy.accepts("xxBobxx12345", "alice"));
    }
}
