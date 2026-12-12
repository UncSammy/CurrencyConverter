
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PalindromeCheckerTest {

    PalindromeChecker checker = new PalindromeChecker();

    @Test
    void testIsPalindrome() {
        assertTrue(checker.isPalindrome("radar"));

        assertTrue(checker.isPalindrome("A man, a plan, a canal, Panama"));

        assertFalse(checker.isPalindrome("hello"));

        assertFalse(checker.isPalindrome("openai"));
    }

    @Test
    void testEmptyString() {
        assertTrue(checker.isPalindrome(""));
    }

    @Test
    void testCaseInsensitive() {
        assertTrue(checker.isPalindrome("RaceCar"));
    }

    @Test
    void testSpacesAndPunctuation() {
        assertTrue(checker.isPalindrome("Was it a car or a cat I saw?"));
    }
}
