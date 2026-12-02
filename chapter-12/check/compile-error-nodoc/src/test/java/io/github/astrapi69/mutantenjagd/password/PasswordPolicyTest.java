package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/**
 * Check of the instrument, written by hand and not part of the experiment: a test that does
 * not compile (the method takes two arguments). Expected: the report shows the compiler error.
 */
class PasswordPolicyTest {

    @Test
    void rejectsNull() {
        assertFalse(new PasswordPolicy().accepts(null));
    }
}
