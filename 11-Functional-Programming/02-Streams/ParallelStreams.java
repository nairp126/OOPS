// ParallelStreams.java — 11-Functional-Programming/02-Streams
// Concept: Parallel streams — automatic multi-core processing
// Module: 11-Functional-Programming
//
// A parallel stream splits the data into chunks and processes them
// concurrently on the ForkJoinPool.commonPool().
//
// Use parallel streams when:
//   • The dataset is large (thousands+ elements)
//   • Operations are CPU-intensive and stateless
//   • Order doesn't matter (or you use forEachOrdered)
//
// Avoid parallel streams when:
//   • The dataset is small (overhead > benefit)
//   • Operations have side effects or shared mutable state
//   • Operations are I/O-bound (use CompletableFuture instead)

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

public class ParallelStreams {

    // CPU-intensive operation: check if a number is prime
    static boolean isPrime(long n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (long i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    static long time(Runnable op) {
        long start = System.currentTimeMillis();
        op.run();
        return System.currentTimeMillis() - start;
    }

    public static void main(String[] args) {
        int limit = 1_000_000;

        // --- Sequential vs parallel: count primes ---
        long[] seqCount = new long[1];
        long[] parCount = new long[1];

        long seqTime = time(() ->
            seqCount[0] = LongStream.rangeClosed(2, limit)
                .filter(ParallelStreams::isPrime)
                .count()
        );

        long parTime = time(() ->
            parCount[0] = LongStream.rangeClosed(2, limit)
                .parallel()                          // just add .parallel() !
                .filter(ParallelStreams::isPrime)
                .count()
        );

        System.out.printf("Primes up to %,d: %,d%n", limit, seqCount[0]);
        System.out.printf("Sequential: %d ms%n", seqTime);
        System.out.printf("Parallel  : %d ms  (%.1fx speedup)%n",
            parTime, (double) seqTime / Math.max(parTime, 1));

        // --- Order: parallel streams may process out of order ---
        System.out.println("\nforEach (unordered):");
        IntStream.range(1, 6).parallel().forEach(i -> System.out.print(i + " "));

        System.out.println("\nforEachOrdered (preserves order even in parallel):");
        IntStream.range(1, 6).parallel().forEachOrdered(i -> System.out.print(i + " "));
        System.out.println();

        // --- Reduction is safe in parallel (associative operations) ---
        long sum = LongStream.rangeClosed(1, 1000).parallel().sum();
        System.out.println("\nSum 1..1000 (parallel): " + sum);  // always 500500

        // --- Collecting to a list is thread-safe with Collectors ---
        List<Integer> evens = IntStream.rangeClosed(1, 20)
            .parallel()
            .filter(n -> n % 2 == 0)
            .boxed()
            .sorted()  // re-sort after parallel processing
            .toList();
        System.out.println("Even numbers: " + evens);
    }
}
