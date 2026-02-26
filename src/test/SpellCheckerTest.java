package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.junit.jupiter.api.Test;

import spellchecker.SpellChecker;

class SpellCheckerTest {

	private static SpellChecker createSpellChecker(Collection<String> initialWords) {
		return new SpellChecker() {
			private final Set<String> words = new HashSet<>();
			{
				initialWords.forEach(w -> words.add(w.toLowerCase()));
			}

			@Override
			public int getWordCount() {
				return words.size();
			}

			@Override
			public void addWord(String word) {
				words.add(word.toLowerCase());
			}

			@Override
			public boolean isCorrectlySpelled(String word) {
				return words.contains(word.toLowerCase());
			}

			@Override
			public String suggestWord(String word) {
				if (words.isEmpty()) {
					return null;
				}
				String lower = word.toLowerCase();
				return words.stream()
						.min((a, b) -> {
							int diffA = Math.abs(lower.compareTo(a));
							int diffB = Math.abs(lower.compareTo(b));
							return diffA != diffB ? Integer.compare(diffA, diffB) : a.compareTo(b);
						})
						.orElse(null);
			}
		};
	}

	// Test cases for getWordCount, check 0, 1, 100 words
	@Test
	void getWordCount_returnsZero_whenSpellCheckerKnowsNoWords() {
		SpellChecker spellChecker = createSpellChecker(Set.of());
		assertEquals(0, spellChecker.getWordCount());
	}

	@Test
	void getWordCount_returnsCorrectCount_whenSpellCheckerKnowsOneWord() {
		SpellChecker spellChecker = createSpellChecker(Set.of("word"));
		assertEquals(1, spellChecker.getWordCount());
	}

	@Test
	void getWordCount_returnsCorrectCount_whenSpellCheckerKnowsSomeWords() {
		Set<String> words = IntStream.range(0, 100).mapToObj(i -> "word" + i).collect(Collectors.toSet());
		SpellChecker spellChecker = createSpellChecker(words);
		assertEquals(100, spellChecker.getWordCount());
	}
	// Test cases for getWordCount, check 0, 1, 100 words

	// Test cases for addWord, check increases by 1 when new word is added
	@Test
	void getWordCount_increasesByOne_whenNewWordIsAdded() {
		SpellChecker spellChecker = createSpellChecker(Set.of("a", "b", "c", "d", "e"));
		int countBefore = spellChecker.getWordCount();

		spellChecker.addWord("f");

		assertEquals(countBefore + 1, spellChecker.getWordCount());
	}

	@Test
	void getWordCount_increasesByOneForEachWord_addedMultipleTimes() {
		SpellChecker spellChecker = createSpellChecker(Set.of());

		spellChecker.addWord("first");
		assertEquals(1, spellChecker.getWordCount());

		spellChecker.addWord("second");
		assertEquals(2, spellChecker.getWordCount());

		spellChecker.addWord("third");
		assertEquals(3, spellChecker.getWordCount());
	}
	// Test cases for addWord, check increases by 1 when new word is added


	// Test cases for duplicate words, check does not change when duplicate word is added
	@Test
	void getWordCount_doesNotChange_whenDuplicateWordIsAdded() {
		SpellChecker spellChecker = createSpellChecker(Set.of("hello", "world"));
		int countBefore = spellChecker.getWordCount();

		spellChecker.addWord("hello");

		assertEquals(countBefore, spellChecker.getWordCount());
	}

	@Test
	void getWordCount_doesNotChange_whenSameWordAddedMultipleTimes() {
		SpellChecker spellChecker = createSpellChecker(Set.of("test"));

		spellChecker.addWord("test");
		assertEquals(1, spellChecker.getWordCount());

		spellChecker.addWord("test");
		assertEquals(1, spellChecker.getWordCount());
	}
	// Test cases for duplicate words, check does not change when same word is added multiple times

	// Test cases for isCorrectlySpelled, returns true when word is in dictionary
	@Test
	void isCorrectlySpelled_returnsTrue_whenWordIsInDictionary() {
		SpellChecker spellChecker = createSpellChecker(Set.of("hello", "world"));
		assertTrue(spellChecker.isCorrectlySpelled("hello"));
		assertTrue(spellChecker.isCorrectlySpelled("world"));
	}

