package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	//Test 1: Test the number of words in the list 
	@Test
	void TestNumberOfWords() {
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		checker.addWord("dog");
		int words = checker.getNumberofWords();
		assertEquals(2, words);
	}

	//Test 2: Counter should increase by 1 when a word is added to the list
	@Test 
	void TestAddWord() {
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		int words = checker.getNumberofWords();
		assertEquals(1, words);
	}

	//Test 3: Counter does not add 1 if word is a duplicate
	@Test 
	void TestAddDuplicateWord() {
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		checker.addWord("cat");
		int words = checker.getNumberofWords();
		assertEquals(1, words);
	}

	//Test 4: Properly checks if checker knows a proper spelled word
	@Test 
	void spellCheckProperWord() {
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		boolean result = checker.spellCheck("cat");
		assertTrue(result);
	}

	//Test 5: Properly checks if checker knows a misspelled word
	@Test 
	void spellCheckMisspelledWord() {
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		boolean result = checker.spellCheck("catt");
		assertFalse(result);
	}

	//Test 6: Properly checks if checker knows a word with different case
	@Test 
	void spellCheckDifferentCase() {
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		boolean result = checker.spellCheck("caT");
		assertTrue(result);
	} 

	//Test 7: Recommend correct words when a misspelled word is checked
	@Test
	void recommendCorrectWord(){
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		checker.addWord("cut");
		List<String> recommendations = checker.spellCheck("catt");
		assertTrue(recommendations.contains("cat"));
		assertTrue(recommendations.contains("cut"));
	} 

	//Test 8: Check if it returns the original word if it is spelled correctly
	@Test
	void returnOriginalWord(){
		SpellChecker checker = new SpellChecker(); 
		checker.addWord("cat");
		String result = checker.spellCheck("cat");
		assertEquals("cat", result);
	}

	//Test 9: (Additional Test) Check if counter decreases when word is removed 
	@Test
	void TestRemoveWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		checker.removeWord("cat");
		int words = checker.getNumberofWords();
		assertEquals(0, words);
	}

	//Test 10: (Additional Test) Should return false if trying to remove a word that is not in the list
	@Test 
	void TestRemoveNonexistentWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("cat");
		boolean result = checker.removeWord("dog");
		assertFalse(result);
	}
}
