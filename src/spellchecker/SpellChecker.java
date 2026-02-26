package spellchecker;

import java.util.Set;

public interface SpellChecker {

	int getWordCount();

	void addWord(String word);

	boolean isCorrectlySpelled(String word);

	String suggestWord(String word);

	boolean removeWord(String word);

	Set<String> getWords();
}
