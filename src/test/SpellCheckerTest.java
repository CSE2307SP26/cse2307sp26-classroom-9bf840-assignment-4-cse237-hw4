package test;

import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

import main.SpellChecker;

class SpellCheckerTest {

	@Test
	void test() {
		SpellChecker checker = new SpellChecker();
		int words = checker.getNumberOfWords();
		assertEquals(0, words);
	}

	@Test
	void testAddWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		int words = checker.getNumberOfWords();
		assertEquals(1, words);
	}
	
	@Test
	void testAddDuplicateWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.addWord("hello");
		int words = checker.getNumberOfWords();
		assertEquals(1, words);
	}

	@Test
	void testProperlySpelledWordReturnTrue() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		boolean result = checker.isProperlySpelled("hello");
		assertTrue(result);
	}

	@Test
	void testMisspelledWordReturnFalse() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		boolean result = checker.isProperlySpelled("hallo");
		assertFalse(result);
	}

	@Test
	void testIgnoreCase() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		boolean result = checker.isProperlySpelled("HellO");
		assertTrue(result);
	}

	@Test
	void testRecommandCloestWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("bank");
		String result = checker.recommandCloestWord("bamk");
		assertEquals("bank", result);
	}

	@Test
	void testSuggestedWordsWithStrings() {
		SpellChecker checker = new SpellChecker();
    	checker.addWord("bank");
    	String result = checker.recommandCloestWord("ban");
    	assertEquals("bank", result);
	}

	@Test
	void testRemoveWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.removeWord("hello");
		int words = checker.getNumberOfWords();
		assertEquals(0, words);
	}

	@Test
	void testRemoveDifferentWord() {
		SpellChecker checker = new SpellChecker();
		checker.addWord("hello");
		checker.removeWord("hallo");
		int words = checker.getNumberOfWords();
		assertEquals(1, words);
	}

}
