package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    private PasswordPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new PasswordPolicy();
    }

    // null and length handling

    @Test
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @Test
    void nullPasswordWithNullUserNameIsRejected() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    void passwordWithTenCharactersIsRejected() {
        // 10 characters, digit and upper case present
        assertFalse(policy.accepts("Abcdefghi1", "alice"));
    }

    @Test
    void passwordWithElevenCharactersIsAccepted() {
        // 11 characters, digit and upper case present (current minimum length)
        assertTrue(policy.accepts("Abcdefghij1", "alice"));
    }

    @Test
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", "alice"));
    }

    // digit and upper-case rules

    @Test
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", "alice"));
    }

    @Test
    void passwordWithoutUpperCaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", "alice"));
    }

    @Test
    void passwordWithOnlyUpperCaseLettersAndNoDigitIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJK", "alice"));
    }

    @Test
    void passwordWithOnlyLowerCaseLettersAndDigitIsRejected() {
        assertFalse(policy.accepts("abcdefghij9", "alice"));
    }

    @Test
    void passwordWithOnlyDigitsIsRejected() {
        assertFalse(policy.accepts("12345678901", "alice"));
    }

    @Test
    void passwordWithDigitAsLastCharacterIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijk9", "alice"));
    }

    @Test
    void passwordWithUpperCaseAsFirstCharacterAndDigitIsAccepted() {
        assertTrue(policy.accepts("Zabcdefghi1", "alice"));
    }

    @Test
    void passwordWithAllUpperCaseAndDigitIsAccepted() {
        assertTrue(policy.accepts("ABCDEFGHIJ1", "alice"));
    }

    // user name rules

    @Test
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts("Abcdefghij1", ""));
    }

    @Test
    void passwordContainingUserNameIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1", "fghij"));
    }

    @Test
    void passwordContainingUserNameIgnoringCaseIsRejected() {
        assertFalse(policy.accepts("Abcdefghij1", "FGHIJ"));
    }

    @Test
    void passwordContainingUserNameInUpperCaseIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJ1", "defghij"));
    }

    @Test
    void passwordNotContainingUserNameIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", "zed"));
    }
}
