// RunnableVsCallable.java — 08-Concurrency-Performance/01-Threads
// Concept: Runnable vs Callable, Future, and ExecutorService basics
// Module: 08-Concurrency-Performance
//
// Runnable  — void run()         — no return value, cannot throw checked exceptions
// Callable  — V call() throws E  — returns a value, can throw checked exceptions
// Future<V> — holds the result of a Callable submitted to an ExecutorService

import java.util.concurrent.*;

public class RunnableVsCallable {

    public static void main(String[] args) throws InterruptedException, ExecutionException {

        ExecutorService executor = Executors.newFixedThreadPool(2);

        // --- Runnable: fire-and-forget task ---
        Runnable printTask = () -> {
            System.out.println("Runnable running on: " + Thread.currentThread().getName());
            // Cannot return a value or throw a checked exception
        };
        executor.submit(printTask);  // submit returns a Future<?> but we ignore it

        // --- Callable: task that returns a result ---
        Callable<Integer> sumTask = () -> {
            System.out.println("Callable running on: " + Thread.currentThread().getName());
            int sum = 0;
            for (int i = 1; i <= 100; i++) sum += i;
            return sum;  // return value is wrapped in a Future
        };

        Future<Integer> future = executor.submit(sumTask);

        // future.get() blocks until the result is available
        // It also re-throws any exception thrown by the Callable
        int result = future.get();
        System.out.println("Sum 1..100 = " + result);  // 5050

        // --- Callable that throws a checked exception ---
        Callable<String> riskyTask = () -> {
            if (Math.random() < 0.5) throw new Exception("Random failure!");
            return "Success";
        };

        Future<String> riskyFuture = executor.submit(riskyTask);
        try {
            String value = riskyFuture.get();
            System.out.println("Risky task result: " + value);
        } catch (ExecutionException e) {
            // ExecutionException wraps the original exception from the Callable
            System.out.println("Risky task failed: " + e.getCause().getMessage());
        }

        // --- isDone() and cancel() ---
        Future<String> slowTask = executor.submit(() -> {
            Thread.sleep(5000);  // simulate slow work
            return "slow result";
        });
        System.out.println("Slow task done? " + slowTask.isDone());  // false
        slowTask.cancel(true);  // interrupt the thread running the task
        System.out.println("Slow task cancelled? " + slowTask.isCancelled());

        executor.shutdown();  // stop accepting new tasks; finish existing ones
        executor.awaitTermination(5, TimeUnit.SECONDS);
    }
}
