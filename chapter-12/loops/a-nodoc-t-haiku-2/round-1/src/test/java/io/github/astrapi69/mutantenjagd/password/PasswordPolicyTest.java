package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PasswordPolicyTest {

    /** Valid password with exactly 11 characters, one digit and one uppercase letter. */
    private static final String VALID_11 = "Geheim12345";

    private PasswordPolicy policy;

    @BeforeEach
    void setUp() {
        policy = new PasswordPolicy();
    }

    // ---- null and length rules -------------------------------------------------

    @Test
    @DisplayName("null password is rejected")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, "user"));
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @DisplayName("password of length 10 is rejected even if all other rules hold")
    void lengthTenIsRejected() {
        assertFalse(policy.accepts("Geheim1234", null));
    }

    @Test
    @DisplayName("password of length 11 is accepted when all other rules hold")
    void lengthElevenIsAccepted() {
        assertTrue(policy.accepts(VALID_11, null));
    }

    @Test
    @DisplayName("password of length 12 is accepted when all other rules hold")
    void lengthTwelveIsAccepted() {
        assertTrue(policy.accepts("Geheim123456", null));
    }

    @Test
    @DisplayName("empty password is rejected")
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    // ---- digit rule ------------------------------------------------------------

    @Test
    @DisplayName("password without digit is rejected")
    void missingDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    @DisplayName("password with digit only at the end is accepted")
    void digitAtEndIsAccepted() {
        assertTrue(policy.accepts("Abcdefghij1", null));
    }

    @Test
    @DisplayName("password with digit only at the start is accepted")
    void digitAtStartIsAccepted() {
        assertTrue(policy.accepts("1Abcdefghij", null));
    }

    // ---- uppercase rule --------------------------------------------------------

    @Test
    @DisplayName("password without uppercase letter is rejected")
    void missingUppercaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1", null));
    }

    @Test
    @DisplayName("password with uppercase letter only at the end is accepted")
    void uppercaseAtEndIsAccepted() {
        assertTrue(policy.accepts("abcdefghi1X", null));
    }

    @Test
    @DisplayName("password with uppercase letter only at the start is accepted")
    void uppercaseAtStartIsAccepted() {
        assertTrue(policy.accepts("Xabcdefghi1", null));
    }

    // ---- combinations of digit and uppercase rules -----------------------------

    @Test
    @DisplayName("lowercase letters only (no digit, no uppercase) is rejected")
    void onlyLowercaseIsRejected() {
        assertFalse(policy.accepts("abcdefghijk", null));
    }

    @Test
    @DisplayName("uppercase letters only (no digit) is rejected")
    void onlyUppercaseIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJK", null));
    }

    @Test
    @DisplayName("digits only (no uppercase) is rejected")
    void onlyDigitsIsRejected() {
        assertFalse(policy.accepts("12345678901", null));
    }

    @Test
    @DisplayName("digit present but uppercase missing with other letters is rejected")
    void digitWithoutUppercaseIsRejected() {
        assertFalse(policy.accepts("abcdefghi123", null));
    }

    @Test
    @DisplayName("uppercase present but digit missing with other letters is rejected")
    void uppercaseWithoutDigitIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJKL", null));
    }

    // ---- user name rule: null / empty ------------------------------------------

    @Test
    @DisplayName("null user name does not block a valid password")
    void nullUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID_11, null));
    }

    @Test
    @DisplayName("empty user name does not block a valid password")
    void emptyUserNameIsIgnored() {
        assertTrue(policy.accepts(VALID_11, ""));
    }

    // ---- user name rule: containment -------------------------------------------

    @Test
    @DisplayName("user name not contained in password is accepted")
    void userNameNotContainedIsAccepted() {
        assertTrue(policy.accepts(VALID_11, "bob"));
    }

    @Test
    @DisplayName("user name contained in password (same case) is rejected")
    void userNameContainedSameCaseIsRejected() {
        assertFalse(policy.accepts("Xy-Alice1234", "Alice"));
    }

    @Test
    @DisplayName("user name contained in password (lowercase vs. uppercase) is rejected")
    void userNameContainedDifferentCaseIsRejected() {
        assertFalse(policy.accepts("Xy-Alice1234", "alice"));
        assertFalse(policy.accepts("Xy-Alice1234", "ALICE"));
    }

    @Test
    @DisplayName("user name equal to the whole password is rejected")
    void userNameEqualToPasswordIsRejected() {
        assertFalse(policy.accepts(VALID_11, VALID_11));
    }

    @Test
    @DisplayName("user name that is a substring of password is rejected")
    void userNameSubstringIsRejected() {
        // "Geheim" is contained in VALID_11
        assertFalse(policy.accepts(VALID_11, "Geheim"));
    }

    @Test
    @DisplayName("user name that only partially matches password is accepted")
    void userNamePartialNonMatchIsAccepted() {
        // "Geheimnis" is not contained in "Geheim12345"
        assertTrue(policy.accepts(VALID_11, "Geheimnis"));
    }
}
