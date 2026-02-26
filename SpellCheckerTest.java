import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

    @Test
    void test1(){
        SpellChecker checker = new SpellChecker();
        int words = checker.getNumberOfWords();
        assertEquals(0,words);
    }

    @Test
    void test2(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        int words = checker.getNumberOfWords();
        assertEquals(1,words);
    }

    @Test
    void test3(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        checker.addWord("cat");
        int words = checker.getNumberOfWords();
        assertEquals(1,words);
    }

    @Test
    void test4(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        boolean spelledCorrectly = checker.checkSpelling("cat");
        assertEquals(true, spelledCorrectly);
    }

    @Test
    void test5(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        boolean spelledCorrectly = checker.checkSpelling("dog");
        assertEquals(false, spelledCorrectly);
    }

    @Test
    void test6(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        boolean spelledCorrectly = checker.checkSpelling("CaT");
        assertEquals(true, spelledCorrectly);
    }

    @Test
    void test7(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        String suggestion = checker.giveSuggestion("car");
        assertEquals("cat", suggestion);
    }

    @Test
    void test8(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        String suggestion = checker.giveSuggestion("cat");
        assertEquals("cat", suggestion);
    }

    //New Feature: Autocomplete - fills in an uncompleted word with the first matching word in the word bank
    @Test
    void test9(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        String autocomplete = checker.autocomplete("ca");
        assertEquals("cat", autocomplete);
    }

    //If the word is not in the word bank, and no words match the rest of the word (no deletions allowed), the method will return the original string
    void test10(){
        SpellChecker checker = new SpellChecker();
        checker.addWord("cat");
        String autocomplete = checker.autocomplete("car");
        assertEquals("car", autocomplete);
    }

}