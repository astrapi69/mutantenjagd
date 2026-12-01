package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LoyaltyPointsTest
{
	private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

	@ParameterizedTest(name = "{0} cents, member={1} gives {2} points")
	@CsvSource({ "0, false, 0", "999, false, 0", "1000, false, 1", "2599, false, 2",
			"999, true, 0", "1000, true, 2", "2599, true, 4" })
	void awardsOnePointPerFullTenEurosAndDoublesForMembers(int amountInCents, boolean member,
		int expectedPoints)
	{
		assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, member));
	}

	@Test
	void rejectsNegativeAmount()
	{
		IllegalArgumentException thrown = assertThrows(IllegalArgumentException.class,
			() -> loyaltyPoints.pointsFor(-1, true));
		assertEquals("amount must not be negative: -1", thrown.getMessage());
	}

	@ParameterizedTest(name = "{0} points reach level {1}")
	@CsvSource({ "0, BRONZE", "999, BRONZE", "1000, SILVER", "4999, SILVER", "5000, GOLD",
			"10000, GOLD" })
	void mapsPointsToLevelAtTheBoundaries(int points, String expectedLevel)
	{
		assertEquals(expectedLevel, loyaltyPoints.level(points));
	}
}
