package io.github.astrapi69.mutantenjagd;

public class ShippingCalculator {

    public int shippingCost(int weightKg) {
        int cost = 5;
        if (weightKg > 10) {
            cost = cost + 3;
        }
        return cost;
    }
}
