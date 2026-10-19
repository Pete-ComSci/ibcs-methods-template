import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Auto-grading tests for Methods & Modularization exercises.
 * DO NOT MODIFY THIS FILE.
 */
public class MethodsTest {

    // ===== RefactorGrades Tests =====

    @Test
    void refactor_calculateAverage() {
        int[] grades = {85, 92, 78, 95, 88};
        assertEquals(87.6, RefactorGrades.calculateAverage(grades), 0.01,
            "Average of {85, 92, 78, 95, 88} should be 87.6");
    }

    @Test
    void refactor_calculateAverage_single() {
        int[] grades = {100};
        assertEquals(100.0, RefactorGrades.calculateAverage(grades), 0.01,
            "Average of {100} should be 100.0");
    }

    @Test
    void refactor_findMax() {
        int[] grades = {85, 92, 78, 95, 88};
        assertEquals(95, RefactorGrades.findMax(grades),
            "Max of {85, 92, 78, 95, 88} should be 95");
    }

    @Test
    void refactor_findMax_firstElement() {
        int[] arr = {99, 10, 20};
        assertEquals(99, RefactorGrades.findMax(arr),
            "Max of {99, 10, 20} should be 99");
    }

    @Test
    void refactor_findMin() {
        int[] grades = {85, 92, 78, 95, 88};
        assertEquals(78, RefactorGrades.findMin(grades),
            "Min of {85, 92, 78, 95, 88} should be 78");
    }

    @Test
    void refactor_searchStudent_found() {
        String[] names = {"Alice", "Bob", "Charlie"};
        assertEquals(1, RefactorGrades.searchStudent(names, "Bob"),
            "Searching for 'Bob' should return index 1");
    }

    @Test
    void refactor_searchStudent_caseInsensitive() {
        String[] names = {"Alice", "Bob", "Charlie"};
        assertEquals(0, RefactorGrades.searchStudent(names, "alice"),
            "Search should be case-insensitive");
    }

    @Test
    void refactor_searchStudent_notFound() {
        String[] names = {"Alice", "Bob", "Charlie"};
        assertEquals(-1, RefactorGrades.searchStudent(names, "Zara"),
            "Searching for non-existent name should return -1");
    }

    // ===== TemperatureConverter Tests =====

    @Test
    void temp_celsiusToFahrenheit_freezing() {
        assertEquals(32.0, TemperatureConverter.celsiusToFahrenheit(0), 0.01,
            "0C should be 32F");
    }

    @Test
    void temp_celsiusToFahrenheit_boiling() {
        assertEquals(212.0, TemperatureConverter.celsiusToFahrenheit(100), 0.01,
            "100C should be 212F");
    }

    @Test
    void temp_fahrenheitToCelsius_freezing() {
        assertEquals(0.0, TemperatureConverter.fahrenheitToCelsius(32), 0.01,
            "32F should be 0C");
    }

    @Test
    void temp_fahrenheitToCelsius_boiling() {
        assertEquals(100.0, TemperatureConverter.fahrenheitToCelsius(212), 0.01,
            "212F should be 100C");
    }

    @Test
    void temp_isBelowFreezing() {
        assertTrue(TemperatureConverter.isBelowFreezing(-5),
            "-5C should be below freezing");
        assertFalse(TemperatureConverter.isBelowFreezing(10),
            "10C should not be below freezing");
    }

    @Test
    void temp_getCategory() {
        assertEquals("Freezing", TemperatureConverter.getCategory(-10));
        assertEquals("Cold", TemperatureConverter.getCategory(5));
        assertEquals("Comfortable", TemperatureConverter.getCategory(20));
        assertEquals("Hot", TemperatureConverter.getCategory(35));
    }

    // ===== StringHelper Tests =====

    @Test
    void string_countVowels() {
        assertEquals(3, StringHelper.countVowels("Hello World"),
            "\"Hello World\" has 3 vowels (e, o, o)");
    }

