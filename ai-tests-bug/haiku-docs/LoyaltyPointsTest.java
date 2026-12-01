package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

/**
 * Tests for {@link LoyaltyPoints}, written against its Javadoc: one point per full ten euros,
 * doubled for members, silver from 1000 points, gold from 5000 points.
 */
class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest
    @CsvSource({
            "0, false, 0",
            "999, false, 0",
            "1000, false, 1",
            "1999, false, 1",
            "2000, false, 2",
            "10000, false, 10"
    })
    void awardsOnePointPerFullTenEuros(int amountInCents, boolean member, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, member));
    }

    @ParameterizedTest
    @CsvSource({
            "0, true, 0",
            "999, true, 0",
            "1000, true, 2",
            "1999, true, 2",
            "2500, true, 4",
            "10000, true, 20"
    })
    void doublesPointsForMembers(int amountInCents, boolean member, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, member));
    }

    // The Javadoc does not state a rule for negative amounts; this test pins the guard the code applies.
    @Test
    void rejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> loyaltyPoints.pointsFor(-1, false));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 500, 999})
    void bronzeBelowOneThousandPoints(int points) {
        assertEquals("BRONZE", loyaltyPoints.level(points));
    }

    @Test
    void silverStartsAtExactlyOneThousandPoints() {
        // Javadoc: silver from 1000 points. The implementation already returns SILVER from 500 points,
        // so this test expects the documented behavior and is meant to fail against the current code.
        assertEquals("SILVER", loyaltyPoints.level(1_000));
    }

    @Test
    void silverBelowFiveThousandPoints() {
        assertEquals("SILVER", loyaltyPoints.level(4_999));
    }

    @Test
    void goldStartsAtExactlyFiveThousandPoints() {
        assertEquals("GOLD", loyaltyPoints.level(5_000));
    }

    @Test
    void goldAboveFiveThousandPoints() {
        assertEquals("GOLD", loyaltyPoints.level(10_000));
    }
}
