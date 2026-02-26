package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker spellChecker;

	@BeforeEach
	public void setUp() {
		spellChecker = new SpellChecker();
	}

	// 1. A spellchecker should be able to tell us how many words it currently knows about
	@Test
	void testNumberOfWordsEmpty() {
		// 1. Create necessary objects
		int expectedWords = 0;
		// 2. Call the method being tested
		int words = spellChecker.getNumberOfWords();
		// 3. Use assertions to validate the result
		assertEquals(expectedWords, words);
	}

	// 2. The number of words should go up by one whenever a new word is added
	@Test
	void testNumberOfWordsNonEmpty() {
		// 1. Create necessary objects
		int expectedWords = 1;
		// 2. Call the methods being tested
		spellChecker.addWord("hello");
		int words = spellChecker.getNumberOfWords();
		// 3. Use assertions to validate the result
		assertEquals(expectedWords, words);
	}

	// 3. If a duplicate word is added, the count should not change
	@Test
	void testDuplicateWordCount() { 
		// 1. Create necessary objects
		int expectedWords = 1;
		// 2. Call the methods being tested
		spellChecker.addWord("hello");
		spellChecker.addWord("hello");
		int words = spellChecker.getNumberOfWords();
		// 3. Use assertions to validate the result
		assertEquals(expectedWords, words);
	}

	@Test
	void testIndicationOfProperlySpelledWord() { 
		// 1. Create necessary objects
		boolean expectedIsProperlySpelled = true;
		// 2. Call the methods being tested
		// my interpretation: we shouldn't necessarilly have to add the word to the spellchecker to see if it's properly spelled
		// this runs for many of the other tests' logic
		boolean isProperlySpelled = spellChecker.isProperlySpelled("hello"); 
		// 3. Use assertions to validate the result
		assertEquals(expectedIsProperlySpelled, isProperlySpelled);
	}

	@Test
	void testIndicationOfImproperlySpelledWord() {
		// 1. Create necessary objects
		boolean expectedIsProperlySpelled = false;
		// 2. Call the methods being tested
		boolean isProperlySpelled = spellChecker.isProperlySpelled("exomple");
		// 3. Use assertions to validate the result
		assertEquals(expectedIsProperlySpelled, isProperlySpelled);
	}

	@Test
	void testIgnoreCaseOfProperlySpelledWords() {
		// 1. Create necessary objects
		boolean expectedIsProperlySpelled = true;
		// 2. Call the methods being tested
		boolean isProperlySpelled = spellChecker.isProperlySpelled("HELLO");
		// 3. Use assertions to validate the result
		assertEquals(expectedIsProperlySpelled, isProperlySpelled);
	}

	@Test
	void testRecommendProperlySpelledWord() {
		// 1. Create necessary objects
		String expectedRecommendedWord = "bank";
		// 2. Call the methods being tested
		String recommendedWord = spellChecker.recommendProperlySpelledWord("bamk");
		// 3. Use assertions to validate the result
		assertEquals(expectedRecommendedWord, recommendedWord);
	}

	@Test
	void testReturnOriginalWordForProperlySpelledWord() {
		// 1. Create necessary objects
		String expectedRecommendedWord = "bank";
		// 2. Call the methods being tested
		String recommendedWord = spellChecker.recommendProperlySpelledWord("bank");
		// 3. Use assertions to validate the result
		assertEquals(expectedRecommendedWord, recommendedWord);
	}

	// 9. Custom feature: Removing a word should decrease the count and the word should no longer be recognized
	@Test
	void testRemoveWordDecreasesCountAndIsNoLongerRecognized() {
		// 1. Create necessary objects
		int expectedWords = 1;
		// 2. Call the methods being tested (test as well)
		spellChecker.addWord("hello");
		assertEquals(expectedWords, spellChecker.getNumberOfWords());
		// 3. Reassign variables
		expectedWords = 0;
		// 2. Call the methods being tested (test as well)
		spellChecker.removeWord("hello");
		assertEquals(expectedWords, spellChecker.getNumberOfWords());
	}

	// 10. Custom feature: Personalized Dictionary Management
	// The ability to add user-defined words (such as proper nouns, technical jargon, acronyms, or personal slang) 
	// to a custom dictionary to prevent them from being consistently flagged as errors. 
	@Test
	void testCustomDictionaryManagement() {
		// 1. Create necessary objects
		boolean properlySpelledWord = true;
		// 2. Call the methods being tested
		String recommendedWord = spellChecker.addWordToCustomDictionary("Onda"); // functionally the same as adding it to the original spellchecker
		boolean isProperlySpelled = spellChecker.isProperlySpelled("Onda");
		// 3. Use assertions to validate the result
		assertEquals(properlySpelledWord, isProperlySpelled);
	}

}
