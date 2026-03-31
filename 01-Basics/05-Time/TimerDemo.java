// TimerDemo.java — 01-Basics/05-Time
// Concept: System.currentTimeMillis() and System.nanoTime() for benchmarking
// Module: 01-Basics
//
// Before java.time, developers used System.currentTimeMillis() to measure
// elapsed wall-clock time.  System.nanoTime() is better for benchmarking
// because it has higher resolution and is not affected by clock adjustments.

public class TimerDemo {

    // Compute the sum of integers from 1 to n — used as a workload to time
    public static long sumTo(int n) {
        long total = 0;
        for (int i = 1; i <= n; i++) {
            total += i;  // accumulate the sum
        }
        return total;
    }

    public static void main(String[] args) throws InterruptedException {

        // --- System.currentTimeMillis(): wall-clock time in milliseconds ---
        long wallStart = System.currentTimeMillis();  // milliseconds since Unix epoch
        Thread.sleep(50);                             // pause for ~50 ms
        long wallEnd = System.currentTimeMillis();
        System.out.println("Wall-clock elapsed: " + (wallEnd - wallStart) + " ms");

        // --- System.nanoTime(): high-resolution timer for benchmarking ---
        // nanoTime() is NOT related to the calendar — only use it for elapsed time
        int n = 10_000_000;  // underscore separators improve readability of large numbers
        long nanoStart = System.nanoTime();
        long result = sumTo(n);
        long nanoEnd = System.nanoTime();

        long elapsedNs = nanoEnd - nanoStart;          // nanoseconds
        long elapsedMs = elapsedNs / 1_000_000;        // convert to milliseconds

        System.out.println("sumTo(" + n + ") = " + result);
        System.out.println("Elapsed: " + elapsedNs + " ns  (" + elapsedMs + " ms)");

        // --- Comparing two approaches ---
        // Approach A: loop sum
        long startA = System.nanoTime();
        long loopSum = sumTo(n);
        long timeA = System.nanoTime() - startA;

        // Approach B: Gauss formula — O(1) instead of O(n)
        long startB = System.nanoTime();
        long gaussSum = (long) n * (n + 1) / 2;  // cast to long to avoid int overflow
        long timeB = System.nanoTime() - startB;

        System.out.println("\nLoop sum   : " + loopSum + "  (" + timeA + " ns)");
        System.out.println("Gauss sum  : " + gaussSum + "  (" + timeB + " ns)");
        System.out.println("Speedup    : ~" + (timeA / Math.max(timeB, 1)) + "x");
    }
}
