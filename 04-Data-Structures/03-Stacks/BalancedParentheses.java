// BalancedParentheses.java — 04-Data-Structures/03-Stacks
// Concept: Classic stack application — bracket matching
// Module: 04-Data-Structures
//
// A stack is perfect for bracket matching because:
//   • When we see an opening bracket, we PUSH it
//   • When we see a closing bracket, we POP and check if it matches
// This mirrors the LIFO (Last In, First Out) nature of nested brackets.

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

public class BalancedParentheses {

    // Map each closing bracket to its expected opening bracket
    private static final Map<Character, Character> PAIRS = Map.of(
        ')', '(',
        ']', '[',
        '}', '{'
    );

    public static boolean isBalanced(String s) {
        // Deque used as a stack (ArrayDeque is faster than Stack class)
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if ("([{".indexOf(c) >= 0) {
                // Opening bracket — push onto the stack
                stack.push(c);
            } else if (PAIRS.containsKey(c)) {
                // Closing bracket — stack must have a matching opener on top
                if (stack.isEmpty() || stack.pop() != PAIRS.get(c)) {
                    return false;  // mismatch or nothing to match against
                }
            }
            // Any other character (letters, digits, spaces) is ignored
        }

        // If the stack is empty, all openers were matched
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        String[] tests = {
            "()",
            "()[]{}",
            "(]",
            "([)]",
            "{[]}",
            "(((",
            "",
            "int[] arr = new int[]{1, 2, 3};",
            "if (x > 0) { return (x * (x + 1)); }",
        };

        System.out.println("Balanced parentheses checker:");
        for (String t : tests) {
            System.out.printf("  %-40s → %s%n", "\"" + t + "\"",
                              isBalanced(t) ? "✓ balanced" : "✗ unbalanced");
        }
    }
}
