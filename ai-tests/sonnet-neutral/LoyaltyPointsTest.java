package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents earn {1} points for a non-member")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 1",
        "1999, 1",
        "2000, 2",
        "10000, 10",
        "123456, 123"
    })
    void givesOnePointPerFullTenEuros(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, false));
    }

    @ParameterizedTest(name = "{0} cents earn {1} points for a member")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 2",
        "1999, 2",
        "2000, 4",
        "10000, 20",
        "123456, 246"
    })
    void doublesPointsForMembers(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, true));
    }

    @ParameterizedTest(name = "amount {0} is rejected")
    @ValueSource(ints = {-1, -1000, Integer.MIN_VALUE})
    void rejectsNegativeAmount(int amount) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, false));
        assertEquals("amount must not be negative: " + amount, exception.getMessage());
    }

    @ParameterizedTest(name = "{0} points reach level {1}")
    @CsvSource({
        "0, BRONZE",
        "1, BRONZE",
        "999, BRONZE",
        "1000, SILVER",
        "1001, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "5001, GOLD",
        "1000000, GOLD"
    })
    void mapsPointsToLevelAtTheBoundaries(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }

    @ParameterizedTest(name = "negative points {0} stay BRONZE")
    @ValueSource(ints = {-1, Integer.MIN_VALUE})
    void negativePointsAreBronze(int points) {
        assertEquals("BRONZE", loyaltyPoints.level(points));
    }
}
