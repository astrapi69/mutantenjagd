package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents, non-member = {1} points")
    @CsvSource({
        "0, 0", "1, 0", "999, 0", "1000, 1", "1001, 1", "1999, 1",
        "2000, 2", "2500, 2", "9999, 9", "10000, 10", "123456, 123"
    })
    void nonMemberGetsOnePointPerFullTenEuros(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, false));
    }

    @ParameterizedTest(name = "{0} cents, member = {1} points")
    @CsvSource({
        "0, 0", "999, 0", "1000, 2", "1999, 2", "2000, 4", "2500, 4",
        "10000, 20", "123456, 246"
    })
    void memberGetsDoublePoints(int amount, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amount, true));
    }

    @Test
    void memberDoublesAfterRoundingDown() {
        assertEquals(2, loyaltyPoints.pointsFor(1_999, true));
        assertEquals(1, loyaltyPoints.pointsFor(1_999, false));
    }

    @ParameterizedTest(name = "negative amount {0} is rejected")
    @ValueSource(ints = {-1, -999, -1000, Integer.MIN_VALUE})
    void rejectsNegativeAmount(int amount) {
        IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amount, false));
        assertEquals("amount must not be negative: " + amount, thrown.getMessage());
        assertThrows(IllegalArgumentException.class, () -> loyaltyPoints.pointsFor(amount, true));
    }

    @ParameterizedTest(name = "{0} points = {1}")
    @CsvSource({
        "-1, BRONZE", "0, BRONZE", "1, BRONZE", "999, BRONZE",
        "1000, SILVER", "1001, SILVER", "4999, SILVER",
        "5000, GOLD", "5001, GOLD", "1000000, GOLD"
    })
    void levelBoundaries(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
