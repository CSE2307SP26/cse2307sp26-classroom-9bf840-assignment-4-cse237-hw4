package test;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;

class SpellCheckerTest {

	private SpellChecker checker;

	@Before
	public void setup() {
		checker = new SpellChecker();
		checker.addWord("burger");
	}
	
	//A spellchecker should be able to tell us how many words it currently knows about
	@Test
	public void testGetNumberOfWords() {
		//1. Create the object to be tested
		//done in setup
		//2. Call the method being tested
		int wordCount = checker.getNumberOfWords();

		//3. Use assertions to validate
		assertEquals(1, wordCount);
	}

	//The number of words a spellchecker knows about should go up by one whenever a new word is added
	@Test
	public void testAddWord() {
		int wordCount = checker.getNumberOfWords();
		assertEquals(1, wordCount);

		checker.addWord("computer");
		wordCount = checker.getNumberOfWords();
		assertEquals(2, wordCount);
	}

	//If a word is added that is already contained in the spellchecker, then the number of words contained in the spellchecker should not change
	@Test
	public void testAddExistingWord() {
		int wordCount = checker.getNumberOfWords();
		assertEquals(1, wordCount);

		checker.addWord("computer");
		assertEquals(2, wordCount);

		checker.addWord("computer");
		assertEquals(2, wordCount);
	}

	//A spellchecker should be able to accept a properly spelled word and return an indication that it is properly spelled
	@Test
	public void testSpellCheckCorrect() {
		boolean spelledCorrect = checker.spellCheck("burger");
		assertTrue(spelledCorrect);
	}

	//A spellchecker should be able to accept an improperly spelled word and return an indication that it is improperly spelled
	@Test
	public void testSpellCheckIncorrect() {
		boolean spelledCorrect = checker.spellCheck("borger");
		assertFalse(spelledCorrect);
	}

	//A spellchecker should ignore case when checking how words are spelled (i.e. "cat" and "CaT" are both properly spelled as long as "cat" (or "Cat" or "caT", etc.) appears in our spellchecker.
	@Test
	public void testSpellCheckCasing() {
		boolean spelledCorrect = checker.spellCheck("bUrGeR");
		assertTrue(spelledCorrect);
	}

	//A spellchecker should be able to recommend a properly spelled word for any String that it is given. In other words, if I were to input the String "bamk", the spell checker could suggest that the word "bank" is properly spelled, meaning that the word "bank" is the alphabetically closest word in the spellchecker to the given String "bamk"
	@Test
	public void testSpellingSuggestion() {
		String suggestion = checker.spellingSuggestion("borger");
		assertEquals("burger", suggestion);
	}

	//If we ask the spellchecker to suggest a properly spelled word for a String that is already properly spelled, it should simply return the original word.
	@Test
	public void testSpellingSuggestionCorrectWord() {
		String suggestion = checker.spellingSuggestion("burger");
		assertEquals("burger", suggestion);
	}

	//Custom test 1
	@Test
	public void testSpellingSuggestionSpaceDelete() {
		String suggestion = checker.spellingSuggestion("bur ger");
		assertEquals("burger", suggestion);
	}

	//Custom test 2
	@Test
	public void testGibberishGivesNoSuggestion() {
		String suggestion = checker.spellingSuggestion("webfidsbuisdbifuabdfvuaerfib");
		assertEquals("N/A", suggestion);
	}

}
