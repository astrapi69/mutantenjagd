package io.github.astrapi69.mutantenjagd.aibug;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class PasswordPolicyTest
{
	private final PasswordPolicy passwordPolicy = new PasswordPolicy();

	@Test
	void acceptsPasswordWithTwelveCharactersDigitAndUpperCase()
	{
		assertTrue(passwordPolicy.accepts("Abcdefghij12", "bob"));
	}

	@Test
	void rejectsPasswordWithElevenCharacters()
	{
		assertFalse(passwordPolicy.accepts("Abcdefghi12", "bob"));
	}

	@Test
	void acceptsLongPassword()
	{
		assertTrue(passwordPolicy.accepts("Abcdefghijklmnopqrstuvwxyz1", "bob"));
	}

	@ParameterizedTest(name = "[{index}] \"{0}\"")
	@NullAndEmptySource
	@ValueSource(strings = { "A1", "Abcdefg1" })
	void rejectsNullEmptyAndShortPasswords(String password)
	{
		assertFalse(passwordPolicy.accepts(password, "bob"));
	}

	@Test
	void rejectsPasswordWithoutDigit()
	{
		assertFalse(passwordPolicy.accepts("Abcdefghijklm", "bob"));
	}

	@Test
	void rejectsPasswordWithoutUpperCase()
	{
		assertFalse(passwordPolicy.accepts("abcdefghij12", "bob"));
	}

	@Test
	void rejectsPasswordContainingUserName()
	{
		assertFalse(passwordPolicy.accepts("XxBobxxxxxx12", "bob"));
	}

	@Test
	void userNameCheckIgnoresCase()
	{
		assertFalse(passwordPolicy.accepts("XxBOBxxxxxx12", "bob"));
		assertFalse(passwordPolicy.accepts("XxbobxxxxxX12", "BOB"));
	}

	@Test
	void acceptsPasswordNotContainingUserName()
	{
		assertTrue(passwordPolicy.accepts("Abcdefghij12", "alice"));
	}

	@Test
	void nullUserNameIsIgnored()
	{
		assertTrue(passwordPolicy.accepts("Abcdefghij12", null));
	}

	@Test
	void emptyUserNameIsIgnored()
	{
		assertTrue(passwordPolicy.accepts("Abcdefghij12", ""));
	}
}
