// NumberGuess.java — 01-Basics/03-ControlFlow
// Concept: Nested if/else, boolean expressions, and early return
// Module: 01-Basics
//
// Demonstrates control flow by classifying a number and providing
// feedback — a common pattern in form validation and game logic.

public class NumberGuess {

    // Classify a number into a descriptive category
    public static String classify(int n) {
        if (n < 0) {
            return "negative";          // early return — no need to check further
        } else if (n == 0) {
            return "zero";
        } else if (n % 2 == 0) {
            // % is the modulo operator — remainder after division
            // n % 2 == 0 means n is evenly divisible by 2
            return "positive even";
        } else {
            return "positive odd";
        }
    }

    // Check if a number falls within a range (inclusive on both ends)
    public static boolean inRange(int n, int min, int max) {
        // Compound boolean: both conditions must be true (&&)
        return n >= min && n <= max;
    }

    public static void main(String[] args) {
        // Test classify with a variety of inputs
        int[] samples = {-5, 0, 3, 8, 100};
        for (int n : samples) {
            // String.format builds a formatted string (like printf in C)
            System.out.printf("%4d → %s%n", n, classify(n));
        }

        System.out.println();

        // Test inRange
        int target = 42;
        System.out.println(target + " in [1, 50]?  " + inRange(target, 1, 50));   // true
        System.out.println(target + " in [50, 100]? " + inRange(target, 50, 100)); // false

        // Ternary operator — compact if/else for simple assignments
        String label = (target > 50) ? "high" : "low or equal";
        System.out.println(target + " is " + label);
    }
}
