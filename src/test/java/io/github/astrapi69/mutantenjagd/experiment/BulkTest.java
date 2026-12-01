package io.github.astrapi69.mutantenjagd.experiment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** History experiment: no value at the boundary, so the boundary mutant survives. */
class BulkTest {

    private final Bulk bulk = new Bulk();

    @Test
    void noDiscountForFive() {
        assertEquals(0, bulk.discountPercent(5));
    }

    @Test
    void discountForTwenty() {
        assertEquals(2, bulk.discountPercent(20));
    }
}
