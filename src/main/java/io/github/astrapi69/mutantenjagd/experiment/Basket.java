package io.github.astrapi69.mutantenjagd.experiment;

/**
 * History experiment, scenario "test weakened through a helper": the test of this
 * class asserts through BasketAssertions, a helper class in the test tree.
 */
public class Basket {

    public int total(int unitPrice, int quantity) {
        return unitPrice * quantity;
    }
}
