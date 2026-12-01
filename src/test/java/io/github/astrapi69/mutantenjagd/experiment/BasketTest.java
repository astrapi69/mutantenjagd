package io.github.astrapi69.mutantenjagd.experiment;

import org.junit.jupiter.api.Test;

/** History experiment, scenario "test weakened through a helper". */
class BasketTest {

    private final Basket basket = new Basket();

    @Test
    void totalForSeveralItems() {
        BasketAssertions.assertTotal(12, basket, 3, 4);
    }
}
