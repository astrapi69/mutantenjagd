package io.github.astrapi69.mutantenjagd.legacy;

/** Chapter 9 experiment: a class of the legacy package whose tests execute it and assert little. */
public class LateFee {

    public int fee(int daysLate, int amount) {
        if (daysLate > 30) {
            return amount / 10;
        }
        return 0;
    }
}
