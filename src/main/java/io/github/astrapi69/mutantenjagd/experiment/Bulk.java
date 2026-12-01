package io.github.astrapi69.mutantenjagd.experiment;

/**
 * History experiment, scenario "new test kills an old survivor": BulkTest leaves the
 * boundary between 10 and 11 open, the scenario adds a test class that pins it.
 */
public class Bulk {

    public int discountPercent(int quantity) {
        return quantity > 10 ? 2 : 0;
    }
}
