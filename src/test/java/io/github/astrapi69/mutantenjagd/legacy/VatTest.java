package io.github.astrapi69.mutantenjagd.legacy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Chapter 9 experiment: a test that pins the value. */
class VatTest {

    @Test
    void vatOfTwoHundred() {
        assertEquals(38, new Vat().vat(200));
    }
}
