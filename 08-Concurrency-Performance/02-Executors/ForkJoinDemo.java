// ForkJoinDemo.java — 08-Concurrency-Performance/02-Executors
// Concept: ForkJoinPool and RecursiveTask for divide-and-conquer parallelism
// Module: 08-Concurrency-Performance
//
// ForkJoinPool is designed for tasks that can be split into smaller subtasks
// (divide and conquer).  It uses work-stealing: idle threads steal tasks from
// busy threads' queues, maximizing CPU utilization.
//
// RecursiveTask<V>  — returns a result
// RecursiveAction   — no return value (void)

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ForkJoinDemo {

    // Parallel sum using divide-and-conquer
    static class ParallelSum extends RecursiveTask<Long> {
        private static final int THRESHOLD = 10_000;  // split if array segment > this size
        private final long[] array;
        private final int start, end;

        ParallelSum(long[] array, int start, int end) {
            this.array = array;
            this.start = start;
            this.end   = end;
        }

        @Override
        protected Long compute() {
            int length = end - start;

            if (length <= THRESHOLD) {
                // Base case: small enough to compute sequentially
                long sum = 0;
                for (int i = start; i < end; i++) sum += array[i];
                return sum;
            }

            // Recursive case: split in half and fork both halves
            int mid = start + length / 2;
            ParallelSum left  = new ParallelSum(array, start, mid);
            ParallelSum right = new ParallelSum(array, mid,   end);

            left.fork();          // submit left half to the pool asynchronously
            long rightResult = right.compute();  // compute right half in current thread
            long leftResult  = left.join();      // wait for left half to finish

            return leftResult + rightResult;
        }
    }

    public static void main(String[] args) {
        int n = 1_000_000;
        long[] data = new long[n];
        for (int i = 0; i < n; i++) data[i] = i + 1;  // 1, 2, 3, ..., n

        long expected = (long) n * (n + 1) / 2;  // Gauss formula

        // --- Sequential sum ---
        long seqStart = System.nanoTime();
        long seqSum = 0;
        for (long v : data) seqSum += v;
        long seqTime = System.nanoTime() - seqStart;

        // --- Parallel sum using ForkJoinPool ---
        ForkJoinPool pool = ForkJoinPool.commonPool();  // uses all available CPU cores
        long parStart = System.nanoTime();
        long parSum = pool.invoke(new ParallelSum(data, 0, n));
        long parTime = System.nanoTime() - parStart;

        System.out.println("Expected : " + expected);
        System.out.println("Sequential: " + seqSum + "  (" + seqTime / 1_000_000 + " ms)");
        System.out.println("Parallel  : " + parSum + "  (" + parTime / 1_000_000 + " ms)");
        System.out.println("Parallelism: " + pool.getParallelism() + " threads");
    }
}
