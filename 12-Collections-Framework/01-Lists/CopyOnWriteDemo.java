// CopyOnWriteDemo.java — 12-Collections-Framework/01-Lists
// Concept: CopyOnWriteArrayList — thread-safe list for read-heavy workloads
// Module: 12-Collections-Framework
//
// CopyOnWriteArrayList is a thread-safe variant of ArrayList.
// On every write (add, remove, set), it creates a COPY of the underlying array.
// Reads are lock-free and always see a consistent snapshot.
//
// Use when: many readers, few writers (e.g., event listener lists)
// Avoid when: writes are frequent (copying is expensive)

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class CopyOnWriteDemo {

    public static void main(String[] args) throws InterruptedException {

        // --- Basic usage ---
        CopyOnWriteArrayList<String> list = new CopyOnWriteArrayList<>();
        list.add("Alpha");
        list.add("Beta");
        list.add("Gamma");

        // Safe to iterate while another thread modifies the list
        // The iterator works on a snapshot taken at the time of iterator creation
        for (String s : list) {
            System.out.println("  " + s);
            list.add("Delta");  // would throw ConcurrentModificationException on ArrayList
        }
        System.out.println("After iteration: " + list);

        // --- Thread-safe concurrent access ---
        CopyOnWriteArrayList<Integer> shared = new CopyOnWriteArrayList<>();
        ExecutorService pool = Executors.newFixedThreadPool(4);

        // 4 threads each add 25 elements — no synchronization needed
        for (int t = 0; t < 4; t++) {
            final int base = t * 25;
            pool.submit(() -> {
                for (int i = base; i < base + 25; i++) {
                    shared.add(i);
                }
            });
        }

        pool.shutdown();
        pool.awaitTermination(5, TimeUnit.SECONDS);
        System.out.println("\nTotal elements added by 4 threads: " + shared.size());  // always 100

        // --- Comparison with synchronized ArrayList ---
        List<String> syncList = java.util.Collections.synchronizedList(new java.util.ArrayList<>());
        // synchronizedList requires external synchronization during iteration:
        synchronized (syncList) {
            for (String s : syncList) {
                System.out.println(s);  // safe only inside synchronized block
            }
        }
        // CopyOnWriteArrayList does NOT require external synchronization for iteration
        System.out.println("\nCopyOnWriteArrayList: no external sync needed for iteration");
    }
}
