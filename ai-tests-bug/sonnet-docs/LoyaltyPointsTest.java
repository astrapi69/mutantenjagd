package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class LoyaltyPointsTest
{
	private final LoyaltyPoints loyaltyPoints = new LoyaltyPoints();

	@ParameterizedTest(name = "{0}")
	@CsvSource({ "zero amount,0,0", "just below ten euros,999,0", "exactly ten euros,1000,1",
			"just below twenty euros,1999,1", "twenty euros,2000,2", "hundred euros,10000,10" })
	void givesOnePointPerFullTenEuros(String caseName, int amountInCents, int expectedPoints)
	{
		assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, false));
	}

	@ParameterizedTest(name = "{0}")
	@CsvSource({ "zero amount,0,0", "just below ten euros,999,0", "exactly ten euros,1000,2",
			"just below twenty euros,1999,2", "hundred euros,10000,20" })
	void membersGetDoublePoints(String caseName, int amountInCents, int expectedPoints)
	{
		assertEquals(expectedPoints, loyaltyPoints.pointsFor(amountInCents, true));
	}

	@Test
	void rejectsNegativeAmount()
	{
		assertThrows(IllegalArgumentException.class, () -> loyaltyPoints.pointsFor(-1, false));
		assertThrows(IllegalArgumentException.class, () -> loyaltyPoints.pointsFor(-1, true));
	}

	@ParameterizedTest(name = "{0} points")
	@CsvSource({ "0,BRONZE", "1,BRONZE", "499,BRONZE", "500,BRONZE", "999,BRONZE",
			"1000,SILVER", "1001,SILVER", "4999,SILVER", "5000,GOLD", "5001,GOLD",
			"100000,GOLD" })
	void levelFollowsPointThresholds(int points, String expectedLevel)
	{
		assertEquals(expectedLevel, loyaltyPoints.level(points));
	}
}