    @Test
    void string_countVowels_allVowels() {
        assertEquals(5, StringHelper.countVowels("AEIOU"),
            "\"AEIOU\" has 5 vowels");
    }

    @Test
    void string_countVowels_none() {
        assertEquals(0, StringHelper.countVowels("xyz"),
            "\"xyz\" has 0 vowels");
    }

    @Test
    void string_isPalindrome_true() {
        assertTrue(StringHelper.isPalindrome("racecar"),
            "\"racecar\" is a palindrome");
    }

    @Test
    void string_isPalindrome_caseInsensitive() {
        assertTrue(StringHelper.isPalindrome("Racecar"),
            "\"Racecar\" should be a palindrome (case-insensitive)");
    }

    @Test
    void string_isPalindrome_false() {
        assertFalse(StringHelper.isPalindrome("hello"),
            "\"hello\" is not a palindrome");
    }

    @Test
    void string_toTitleCase() {
        assertEquals("Hello World", StringHelper.toTitleCase("hello world"));
    }

    @Test
    void string_toTitleCase_mixed() {
        assertEquals("Java Is Fun", StringHelper.toTitleCase("jAVA IS FUN"));
    }

    @Test
    void string_toTitleCase_keepsNonLetters() {
        assertEquals("2 Cats, 3 Dogs", StringHelper.toTitleCase("2 cats, 3 dogs"),
            "digits and punctuation must not change");
    }

    @Test
    void string_maskString_long() {
        assertEquals("******7890", StringHelper.maskString("1234567890"));
    }

    @Test
    void string_maskString_short() {
        assertEquals("AB", StringHelper.maskString("AB"),
            "Strings with 4 or fewer characters should not be masked");
    }

    @Test
    void string_summarize() {
        String result = StringHelper.summarize("racecar");
        assertEquals("racecar has 7 chars, 3 vowels, palindrome: true", result);
    }

    // ===== MathUtils Tests =====

    @Test
    void math_isPrime() {
        assertTrue(MathUtils.isPrime(2), "2 is prime");
        assertTrue(MathUtils.isPrime(7), "7 is prime");
        assertTrue(MathUtils.isPrime(13), "13 is prime");
        assertFalse(MathUtils.isPrime(1), "1 is not prime");
        assertFalse(MathUtils.isPrime(4), "4 is not prime");
        assertFalse(MathUtils.isPrime(9), "9 is not prime");
    }

    @Test
    void math_gcd() {
        assertEquals(4, MathUtils.gcd(12, 8), "GCD of 12 and 8 is 4");
        assertEquals(5, MathUtils.gcd(15, 5), "GCD of 15 and 5 is 5");
        assertEquals(1, MathUtils.gcd(7, 3), "GCD of 7 and 3 is 1");
    }

    @Test
    void math_everyOther() {
        assertArrayEquals(new int[]{10, 30, 50}, MathUtils.everyOther(new int[]{10, 20, 30, 40, 50}));
    }

    @Test
    void math_everyOther_single() {
        assertArrayEquals(new int[]{42}, MathUtils.everyOther(new int[]{42}));
    }

    @Test
    void math_countPrimes() {
        assertEquals(4, MathUtils.countPrimes(10),
            "Primes up to 10: 2, 3, 5, 7 = 4");
        assertEquals(8, MathUtils.countPrimes(20),
            "Primes up to 20: 2, 3, 5, 7, 11, 13, 17, 19 = 8");
    }

    @Test
    void math_isSorted_true() {
        assertTrue(MathUtils.isSorted(new int[]{1, 3, 5, 7}));
    }

    @Test
    void math_isSorted_false() {
        assertFalse(MathUtils.isSorted(new int[]{1, 5, 3, 7}));
    }

    @Test
    void math_isSorted_empty() {
        assertTrue(MathUtils.isSorted(new int[]{}),
            "Empty array is sorted");
    }

    @Test
    void math_range() {
        assertEquals(8, MathUtils.range(new int[]{3, 7, 1, 9, 4}),
            "Range of {3, 7, 1, 9, 4} = 9 - 1 = 8");
    }
}
