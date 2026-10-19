/**
 * StringHelper: Extension Exercise
 *
 * Practice methods with String parameters, return values,
 * and methods calling other methods.
 * Complete each method, then run MethodsTest.java to check your work.
 */
public class StringHelper {

    /**
     * Return the number of vowels (a, e, i, o, u) in the given string.
     * Count both uppercase and lowercase.
     * Example: countVowels("Hello World") returns 3
     * Example: countVowels("AEIOU") returns 5
     */
    public static int countVowels(String text) {
        // TODO
        return 0;
    }

    /**
     * Return true if the string is a palindrome (reads the same forwards and backwards).
     * Ignore case: "Racecar" is a palindrome.
     * Example: isPalindrome("racecar") returns true
     * Example: isPalindrome("hello") returns false
     */
    public static boolean isPalindrome(String text) {
        // TODO
        return false;
    }

    /**
     * Return the string with the first letter of each word capitalised
     * and all other letters in lowercase. Words are separated by spaces.
     * Characters that are not letters (digits, punctuation) stay as they are.
     * Hint: Character.toUpperCase(c) and Character.toLowerCase(c) do this safely.
     * Example: toTitleCase("hello world") returns "Hello World"
     * Example: toTitleCase("jAVA IS FUN") returns "Java Is Fun"
     * Example: toTitleCase("2 cats, 3 dogs") returns "2 Cats, 3 Dogs"
     */
    public static String toTitleCase(String text) {
        // TODO
        return "";
    }

    /**
     * Return a "masked" version of the string where all characters
     * except the last 4 are replaced with '*'.
     * If the string has 4 or fewer characters, return it unchanged.
     * Example: maskString("1234567890") returns "******7890"
     * Example: maskString("AB") returns "AB"
     */
    public static String maskString(String text) {
        // TODO
        return "";
    }

    /**
     * Return a summary of the string with its length, vowel count, and
     * whether it is a palindrome.
     * Format: "[text] has [n] chars, [v] vowels, palindrome: [true/false]"
     * Example: summarize("racecar") returns "racecar has 7 chars, 3 vowels, palindrome: true"
     *
     * Hint: call countVowels and isPalindrome inside this method.
     */
    public static String summarize(String text) {
        // TODO: Use your other methods here!
        return "";
    }
}
