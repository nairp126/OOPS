// MultiplicationTable.java — 01-Basics/04-Loops
// Concept: Nested for loops and formatted output
// Module: 01-Basics
//
// A multiplication table is the classic nested-loop exercise.
// The outer loop controls the row; the inner loop controls the column.

public class MultiplicationTable {

    public static void main(String[] args) {

        int size = 9;  // print a 9×9 table

        // Print column headers
        System.out.print("   ");  // indent for the row labels
        for (int col = 1; col <= size; col++) {
            System.out.printf("%4d", col);  // %4d = right-aligned integer in 4 chars
        }
        System.out.println();
        System.out.println("   " + "----".repeat(size));  // separator line

        // Outer loop: each iteration prints one full row
        for (int row = 1; row <= size; row++) {
            System.out.printf("%3d|", row);  // row label with a pipe separator

            // Inner loop: each iteration prints one cell in the current row
            for (int col = 1; col <= size; col++) {
                System.out.printf("%4d", row * col);  // the product
            }
            System.out.println();  // move to the next line after each row
        }

        // --- break and continue ---
        System.out.println("\nSkipping multiples of 3 up to 15:");
        for (int i = 1; i <= 15; i++) {
            if (i % 3 == 0) {
                continue;  // skip this iteration — jump back to the loop condition
            }
            System.out.print(i + " ");
        }
        System.out.println();

        System.out.println("\nStop at first multiple of 7 above 10:");
        for (int i = 1; i <= 50; i++) {
            if (i > 10 && i % 7 == 0) {
                System.out.println("Found: " + i);
                break;  // exit the loop immediately
            }
        }
    }
}
