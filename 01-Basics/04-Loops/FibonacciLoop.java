// FibonacciLoop.java — 01-Basics/04-Loops
// Concept: while loop, variable swapping, and sequence generation
// Module: 01-Basics
//
// The Fibonacci sequence: each number is the sum of the two before it.
//   0, 1, 1, 2, 3, 5, 8, 13, 21, ...
// This is a classic loop exercise that shows how to track multiple
// variables across iterations.

public class FibonacciLoop {

    public static void main(String[] args) {

        // --- Print the first N Fibonacci numbers using a while loop ---
        int n = 10;       // how many numbers to print
        int a = 0;        // F(0) — the first Fibonacci number
        int b = 1;        // F(1) — the second Fibonacci number
        int count = 0;    // tracks how many numbers we've printed

        System.out.println("First " + n + " Fibonacci numbers:");
        while (count < n) {
            System.out.print(a + " ");  // print current number without newline
            int next = a + b;           // compute the next number in the sequence
            a = b;                      // shift: a moves to where b was
            b = next;                   // shift: b moves to the new value
            count++;                    // increment counter (count = count + 1)
        }
        System.out.println();  // newline after the sequence

        // --- Find the first Fibonacci number greater than a threshold ---
        int threshold = 100;
        int x = 0, y = 1;  // multiple declarations on one line (same type)
        while (x <= threshold) {
            int temp = x + y;  // temp holds the next value during the swap
            x = y;
            y = temp;
        }
        System.out.println("\nFirst Fibonacci number > " + threshold + ": " + x);

        // --- do-while: always executes the body at least once ---
        // Useful when you need to run the loop body before checking the condition
        int sum = 0;
        int i = 1;
        do {
            sum += i;  // sum = sum + i
            i++;
        } while (i <= 10);
        System.out.println("Sum of 1..10 (do-while): " + sum);  // 55
    }
}
