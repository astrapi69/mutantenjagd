package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents: {1} points as guest, {2} as member")
    @CsvSource({
        "0, 0, 0",
        "999, 0, 0",
        "1000, 1, 2",
        "1999, 1, 2",
        "2000, 2, 4",
        "12345, 12, 24",
        "1000000, 1000, 2000"
    })
    void grantsOnePointPerFullTenEurosDoubledForMembers(int amountInCents, int guestPoints,
        int memberPoints) {
        assertEquals(guestPoints, loyaltyPoints.pointsFor(amountInCents, false));
        assertEquals(memberPoints, loyaltyPoints.pointsFor(amountInCents, true));
    }

    @ParameterizedTest(name = "negative amount {0} is rejected")
    @ValueSource(ints = {-1, -1000, Integer.MIN_VALUE})
    void rejectsNegativeAmount(int amountInCents) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amountInCents, true));
        assertEquals("amount must not be negative: " + amountInCents, exception.getMessage());
    }

    @ParameterizedTest(name = "{0} points reach level {1}")
    @CsvSource({
        "-1, BRONZE",
        "0, BRONZE",
        "999, BRONZE",
        "1000, SILVER",
        "1001, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "5001, GOLD",
        "2147483647, GOLD"
    })
    void levelFollowsPointThresholds(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
