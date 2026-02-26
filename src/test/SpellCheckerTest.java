package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	private SpellChecker checker;

	@Before
	void setup() {
		checker = new SpellChecker();
		checker.addWord("Dog");
		checker.addWord("Cat");
		checker.addWord("Fish");
	}
	

	@Test
	public void testWordCount() {
		int currWordCount = checker.wordCount();
		assertEquals(3, currWordCount);
	}

	@Test 
	public void testForAddedWord() {
		int initWordCount = checker.wordCount();
		checker.addWord("Bird");
		assertEquals(initWordCount + 1, checker.wordCount());
	}

	@Test
	public void testForAddedWordThatAlreadyExistsInSpellChecker() {
		int initWordCount = checker.wordCount();
		checker.addWord("Dog");
		assertEquals(initWordCount, checker.wordCount());
	}

	@Test
	public void testForWordCorrectness() {
		assertTrue(checker.isCorrect("Dog"));
	}

	@Test
	public void testForIncorrectWord() {
		assertFalse(checker.isCorrect("ddkjfjd"));
	}

	@Test
	public void testForDifferentCases() {
		assertTrue(checker.isCorrect("DOG"));
		assertTrue(checker.isCorrect("CaT"));
	}

	@Test
	public void testForRecommendedString() {
		checker.addWord("bank");
		String suggestion = checker.suggest("bamk");
		assertEquals("bank", suggestion);
	}

	@Test
	public void testForWordSuggestionThatIsAlreadyCorrect() {
		String suggestion = checker.suggest("Dog");
		assertEquals("Dog", suggestion);
	}

	@Test
	public void testForRemoveWord() {
		int initWordCount = checker.wordCount();
		checker.removeWord("Dog");
		assertEquals(initWordCount - 1, checker.wordCount());
	}

	@Test
	public void testForEmptyChecker() {
		SpellChecker emptyChecker = new SpellChecker();
		assertTrue(emptyChecker.isEmpty());
	}

}
