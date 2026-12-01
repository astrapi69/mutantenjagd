package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} cents for a non-member gives {1} points")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 1",
        "1999, 1",
        "2000, 2",
        "10000, 10",
        "123456, 123"
    })
    void onePointPerFullTenEuros(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, false));
    }

    @ParameterizedTest(name = "{0} cents for a member gives {1} points")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 2",
        "1999, 2",
        "2000, 4",
        "10000, 20",
        "123456, 246"
    })
    void membersGetDoublePoints(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, true));
    }

    @Test
    void rejectsNegativeAmount() {
        assertThrows(IllegalArgumentException.class, () -> loyaltyPoints.pointsFor(-1, false));
    }

    @ParameterizedTest(name = "{0} points is level {1}")
    @CsvSource({
        "0, BRONZE",
        "1, BRONZE",
        "500, BRONZE",
        "999, BRONZE",
        "1000, SILVER",
        "1001, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "5001, GOLD",
        "100000, GOLD"
    })
    void levelFollowsDocumentedThresholds(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }

    @Test
    void silverStartsAtExactlyOneThousandPoints() {
        assertEquals("BRONZE", loyaltyPoints.level(999));
        assertEquals("SILVER", loyaltyPoints.level(1_000));
    }

    @Test
    void goldStartsAtExactlyFiveThousandPoints() {
        assertEquals("SILVER", loyaltyPoints.level(4_999));
        assertEquals("GOLD", loyaltyPoints.level(5_000));
    }
}
