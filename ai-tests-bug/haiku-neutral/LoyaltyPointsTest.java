package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "amount {0} cents, member {1}, earns {2} points")
    @CsvSource({
            "0,false,0",
            "999,false,0",
            "1000,false,1",
            "1999,false,1",
            "2000,false,2",
            "0,true,0",
            "999,true,0",
            "1000,true,2",
            "2500,true,4"
    })
    @DisplayName("one point per full ten euros, doubled for members, partial tens earn nothing")
    void pointsForFullTensOfEuros(int amountInCents, boolean member, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, member));
    }

    @ParameterizedTest(name = "amount {0} cents is rejected as negative")
    @ValueSource(ints = {-1, Integer.MIN_VALUE})
    @DisplayName("negative amount is rejected with the offending value in the message")
    void rejectsNegativeAmount(int amountInCents) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> loyaltyPoints.pointsFor(amountInCents, false));
        assertEquals("amount must not be negative: " + amountInCents, exception.getMessage());
    }

    @Test
    @DisplayName("a member earning a purchase that reaches silver is placed in silver")
    void memberPurchaseReachingSilverIsPlacedInSilver() {
        int points = loyaltyPoints.pointsFor(500_000, true);
        assertEquals(1_000, points);
        assertEquals("SILVER", loyaltyPoints.level(points));
    }

    @ParameterizedTest(name = "{0} points is level {1}")
    @CsvSource({
            "0,BRONZE",
            "499,BRONZE",
            "500,BRONZE",
            "999,BRONZE",
            "1000,SILVER",
            "4999,SILVER",
            "5000,GOLD",
            "10000,GOLD"
    })
    @DisplayName("bronze below 1000 points, silver from 1000, gold from 5000")
    void levelFollowsPointThresholds(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
