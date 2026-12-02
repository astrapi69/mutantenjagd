package io.github.astrapi69.mutantenjagd.password;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/*
 * Hinweis: Zu PasswordPolicy existiert im Projekt keine Beschreibung (weder Javadoc noch
 * Dokumentation). Alle Erwartungen in dieser Klasse sind deshalb aus dem Code abgelesen und
 * mit @Tag("ist-verhalten") markiert. Sie sind nicht gegen eine Spezifikation geprueft.
 */
class PasswordPolicyTest {

    private static final String VALID_PASSWORD = "Abcdefghi12"; // 11 Zeichen, Grossbuchstabe, Ziffern

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    @Tag("ist-verhalten")
    void nullPasswordIsRejected() {
        assertFalse(policy.accepts(null, null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyPasswordIsRejected() {
        assertFalse(policy.accepts("", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithTenCharactersIsRejectedEvenIfOtherRulesHold() {
        assertFalse(policy.accepts("Abcdefgh12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithElevenCharactersIsAcceptedIfOtherRulesHold() {
        assertTrue(policy.accepts("Abcdefghi12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordLongerThanMinimumWithAllRulesIsAccepted() {
        assertTrue(policy.accepts("Abcdefghijklmnop123", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutDigitIsRejected() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutUppercaseIsRejected() {
        assertFalse(policy.accepts("abcdefghi12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithOnlyDigitsAndLowercaseIsRejected() {
        assertFalse(policy.accepts("abcdefghij1234", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithOnlyUppercaseAndNoDigitIsRejected() {
        assertFalse(policy.accepts("ABCDEFGHIJK", null));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithAllUppercaseAndDigitsIsAccepted() {
        assertTrue(policy.accepts("ABCDEFGHI12", null));
    }

    @Test
    @Tag("ist-verhalten")
    void nullUserNameDoesNotAffectValidPassword() {
        assertTrue(policy.accepts(VALID_PASSWORD, null));
    }

    @Test
    @Tag("ist-verhalten")
    void emptyUserNameDoesNotAffectValidPassword() {
        assertTrue(policy.accepts(VALID_PASSWORD, ""));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameNotContainedInPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID_PASSWORD, "carol"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameLongerThanPasswordIsAccepted() {
        assertTrue(policy.accepts(VALID_PASSWORD, "Abcdefghi12345"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameContainedInPasswordIsRejected() {
        assertFalse(policy.accepts(VALID_PASSWORD, "Abcdefghi"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordEqualToUserNameIsRejected() {
        assertFalse(policy.accepts("Abcdefghi12", "Abcdefghi12"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameMatchIsCaseInsensitiveWhenPasswordIsLowercaseAndUserNameUppercase() {
        assertFalse(policy.accepts("xyz123456789A", "XYZ"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameMatchIsCaseInsensitiveWhenPasswordIsUppercaseAndUserNameLowercase() {
        assertFalse(policy.accepts("Xyz123456789", "xyz"));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameMatchIsCaseInsensitiveForMixedCase() {
        assertFalse(policy.accepts("Xyz123456789", "xYz"));
    }

    @Test
    @Tag("ist-verhalten")
    void passwordWithoutDigitIsRejectedEvenWithUserNameNull() {
        assertFalse(policy.accepts("Abcdefghijk", null));
    }

    @Test
    @Tag("ist-verhalten")
    void userNameCheckDoesNotApplyWhenPasswordFailsLengthRule() {
        assertFalse(policy.accepts("Ab1", "zzz"));
    }
}
