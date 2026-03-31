// VirtualThreadDemo.java — 08-Concurrency-Performance/04-VirtualThreads
// Concept: Virtual threads (Project Loom, Java 21) — lightweight concurrency
// Module: 08-Concurrency-Performance
//
// Virtual threads are managed by the JVM, not the OS.
// You can create millions of them without exhausting OS thread limits.
// They are ideal for I/O-bound workloads (HTTP calls, DB queries, file reads).
//
// Platform thread: OS thread, ~1MB stack, expensive to create (~1ms)
// Virtual thread:  JVM-managed, tiny stack, cheap to create (~1µs)

import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

public class VirtualThreadDemo {

    static void simulateIo(String name) {
        try {
            Thread.sleep(100);  // simulates a blocking I/O call (DB query, HTTP request)
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        int taskCount = 1000;
        AtomicInteger completed = new AtomicInteger(0);

        // --- Platform threads: limited by OS ---
        // Creating 1000 platform threads would be expensive (~1GB of stack space)
        // Instead we use a thread pool, which queues tasks when all threads are busy

        long platformStart = System.currentTimeMillis();
        try (var pool = Executors.newFixedThreadPool(50)) {  // 50 platform threads
            for (int i = 0; i < taskCount; i++) {
                final int id = i;
                pool.submit(() -> {
                    simulateIo("task-" + id);
                    completed.incrementAndGet();
                });
            }
        }  // auto-shutdown and await termination
        long platformTime = System.currentTimeMillis() - platformStart;
        System.out.printf("Platform threads (pool=50): %d tasks in %d ms%n", completed.get(), platformTime);

        // --- Virtual threads: one per task, no pooling needed ---
        // The JVM multiplexes thousands of virtual threads onto a small number of carrier threads
        completed.set(0);
        long virtualStart = System.currentTimeMillis();
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < taskCount; i++) {
                final int id = i;
                executor.submit(() -> {
                    simulateIo("vtask-" + id);
                    completed.incrementAndGet();
                });
            }
        }  // auto-shutdown
        long virtualTime = System.currentTimeMillis() - virtualStart;
        System.out.printf("Virtual threads (1 per task): %d tasks in %d ms%n", completed.get(), virtualTime);

        // --- Creating a single virtual thread ---
        Thread vt = Thread.ofVirtual()
            .name("my-virtual-thread")
            .start(() -> System.out.println("Running in: " + Thread.currentThread()));
        vt.join();

        System.out.println("\nNote: virtual threads shine for I/O-bound tasks.");
        System.out.println("For CPU-bound tasks, use platform threads (one per core).");
    }
}
