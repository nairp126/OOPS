// ReverseString.java — 04-Data-Structures/03-Stacks
// Concept: Using a stack to reverse a sequence
// Module: 04-Data-Structures
//
// A stack reverses order naturally: the last item pushed is the first popped.
// This makes it ideal for reversing strings, checking palindromes, and
// implementing undo functionality.

import java.util.ArrayDeque;
import java.util.Deque;

public class ReverseString {

    // Reverse a string using a stack
    public static String reverse(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        // Push every character onto the stack
        for (char c : s.toCharArray()) {
            stack.push(c);  // push = add to top
        }

        // Pop characters off — they come out in reverse order (LIFO)
        StringBuilder sb = new StringBuilder();
        while (!stack.isEmpty()) {
            sb.append(stack.pop());  // pop = remove from top
        }
        return sb.toString();
    }

    // Check if a string is a palindrome using a stack
    public static boolean isPalindrome(String s) {
        // Normalize: lowercase and remove non-alphanumeric characters
        String clean = s.toLowerCase().replaceAll("[^a-z0-9]", "");
        return clean.equals(reverse(clean));
    }

    public static void main(String[] args) {
        // Reverse examples
        String[] words = {"hello", "Java", "racecar", "12345"};
        System.out.println("Reversals:");
        for (String w : words) {
            System.out.printf("  %-10s → %s%n", w, reverse(w));
        }

        // Palindrome check
        String[] phrases = {
            "racecar",
            "A man a plan a canal Panama",
            "hello",
            "Was it a car or a cat I saw",
        };
        System.out.println("\nPalindrome check:");
        for (String p : phrases) {
            System.out.printf("  %-40s → %s%n",
                "\"" + p + "\"",
                isPalindrome(p) ? "palindrome" : "not a palindrome");
        }
    }
}
