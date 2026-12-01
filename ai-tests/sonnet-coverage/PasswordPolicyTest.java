package io.github.astrapi69.mutantenjagd.ai;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest
{
	private final PasswordPolicy passwordPolicy = new PasswordPolicy();

	@ParameterizedTest(name = "[{index}] password {0} is rejected")
	@NullAndEmptySource
	@ValueSource(strings = { "Abcdefghij1", "Abcdefghijkl", "abcdefghij12", "ABCDEFGHIJ12" })
	void rejectsPasswordsMissingARequirement(String password)
	{
		assertEquals(false, passwordPolicy.accepts(password, "someone"));
	}

	@ParameterizedTest(name = "[{index}] password {0} with user name {1} gives {2}")
	@CsvSource(value = { "Abcdefghij12, someone, true", "Abcdefghij12, , true",
			"Abcdefghij12, '', true", "XXsomeoneXX12, SomeOne, false",
			"XXSOMEONEXX12, someone, false" })
	void checksUserNameAgainstPasswordIgnoringCase(String password, String userName,
		boolean expected)
	{
		assertEquals(expected, passwordPolicy.accepts(password, userName));
	}

	@ParameterizedTest(name = "[{index}] user name null or empty accepts a valid password")
	@NullAndEmptySource
	void acceptsValidPasswordWithoutUserName(String userName)
	{
		assertEquals(true, passwordPolicy.accepts("Abcdefghij12", userName));
	}
}
