package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsStrongPasswordWithoutUserName() {
        assertTrue(policy.accepts("Sunshine2026x", "alice"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @ParameterizedTest(name = "[{index}] {2}: \"{0}\" -> {1}")
    @CsvSource({
        "'',               false, empty",
        "'Abcdefghij1',    false, eleven characters",
        "'Abcdefghijk1',   true,  exactly twelve characters",
        "'Abcdefghijkl1',  true,  thirteen characters",
        "'abcdefghijkl1',  false, no upper-case letter",
        "'ABCDEFGHIJKL1',  true,  only upper-case and digit",
        "'Abcdefghijklm',  false, no digit",
        "'abcdefghijklm',  false, neither digit nor upper-case",
        "'123456789012',   false, digits only",
        "'1bcdefghijkL',   true,  digit first and upper-case last",
        "'Lbcdefghijk1',   true,  upper-case first and digit last"
    })
    void checksLengthDigitAndUpperCase(String password, boolean expected, String caseName) {
        assertEquals(expected, policy.accepts(password, "zzz"));
    }

    @ParameterizedTest(name = "[{index}] {3}")
    @CsvSource({
        "'Alice2026Secure', 'alice',  false, user name contained, different case",
        "'SecureALICE2026', 'Alice',  false, user name contained in upper case",
        "'Bobby2026Secure', 'bobby',  false, user name contained exactly",
        "'Bob',             'Bob',    false, password equals user name and is short",
        "'Charlie2026Sec',  'alice',  true,  user name not contained",
        "'Alic2026Secure',  'alice',  true,  only a prefix of the user name",
        "'Sunshine2026x',   '',       true,  empty user name",
    })
    void rejectsPasswordContainingUserName(String password, String userName, boolean expected, String caseName) {
        assertEquals(expected, policy.accepts(password, userName));
    }

    @Test
    void acceptsWhenUserNameIsNull() {
        assertTrue(policy.accepts("Sunshine2026x", null));
    }
}
