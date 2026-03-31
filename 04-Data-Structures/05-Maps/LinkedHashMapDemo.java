// LinkedHashMapDemo.java — 04-Data-Structures/05-Maps
// Concept: LinkedHashMap — insertion-order or access-order Map
// Module: 04-Data-Structures
//
// LinkedHashMap maintains a doubly-linked list through its entries,
// preserving either insertion order (default) or access order (LRU cache).
//
// HashMap  — no order
// TreeMap  — sorted by key
// LinkedHashMap — insertion order (or access order for LRU)

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapDemo {

    public static void main(String[] args) {

        // --- Insertion-order LinkedHashMap (default) ---
        LinkedHashMap<String, String> capitals = new LinkedHashMap<>();
        capitals.put("France",  "Paris");
        capitals.put("Germany", "Berlin");
        capitals.put("Japan",   "Tokyo");
        capitals.put("Brazil",  "Brasília");

        System.out.println("Capitals (insertion order preserved):");
        capitals.forEach((country, capital) ->
            System.out.println("  " + country + " → " + capital));

        // --- Access-order LinkedHashMap (LRU cache pattern) ---
        // accessOrder=true: most-recently-accessed entry moves to the end
        int capacity = 3;
        LinkedHashMap<String, String> lruCache = new LinkedHashMap<>(
            capacity, 0.75f, true  // true = access order
        ) {
            // Override removeEldestEntry to evict the least-recently-used entry
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > capacity;  // evict when over capacity
            }
        };

        lruCache.put("A", "Alpha");
        lruCache.put("B", "Beta");
        lruCache.put("C", "Gamma");
        System.out.println("\nLRU cache after 3 inserts: " + lruCache.keySet());

        lruCache.get("A");  // access A — moves it to the end (most recently used)
        System.out.println("After accessing A: " + lruCache.keySet());

        lruCache.put("D", "Delta");  // insert D — evicts B (least recently used)
        System.out.println("After inserting D (evicts B): " + lruCache.keySet());

        // --- Counting word frequency while preserving first-seen order ---
        String[] words = {"apple", "banana", "apple", "cherry", "banana", "apple"};
        LinkedHashMap<String, Integer> freq = new LinkedHashMap<>();
        for (String w : words) {
            freq.merge(w, 1, Integer::sum);  // merge: insert 1 or add 1 to existing
        }
        System.out.println("\nWord frequency (first-seen order):");
        freq.forEach((word, count) -> System.out.println("  " + word + ": " + count));

        // --- get() and remove() ---
        int appleCount = freq.get("apple");   // O(1) lookup — LinkedHashMap inherits HashMap's get
        System.out.println("\napple count: " + appleCount);
        freq.remove("cherry");                // O(1) removal — also updates the linked list
        System.out.println("After removing 'cherry': " + freq.keySet());
    }
}
