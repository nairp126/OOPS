// SynchronizedDemo.java — 08-Concurrency-Performance/01-Threads
// Concept: Race conditions, synchronized keyword, and volatile
// Module: 08-Concurrency-Performance
//
// When multiple threads access shared mutable state without synchronization,
// a race condition occurs — the result depends on thread scheduling order.
// The synchronized keyword ensures only one thread executes a block at a time.

public class SynchronizedDemo {

    // --- Unsafe counter: demonstrates a race condition ---
    static class UnsafeCounter {
        private int count = 0;

        // NOT thread-safe: read-increment-write is three separate operations
        // Two threads can both read 5, both compute 6, and both write 6 → lost update
        public void increment() { count++; }
        public int get() { return count; }
    }

    // --- Safe counter: synchronized method ---
    static class SafeCounter {
        private int count = 0;

        // synchronized: only one thread can execute this method at a time
        // The object's intrinsic lock (monitor) is acquired on entry and released on exit
        public synchronized void increment() { count++; }
        public synchronized int get() { return count; }
    }

    // --- volatile: ensures visibility across threads (but NOT atomicity) ---
    // volatile guarantees that writes are immediately visible to other threads.
    // Use it for simple flags, NOT for compound operations like count++.
    static volatile boolean running = true;

    static void runCounterTest(String label, Runnable incrementFn, java.util.function.IntSupplier getFn)
            throws InterruptedException {
        int iterations = 10_000;
        Thread t1 = new Thread(() -> { for (int i = 0; i < iterations; i++) incrementFn.run(); });
        Thread t2 = new Thread(() -> { for (int i = 0; i < iterations; i++) incrementFn.run(); });
        t1.start(); t2.start();
        t1.join(); t2.join();  // wait for both threads to finish
        System.out.printf("%-20s expected=%,d  actual=%,d  %s%n",
            label, iterations * 2, getFn.getAsInt(),
            getFn.getAsInt() == iterations * 2 ? "✓" : "✗ (race condition)");
    }

    public static void main(String[] args) throws InterruptedException {
        UnsafeCounter unsafe = new UnsafeCounter();
        SafeCounter   safe   = new SafeCounter();

        runCounterTest("UnsafeCounter:", unsafe::increment, unsafe::get);
        runCounterTest("SafeCounter:",   safe::increment,   safe::get);

        // --- volatile flag for stopping a background thread ---
        Thread worker = new Thread(() -> {
            int work = 0;
            while (running) {  // reads the volatile flag — always sees the latest value
                work++;
            }
            System.out.println("Worker stopped after " + work + " iterations");
        });
        worker.start();
        Thread.sleep(10);  // let the worker run briefly
        running = false;   // write is immediately visible to the worker thread
        worker.join();
    }
}
