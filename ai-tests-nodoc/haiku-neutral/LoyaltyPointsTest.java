package io.github.astrapi69.mutantenjagd.ainodoc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("LoyaltyPoints")
class LoyaltyPointsTest {

    private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

    @ParameterizedTest(name = "{0} ct earns {1} points for a non-member")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 1",
        "1999, 1",
        "2000, 2",
        "123456, 123"
    })
    void earnsOnePointPerFullThousandCents(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, false));
    }

    @ParameterizedTest(name = "{0} ct earns {1} points for a member")
    @CsvSource({
        "0, 0",
        "999, 0",
        "1000, 2",
        "1999, 2",
        "2000, 4",
        "123456, 246"
    })
    void doublesThePointsForMembers(int amountInCents, int expectedPoints) {
        assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, true));
    }

    @ParameterizedTest(name = "amount {0} ct is rejected as negative")
    @ValueSource(ints = {-1, Integer.MIN_VALUE})
    void rejectsNegativeAmountAndNamesTheValue(int amountInCents) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
            () -> loyaltyPoints.pointsFor(amountInCents, false));
        assertEquals("amount must not be negative: " + amountInCents, exception.getMessage());
    }

    @Test
    void doublesTheLargestPossibleAmountForMembersWithoutOverflow() {
        assertEquals(4_294_966, loyaltyPoints.pointsFor(Integer.MAX_VALUE, true));
    }

    @ParameterizedTest(name = "{0} points are at level {1}")
    @CsvSource({
        "0, BRONZE",
        "499, BRONZE",
        "500, SILVER",
        "4999, SILVER",
        "5000, GOLD",
        "100000, GOLD"
    })
    void mapsPointsToTheLevelReachedAtThatThreshold(int points, String expectedLevel) {
        assertEquals(expectedLevel, loyaltyPoints.level(points));
    }
}