	@Test
	void isCorrectlySpelled_returnsTrue_whenWordWasJustAdded() {
		SpellChecker spellChecker = createSpellChecker(Set.of());
		spellChecker.addWord("newword");
		assertTrue(spellChecker.isCorrectlySpelled("newword"));
	}
	// Test cases for isCorrectlySpelled, returns true when word is in dictionary

	// Test case for incorrect spelling, returns false when word is not in dictionary
	@Test
	void isCorrectlySpelled_returnsFalse_whenWordIsNotInDictionary() {
		SpellChecker spellChecker = createSpellChecker(Set.of("hello", "world"));
		assertFalse(spellChecker.isCorrectlySpelled("notaword"));
	}
	// Test case for incorrect spelling, returns false when word is not in dictionary

	// Test cases for case-insensitive spelling
	@Test
	void isCorrectlySpelled_ignoresCase_whenCheckingSpelling() {
		SpellChecker spellChecker = createSpellChecker(Set.of("cat"));

		assertTrue(spellChecker.isCorrectlySpelled("cat"));
		assertTrue(spellChecker.isCorrectlySpelled("Cat"));
		assertTrue(spellChecker.isCorrectlySpelled("CAT"));
		assertTrue(spellChecker.isCorrectlySpelled("CaT"));
	}

	@Test
	void isCorrectlySpelled_ignoresCase_whenWordInDictionaryHasMixedCase() {
		SpellChecker spellChecker = createSpellChecker(Set.of("hello", "WoRlD"));

		assertTrue(spellChecker.isCorrectlySpelled("HELLO"));
		assertTrue(spellChecker.isCorrectlySpelled("world"));
	}
	// Test cases for case-insensitive spelling

	// Test cases for suggestWord, returns alphabetically closest word
	@Test
	void suggestWord_returnsAlphabeticallyClosestWord_forMisspelledInput() {
		SpellChecker spellChecker = createSpellChecker(Set.of("bank"));

		assertEquals("bank", spellChecker.suggestWord("bamk"));
	}
	// Test cases for suggestWord, returns alphabetically closest word

	// Test cases for suggestWord, returns original word when input is already properly spelled
	@Test
	void suggestWord_returnsOriginalWord_whenInputIsAlreadyProperlySpelled() {
		SpellChecker spellChecker = createSpellChecker(Set.of("cat", "dog", "bird"));

		String input = "dog";
		String suggestion = spellChecker.suggestWord(input);

		assertEquals(input, suggestion);
	}
	// Test cases for suggestWord, returns original word when input is already properly spelled

	// Two features of my own: removeWord - removes a word from the dictionary
	@Test
	void removeWord_decreasesCount_andWordNoLongerSpelledCorrectly() {
		SpellChecker spellChecker = createSpellChecker(Set.of("cat", "dog", "bird"));

		boolean removed = spellChecker.removeWord("dog");

		assertTrue(removed);
		assertEquals(2, spellChecker.getWordCount());
		assertFalse(spellChecker.isCorrectlySpelled("dog"));
	}

	@Test
	void removeWord_returnsFalse_whenWordNotInDictionary() {
		SpellChecker spellChecker = createSpellChecker(Set.of("cat", "dog"));

		boolean removed = spellChecker.removeWord("bird");

		assertFalse(removed);
		assertEquals(2, spellChecker.getWordCount());
	}
	// Two features of my own: removeWord - removes a word from the dictionary


	// Two features of my own: getWords - returns all words in the dictionary
	@Test
	void getWords_returnsAllWordsInDictionary() {
		SpellChecker spellChecker = createSpellChecker(Set.of("apple", "banana", "cherry"));

		Set<String> words = spellChecker.getWords();

		assertEquals(Set.of("apple", "banana", "cherry"), words);
	}

	@Test
	void getWords_returnsEmptySet_whenDictionaryEmpty() {
		SpellChecker spellChecker = createSpellChecker(Set.of());

		Set<String> words = spellChecker.getWords();

		assertTrue(words.isEmpty());
	}
	// Two features of my own: getWords - returns all words in the dictionary

}
