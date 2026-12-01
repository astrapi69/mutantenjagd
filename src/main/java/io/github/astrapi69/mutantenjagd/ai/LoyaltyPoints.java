package io.github.astrapi69.mutantenjagd.ai;

/**
 * Chapter 11 experiment: loyalty points for a purchase and the level a customer reaches.
 * One point per full ten euros, doubled for members; silver from 1000 points, gold from 5000.
 */
public class LoyaltyPoints {

    public int pointsFor(int amountInCents, boolean member) {
        if (amountInCents < 0) {
            throw new IllegalArgumentException("amount must not be negative: " + amountInCents);
        }
        int points = amountInCents / 1_000;
        if (member) {
            points = points * 2;
        }
        return points;
    }

    public String level(int points) {
        if (points >= 5_000) {
            return "GOLD";
        }
        if (points >= 1_000) {
            return "SILVER";
        }
        return "BRONZE";
    }
}
