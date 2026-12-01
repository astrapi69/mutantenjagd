package io.github.astrapi69.mutantenjagd.ai;

/**
 * Chapter 11 experiment: shipping costs in cents by weight, with an express surcharge
 * and free standard shipping from an order value of 100 euros.
 */
public class ShippingRate {

    public int costInCents(int weightInGrams, int orderValueInCents, boolean express) {
        if (weightInGrams <= 0) {
            throw new IllegalArgumentException("weight must be positive: " + weightInGrams);
        }
        if (weightInGrams > 31_500) {
            throw new IllegalArgumentException("too heavy for a parcel: " + weightInGrams);
        }
        int cost;
        if (weightInGrams <= 1_000) {
            cost = 399;
        } else if (weightInGrams <= 5_000) {
            cost = 699;
        } else {
            cost = 1_649;
        }
        if (express) {
            return cost + 500;
        }
        if (orderValueInCents >= 10_000) {
            return 0;
        }
        return cost;
    }
}
