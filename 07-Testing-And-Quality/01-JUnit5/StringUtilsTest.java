// StringUtilsTest.java — 07-Testing-And-Quality/01-JUnit5
// Concept: JUnit 5 parameterized tests, assertions, and test lifecycle
// Module: 07-Testing-And-Quality
//
// Demonstrates:
//   @ParameterizedTest — run the same test with multiple inputs
//   @CsvSource        — inline test data as CSV rows
//   @BeforeEach       — setup before each test method
//   assertAll         — group multiple assertions (all run even if one fails)

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;

import static org.junit.jupiter.api.Assertions.*;

class StringUtilsTest {

    // Simple utility class under test (defined inline for self-containment)
    static class StringUtils {
        static String reverse(String s) {
            if (s == null) return null;
            return new StringBuilder(s).reverse().toString();
        }

        static boolean isPalindrome(String s) {
            if (s == null) return false;
            String clean = s.toLowerCase().replaceAll("[^a-z0-9]", "");
            return clean.equals(reverse(clean));
        }

        static String capitalize(String s) {
            if (s == null || s.isEmpty()) return s;
            return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
        }
    }

    @BeforeEach
    void setUp() {
        // Runs before each test — useful for resetting shared state
        System.out.println("--- test starting ---");
    }

    // --- Parameterized test: same logic, multiple inputs ---
    @ParameterizedTest(name = "reverse(\"{0}\") == \"{1}\"")
    @CsvSource({
        "hello,  olleh",
        "Java,   avaJ",
        "a,      a",
        "'',     ''",   // empty string reverses to empty string
    })
    void testReverse(String input, String expected) {
        assertEquals(expected.trim(), StringUtils.reverse(input.trim()));
    }

    // --- Parameterized test with null and empty inputs ---
    @ParameterizedTest
    @NullAndEmptySource
    void testReverseNullAndEmpty(String input) {
        if (input == null) {
            assertNull(StringUtils.reverse(input));
        } else {
            assertEquals("", StringUtils.reverse(input));
        }
    }

    @ParameterizedTest(name = "isPalindrome(\"{0}\") == {1}")
    @CsvSource({
        "racecar,                          true",
        "A man a plan a canal Panama,      true",
        "hello,                            false",
        "Was it a car or a cat I saw,      true",
        "Not a palindrome,                 false",
    })
    void testIsPalindrome(String input, boolean expected) {
        assertEquals(expected, StringUtils.isPalindrome(input));
    }

    @Test
    void testCapitalizeGrouped() {
        // assertAll runs ALL assertions even if some fail — better failure messages
        assertAll("capitalize",
            () -> assertEquals("Hello", StringUtils.capitalize("hello")),
            () -> assertEquals("Hello", StringUtils.capitalize("HELLO")),
            () -> assertEquals("A",     StringUtils.capitalize("a")),
            () -> assertEquals("",      StringUtils.capitalize("")),
            () -> assertNull(           StringUtils.capitalize(null))
        );
    }
}
