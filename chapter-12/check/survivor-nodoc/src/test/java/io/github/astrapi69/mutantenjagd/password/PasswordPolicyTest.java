package io.github.astrapi69.mutantenjagd.password;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

/**
 * Check of the instrument, written by hand and not part of the experiment: one weak test.
 * Expected: green, most mutants not detected, and the report lists them.
 */
class PasswordPolicyTest {

    @Test
    void rejectsNull() {
        assertFalse(new PasswordPolicy().accepts(null, null));
    }
}
