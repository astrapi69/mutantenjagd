package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

class PasswordPolicyTest {

    private final PasswordPolicy policy = new PasswordPolicy();

    @Test
    void acceptsStrongPasswordWithoutUserName() {
        assertTrue(policy.accepts("Correct4Horse", "alice"));
    }

    @Test
    void rejectsNullPassword() {
        assertFalse(policy.accepts(null, "alice"));
    }

    @ParameterizedTest(name = "[{0}] -> {1}")
    @CsvSource({
        "Abcdefghij1,   false",
        "Abcdefghijk1,  true",
        "abcdefghijk1,  false",
        "ABCDEFGHIJKL,  false",
        "abcdefghijkl,  false",
        "123456789012,  false",
        "A23456789012,  true"
    })
    void checksLengthDigitAndUpperCase(String password, boolean expected) {
        assertEquals(expected, policy.accepts(password, "zed"));
    }

    @ParameterizedTest(name = "user name [{0}] is ignored")
    @NullAndEmptySource
    void acceptsWhenUserNameIsNullOrEmpty(String userName) {
        assertTrue(policy.accepts("Abcdefghijk1", userName));
    }

    @ParameterizedTest(name = "[{0}] contains [{1}]")
    @CsvSource({
        "Alice12345678, alice",
        "xxALICExx1234, Alice",
        "Pass1234alice, ALICE"
    })
    void rejectsPasswordContainingUserNameIgnoringCase(String password, String userName) {
        assertFalse(policy.accepts(password, userName));
    }
}
