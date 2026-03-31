// ConcurrentMapDemo.java — 12-Collections-Framework/03-Maps
// Concept: ConcurrentHashMap — thread-safe Map for concurrent access
// Module: 12-Collections-Framework
//
// HashMap is NOT thread-safe — concurrent modifications can corrupt it.
// ConcurrentHashMap is thread-safe without locking the entire map:
//   • Reads are lock-free
//   • Writes lock only the affected bucket (segment)
//   • Atomic operations: putIfAbsent, computeIfAbsent, merge
//
// Use ConcurrentHashMap when multiple threads read/write the same map.

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ConcurrentMapDemo {

    public static void main(String[] args) throws InterruptedException {

        // --- Thread-safe word frequency counter ---
        ConcurrentHashMap<String, AtomicInteger> freq = new ConcurrentHashMap<>();
        String[] words = {"apple", "banana", "apple", "cherry", "banana", "apple"};

        ExecutorService pool = Executors.newFixedThreadPool(3);
        for (String word : words) {
            pool.submit(() -> {
                // computeIfAbsent: atomically insert if absent, then increment
                freq.computeIfAbsent(word, k -> new AtomicInteger(0)).incrementAndGet();
            });
        }
        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);

        System.out.println("Word frequencies (thread-safe):");
        new java.util.TreeMap<>(freq).forEach((w, c) ->
            System.out.println("  " + w + ": " + c.get()));

        // --- Atomic operations ---
        ConcurrentHashMap<String, Integer> scores = new ConcurrentHashMap<>();

        // putIfAbsent: only inserts if key is absent (atomic)
        scores.putIfAbsent("Alice", 100);
        scores.putIfAbsent("Alice", 200);  // ignored — Alice already exists
        System.out.println("\nAlice's score: " + scores.get("Alice"));  // 100

        // merge: atomically update or insert
        scores.merge("Bob", 50, Integer::sum);   // Bob doesn't exist → insert 50
        scores.merge("Bob", 30, Integer::sum);   // Bob exists → 50 + 30 = 80
        System.out.println("Bob's score: " + scores.get("Bob"));  // 80

        // compute: atomically compute a new value based on the current value
        scores.compute("Alice", (k, v) -> v == null ? 1 : v + 10);
        System.out.println("Alice after compute: " + scores.get("Alice"));  // 110

        // --- put, get, iteration, remove (P16 operations) ---
        ConcurrentHashMap<String, String> cache = new ConcurrentHashMap<>();
        cache.put("key1", "value1");                    // put
        cache.put("key2", "value2");
        String val = cache.get("key1");                 // get
        System.out.println("\nCached value: " + val);
        cache.forEach((k, v) -> System.out.println("  " + k + " → " + v));  // iteration
        cache.remove("key2");                           // remove
        System.out.println("After remove: " + cache);
    }
}
