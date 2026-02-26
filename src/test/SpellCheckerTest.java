package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	////////////////////
	// REQUIRED TESTS //
	////////////////////
	
	//1. A spellchecker should be able to tell us how many words it currently knows about
	@Test
	void testGetNumberOfWords() {
		SpellChecker checker = new SpellChecker();
		assertEquals(0, checker.getNumberOfWords());
	}

	//2. The number of words should go up by one whenever a new word is added
	@Test
	void testAddWordIncreasesCount() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
	}

	//3. If a word is added that is already contained in the spellchecker, then the number of words contained in the spellchecker should not change
	@Test
	void testAddDuplicateWordDoesNotIncreaseCount() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.addWord("cat");
		assertEquals(1, checker.getNumberOfWords());
	}

	//4. A spellchecker should be able to accept a properly spelled word and return an indication that it is properly spelled
	@Test
	void testCorrectlySpelledWordIsRecognized() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertTrue(checker.isCorrect("cat"));
	}

	//5. A spellchecker should be able to accept an improperly spelled word and return an indication that it is improperly spelled
	@Test
	void testIncorrectlySpelledWordIsNotRecognized() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertFalse(checker.isCorrect("cet"));
	}

	//6. A spellchecker should ignore case when checking how words are spelled (i.e. "cat" and "CaT" are both properly spelled as long as "cat" (or "Cat" or "caT", etc.) appears in our spellchecker.
	@Test
	void testSpellCheckIsCaseInsensitive() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertTrue(checker.isCorrect("CAT"));
		assertTrue(checker.isCorrect("Cat"));
	}

	//7. A spellchecker should be able to recommend a properly spelled word for any String that it is given. In other words, if I were to input the String "bamk", the spell checker could suggest that the word "bank" is properly spelled, meaning that the word "bank" is the alphabetically closest word in the spellchecker to the given String "bamk"
	@Test
	void testSuggestWordForMisspelledInput() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");
		assertEquals("bank", checker.suggestWord("bamk"));
	}

	//8. If we ask the spellchecker to suggest a properly spelled word for a String that is already properly spelled, it should simply return the original word.
	@Test
	void testSuggestWordReturnsOriginalIfCorrect() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		assertEquals("cat", checker.suggestWord("cat"));
	}

	//////////////////
	// ADDTL. TESTS //
	//////////////////
	
	//9. Removing a word should decrease the word count by one
	@Test
	void testRemoveWordDecreasesCount() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.removeWord("cat");
		assertEquals(0, checker.getNumberOfWords());
	}

	//10. Removing a word should cause it to no longer be recognized as correctly spelled
	@Test
	void testRemovedWordIsNoLongerCorrect() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.removeWord("cat");
		assertFalse(checker.isCorrect("cat"));
	}

}
