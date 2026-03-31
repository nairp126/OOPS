/**
 * Module: 04-Data-Structures
 * Concept: Stack — a Last-In, First-Out (LIFO) data structure.
 *
 * Think of a stack of plates: you always add (push) to the top and
 * remove (pop) from the top. The plate you put on last is the first
 * one you take off.
 *
 * Java provides java.util.Stack, but the modern recommendation is to
 * use ArrayDeque as a stack (faster, no legacy overhead). Both are shown here.
 */

import java.util.Stack;
import java.util.ArrayDeque;
import java.util.Deque;

public class StackDemo {

    public static void main(String[] args) {

        // ── 1. BASIC STACK OPERATIONS ─────────────────────────────────────────
        Stack<String> stack = new Stack<>();

        // push() — add an element to the TOP of the stack — O(1)
        stack.push("First");
        stack.push("Second");
        stack.push("Third");   // "Third" is now on top

        System.out.println("Stack after pushes: " + stack);

        // peek() — look at the top element WITHOUT removing it — O(1)
        System.out.println("Top (peek): " + stack.peek());

        // pop() — remove and return the top element — O(1)
        String removed = stack.pop();
        System.out.println("Popped: " + removed);
        System.out.println("Stack after pop: " + stack);

        // isEmpty() and size()
        System.out.println("Is empty? " + stack.isEmpty());
        System.out.println("Size: " + stack.size());

        // ── 2. PRACTICAL EXAMPLE: BRACKET MATCHING ───────────────────────────
        // A classic interview problem: check if brackets are balanced.
        // Algorithm: push every opening bracket; when we see a closing bracket,
        // pop the stack and verify it matches.
        System.out.println("\n--- Bracket Matching ---");
        System.out.println("\"({[]})\" balanced? " + isBalanced("({[]})"));   // true
        System.out.println("\"({[})\"  balanced? " + isBalanced("({[})"));    // false
        System.out.println("\"((()))\" balanced? " + isBalanced("((()))"));   // true
        System.out.println("\"(]\"     balanced? " + isBalanced("(]"));       // false

        // ── 3. MODERN ALTERNATIVE: ArrayDeque as a Stack ─────────────────────
        // ArrayDeque is preferred over Stack in new code (not synchronized, faster).
        Deque<Integer> modernStack = new ArrayDeque<>();

        modernStack.push(10);   // addFirst() under the hood
        modernStack.push(20);
        modernStack.push(30);

        System.out.println("\n--- ArrayDeque as Stack ---");
        System.out.println("Top: " + modernStack.peek());   // 30
        System.out.println("Pop: " + modernStack.pop());    // removes 30
        System.out.println("Remaining: " + modernStack);
    }

    /**
     * Returns true if every opening bracket in the string has a matching
     * closing bracket in the correct order.
     *
     * @param expression the string to check
     * @return true if balanced, false otherwise
     */
    static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();

        for (char ch : expression.toCharArray()) {  // iterate character by character
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);                     // opening bracket → push onto stack
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) return false;  // closing bracket with nothing open

                char top = stack.pop();             // retrieve the last opened bracket

                // verify the closing bracket matches the last opened one
                if ((ch == ')' && top != '(') ||
                    (ch == '}' && top != '{') ||
                    (ch == ']' && top != '[')) {
                    return false;                   // mismatch — not balanced
                }
            }
        }

        // if the stack is empty, every opening bracket was closed
        return stack.isEmpty();
    }
}
