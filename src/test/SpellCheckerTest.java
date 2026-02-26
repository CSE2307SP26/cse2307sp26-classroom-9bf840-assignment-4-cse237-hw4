package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	void countZero() {
		SpellChecker sc = new SpellChecker();
		assertEquals(0, sc.getNumberOfWords());
	}

	@Test
	void addIncreasesCount() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("cat");
		assertEquals(1, sc.getNumberOfWords());
		sc.addWord("dog");
		assertEquals(2, sc.getNumberOfWords());
	}

	@Test
	void duplicateNoChange() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("cat");
		assertEquals(1, sc.getNumberOfWords());
		sc.addWord("cat");
		assertEquals(1, sc.getNumberOfWords());
		sc.addWord("Cat");
		assertEquals(1, sc.getNumberOfWords());
	}

	@Test
	void spelledTrue() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("cat");
		assertTrue(sc.isCorrectlySpelled("cat"));
	}

	@Test
	void spelledFalse() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("cat");
		assertFalse(sc.isCorrectlySpelled("catt"));
		assertFalse(sc.isCorrectlySpelled("dog"));
	}

	@Test
	void ignoresCase() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("cat");
		assertTrue(sc.isCorrectlySpelled("cat"));
		assertTrue(sc.isCorrectlySpelled("Cat"));
		assertTrue(sc.isCorrectlySpelled("CaT"));
		assertTrue(sc.isCorrectlySpelled("CAT"));
	}

	@Test
	void suggestMisspelled() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("bank");
		sc.addWord("band");
		assertEquals("bank", sc.suggest("bamk"));
	}

	@Test
	void suggestCorrect() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("bank");
		assertEquals("bank", sc.suggest("bank"));
		assertEquals("Bank", sc.suggest("Bank"));
	}

	// Custom test case 1: removing a word decreases the count
	@Test
	void removeDecreasesCount() {
		SpellChecker sc = new SpellChecker();
		sc.addWord("cat");
		sc.removeWord("cat");
		assertEquals(0, sc.getNumberOfWords());
	}

	// Custom test case 2: isEmpty is true when empty, which is false after adding a word
	@Test
	void isEmptyWhenEmpty() {
		SpellChecker sc = new SpellChecker();
		assertTrue(sc.isEmpty());
		sc.addWord("cat");
		assertFalse(sc.isEmpty());
	}
}
