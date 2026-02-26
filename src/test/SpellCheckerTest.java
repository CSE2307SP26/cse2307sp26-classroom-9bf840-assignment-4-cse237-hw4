package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker spellChecker;

	@BeforeEach
	void setUp() {
		spellChecker = new SpellChecker();
	}

	// Test 1: A spellchecker should be able to tell us how many words it currently knows about
	@Test
	void testGetWordCount_EmptySpellChecker_ReturnsZero() {
		assertEquals(0, spellChecker.getWordCount(),
			"A new spell checker should have zero words");
	}

	@Test
	void testGetWordCount_WithWords_ReturnsCorrectCount() {
		spellChecker.addWord("cat");
		spellChecker.addWord("dog");
		spellChecker.addWord("bird");

		assertEquals(3, spellChecker.getWordCount(),
			"Spell checker should return correct count of 3 words");
	}

	// Test 2: The number of words should go up by one whenever a new word is added
	@Test
	void testAddWord_NewWord_IncreasesCountByOne() {
		int initialCount = spellChecker.getWordCount();
		spellChecker.addWord("hello");

		assertEquals(initialCount + 1, spellChecker.getWordCount(),
			"Adding a new word should increase word count by exactly 1");
	}

	@Test
	void testAddWord_MultipleNewWords_CountIncreasesCorrectly() {
		spellChecker.addWord("apple");
		assertEquals(1, spellChecker.getWordCount());

		spellChecker.addWord("banana");
		assertEquals(2, spellChecker.getWordCount());

		spellChecker.addWord("cherry");
		assertEquals(3, spellChecker.getWordCount());
	}

	// Test 3: If a word is added that is already contained, count should not change
	@Test
	void testAddWord_DuplicateWord_DoesNotChangeCount() {
		spellChecker.addWord("duplicate");
		int countAfterFirst = spellChecker.getWordCount();

		spellChecker.addWord("duplicate");

		assertEquals(countAfterFirst, spellChecker.getWordCount(),
			"Adding a duplicate word should not change the word count");
	}

	@Test
	void testAddWord_DuplicateWordDifferentCase_DoesNotChangeCount() {
		spellChecker.addWord("Hello");
		int countAfterFirst = spellChecker.getWordCount();

		spellChecker.addWord("hello");

		assertEquals(countAfterFirst, spellChecker.getWordCount(),
			"Adding a duplicate word with different case should not change count");
	}

	// Test 4: Should accept a properly spelled word and indicate it's correct
	@Test
	void testIsCorrectlySpelled_ProperlySpelledWord_ReturnsTrue() {
		spellChecker.addWord("correct");

		assertTrue(spellChecker.isCorrectlySpelled("correct"),
			"A word that exists in the spell checker should be marked as correctly spelled");
	}

	@Test
	void testIsCorrectlySpelled_MultipleCorrectWords_ReturnsTrue() {
		spellChecker.addWord("cat");
		spellChecker.addWord("dog");
		spellChecker.addWord("bird");

		assertTrue(spellChecker.isCorrectlySpelled("cat"));
		assertTrue(spellChecker.isCorrectlySpelled("dog"));
		assertTrue(spellChecker.isCorrectlySpelled("bird"));
	}

	// Test 5: Should accept an improperly spelled word and indicate it's incorrect
	@Test
	void testIsCorrectlySpelled_ImproperlySpelledWord_ReturnsFalse() {
		spellChecker.addWord("correct");

		assertFalse(spellChecker.isCorrectlySpelled("incorect"),
			"A word that doesn't exist in the spell checker should be marked as incorrectly spelled");
	}

	@Test
	void testIsCorrectlySpelled_EmptySpellChecker_ReturnsFalse() {
		assertFalse(spellChecker.isCorrectlySpelled("anyword"),
			"An empty spell checker should mark all words as incorrectly spelled");
	}

	// Test 6: Should ignore case when checking spelling
	@Test
	void testIsCorrectlySpelled_DifferentCase_ReturnsTrue() {
		spellChecker.addWord("cat");

		assertTrue(spellChecker.isCorrectlySpelled("CAT"),
			"Spell checker should ignore case - CAT should match cat");
		assertTrue(spellChecker.isCorrectlySpelled("Cat"),
			"Spell checker should ignore case - Cat should match cat");
		assertTrue(spellChecker.isCorrectlySpelled("cAt"),
			"Spell checker should ignore case - cAt should match cat");
	}

	@Test
	void testIsCorrectlySpelled_MixedCaseStorage_IgnoresCase() {
		spellChecker.addWord("HeLLo");

		assertTrue(spellChecker.isCorrectlySpelled("hello"));
		assertTrue(spellChecker.isCorrectlySpelled("HELLO"));
		assertTrue(spellChecker.isCorrectlySpelled("HeLLo"));
	}

	// Test 7: Should suggest alphabetically closest word
	@Test
	void testSuggestWord_MisspelledWord_ReturnsClosestWord() {
		spellChecker.addWord("bank");
		spellChecker.addWord("book");
		spellChecker.addWord("bond");

		String suggestion = spellChecker.suggestWord("bamk");

		assertEquals("bank", suggestion,
			"'bamk' should suggest 'bank' as the alphabetically closest word");
	}

	@Test
	void testSuggestWord_MultipleWords_ReturnsAlphabeticallyClosest() {
		spellChecker.addWord("apple");
		spellChecker.addWord("application");
		spellChecker.addWord("apply");

		String suggestion = spellChecker.suggestWord("appli");

		assertNotNull(suggestion, "Suggestion should not be null");
		assertTrue(suggestion.equals("application") || suggestion.equals("apple") || suggestion.equals("apply"),
			"Suggestion should be one of the alphabetically close words");
	}

	// Test 8: If word is already correct, return the original word
	@Test
	void testSuggestWord_CorrectlySpelledWord_ReturnsOriginalWord() {
		spellChecker.addWord("correct");
		spellChecker.addWord("other");

		String suggestion = spellChecker.suggestWord("correct");

		assertEquals("correct", suggestion,
			"Suggesting a word for an already correctly spelled word should return the original");
	}

	@Test
	void testSuggestWord_CorrectWordDifferentCase_ReturnsWord() {
		spellChecker.addWord("hello");

		String suggestion = spellChecker.suggestWord("HELLO");

		assertNotNull(suggestion, "Suggestion should not be null");
		assertEquals("hello", suggestion.toLowerCase(),
			"Suggesting for correct word with different case should return a matching word");
	}

	// Additional Feature 1: Spell checker should be able to remove/clear all words
	@Test
	void testClearAllWords_AfterAddingWords_CountBecomesZero() {
		spellChecker.addWord("word1");
		spellChecker.addWord("word2");
		spellChecker.addWord("word3");

		spellChecker.clearAllWords();

		assertEquals(0, spellChecker.getWordCount(),
			"After clearing, spell checker should have zero words");
	}

	@Test
	void testClearAllWords_AfterClearing_PreviousWordsNotRecognized() {
		spellChecker.addWord("temporary");
		assertTrue(spellChecker.isCorrectlySpelled("temporary"));

		spellChecker.clearAllWords();

		assertFalse(spellChecker.isCorrectlySpelled("temporary"),
			"After clearing, previously added words should no longer be recognized");
	}

	// Additional Feature 2: Spell checker should be able to check if it contains a specific word
	@Test
	void testContainsWord_ExistingWord_ReturnsTrue() {
		spellChecker.addWord("exists");
		spellChecker.addWord("another");

		assertTrue(spellChecker.containsWord("exists"),
			"Spell checker should return true for a word that was added");
	}

	@Test
	void testContainsWord_NonExistingWord_ReturnsFalse() {
		spellChecker.addWord("exists");

		assertFalse(spellChecker.containsWord("notexists"),
			"Spell checker should return false for a word that was not added");
	}

	@Test
	void testContainsWord_CaseInsensitive_ReturnsTrue() {
		spellChecker.addWord("Word");

		assertTrue(spellChecker.containsWord("word"),
			"containsWord should be case-insensitive");
		assertTrue(spellChecker.containsWord("WORD"),
			"containsWord should be case-insensitive");
	}
}
