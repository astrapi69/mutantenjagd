package io.github.astrapi69.mutantenjagd.experiment;

/**
 * History experiment, scenario "production dependency moved": the boundary of this
 * class lives in Thresholds, a class it calls.
 */
public class Fee {

    public int fee(int amount) {
        return amount > Thresholds.freeFrom() ? 0 : 5;
    }
}
