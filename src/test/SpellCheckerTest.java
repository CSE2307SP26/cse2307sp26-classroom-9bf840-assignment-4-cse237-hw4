package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	// A spellchecker should be able to tell us how many words it currently knows
	// about
	@Test
	void testNumberOfWordsWhenInitialized() {
		// 1. Construct objects to be tested
		SpellChecker checker = new SpellChecker();

		// 2. Call the method being tested
		int words = checker.getNumberOfWords();

		// 3. Use assertions to verify results
		assertEquals(0, words);
	}

	@Test
	void testNumberOfWords() {
		SpellChecker checker = new SpellChecker();
		assertEquals(0, checker.getNumberOfWords());
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
		checker.addWord("dog");
		assertEquals(2, checker.getNumberOfWords());
	}

	// The number of words a spellchecker knows about should go up by one whenever a
	// new word is added
	@Test
	void testAddWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
		checker.addWord("dog");
		assertEquals(2, checker.getNumberOfWords());
		checker.addWord("dragon");
		assertEquals(3, checker.getNumberOfWords());
	}

	// If a word is added that is already contained in the spellchecker, then the
	// number of words contained in the spellchecker should not change
	@Test
	void testAddDuplicateWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
	}

	@Test
	void testAddDuplicateWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
		checker.addWord("dog");
		assertEquals(2, checker.getNumberOfWords());
		checker.addWord("dog");
		assertEquals(2, checker.getNumberOfWords());
	}

	// A spellchecker should be able to accept a properly spelled word and return an
	// indication that it is properly spelled
	@Test
	void testProperlySpelledWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertTrue(checker.isProperlySpelled("cat"));
	}

	// A spellchecker should be able to accept an improperly spelled word and return
	// an indication that it is improperly spelled
	@Test
	void testImproperlySpelledWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertFalse(checker.isProperlySpelled("ccatt"));
	}

	// A spellchecker should ignore case when checking how words are spelled (i.e.
	// "cat" and "CaT" are both properly spelled as long as "cat" (or "Cat" or
	// "caT", etc.) appears in our spellchecker.
	@Test
	void testCaseInsensitiveSpelling() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertTrue(checker.isProperlySpelled("cat"));
		assertTrue(checker.isProperlySpelled("CAT"));
		assertTrue(checker.isProperlySpelled("CaT"));
		assertTrue(checker.isProperlySpelled("cAt"));
	}

	// A spellchecker should be able to recommend a properly spelled word for any
	// String that it is given. In other words, if I were to input the String
	// "bamk", the spell checker could suggest that the word "bank" is properly
	// spelled, meaning that the word "bank" is the alphabetically closest word in
	// the spellchecker to the given String "bamk"
	@Test
	void testRecommendProperlySpelledWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");
		checker.addWord("cat");
		checker.addWord("dog");
		assertEquals("bank", checker.recommendProperlySpelledWord("bamk"));
	}

	// If we ask the spellchecker to suggest a properly spelled word for a String
	// that is already properly spelled, it should simply return the original word.
	@Test
	void testRecommendProperlySpelledWordThatIsAlreadyProperlySpelled() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");
		checker.addWord("cat");
		checker.addWord("dog");
		assertEquals("cat", checker.recommendProperlySpelledWord("cat"));
	}

	// Additional: The number of words a spellchecker knows about should go down by
	// one whenever
	// a new word is removed
	@Test
	void testRemoveWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("dog");
		assertEquals(2, checker.getNumberOfWords());
		checker.removeWord("cat");
		assertEquals(1, checker.getNumberOfWords());
	}

	// Additional: If a word is removed that is not contained in the spellchecker,
	// then the number of words contained in the spellchecker should not change
	@Test
	void testRemoveNonExistentWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("dog");
		assertEquals(2, checker.getNumberOfWords());
		checker.removeWord("dragon");
		assertEquals(2, checker.getNumberOfWords());
	}

}
