// MapOperations.java — 12-Collections-Framework/03-Maps
// Concept: HashMap — the four core Map operations: put, get, iteration, remove
// Module: 12-Collections-Framework
//
// A Map stores key-value pairs. Each key is unique; each key maps to exactly
// one value. Think of it as a dictionary: look up a word (key) and get its
// definition (value) in O(1) average time.
//
// This file demonstrates all four core operations required by Property 16:
//   1. put()              — insertion (and overwrite)
//   2. get()              — lookup by key
//   3. entrySet()/forEach — iteration over all key-value pairs
//   4. remove()           — deletion by key
//
// HashMap is the default Map implementation:
//   • O(1) average for put, get, remove
//   • No guaranteed iteration order
//   • Allows one null key and multiple null values

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class MapOperations {

    public static void main(String[] args) {

        // ─── 1. PUT — insertion ───────────────────────────────────────────────
        // put(key, value) adds a new entry or overwrites the existing value for
        // that key. It returns the previous value (or null if the key was new).
        System.out.println("=== 1. PUT — insertion ===");

        Map<String, Integer> scores = new HashMap<>();
        scores.put("Alice",   95);   // new entry — returns null
        scores.put("Bob",     82);   // new entry
        scores.put("Charlie", 78);   // new entry
        scores.put("Diana",   91);   // new entry
        scores.put("Eve",     65);   // new entry

        System.out.println("After initial inserts: " + scores);

        // Overwriting an existing key — the old value is returned
        Integer oldBob = scores.put("Bob", 88);  // Bob improved his score
        System.out.println("Bob's old score: " + oldBob + ", new score: " + scores.get("Bob"));

        // putIfAbsent — only inserts if the key is not already present
        scores.putIfAbsent("Alice", 0);  // Alice already exists — no change
        scores.putIfAbsent("Frank", 70); // Frank is new — inserted
        System.out.println("After putIfAbsent: " + scores);

        // ─── 2. GET — lookup ──────────────────────────────────────────────────
        // get(key) returns the value mapped to the key, or null if absent.
        // getOrDefault(key, default) is safer — avoids NullPointerException.
        System.out.println("\n=== 2. GET — lookup ===");

        int aliceScore = scores.get("Alice");          // direct lookup — O(1) avg
        System.out.println("Alice's score: " + aliceScore);

        // getOrDefault — returns the fallback value when the key is missing
        int graceScore = scores.getOrDefault("Grace", -1);  // Grace not in map
        System.out.println("Grace's score (default -1): " + graceScore);

        // containsKey — check existence without retrieving the value
        System.out.println("Contains 'Charlie'? " + scores.containsKey("Charlie"));
        System.out.println("Contains 'Zara'?    " + scores.containsKey("Zara"));

        // containsValue — check if any key maps to this value (O(n) scan)
        System.out.println("Any score of 95?    " + scores.containsValue(95));

        // ─── 3. ITERATION — entrySet() and forEach ────────────────────────────
        // entrySet() returns a Set<Map.Entry<K,V>> — each entry holds a key and value.
        // This is the most common way to iterate when you need both key and value.
        System.out.println("\n=== 3. ITERATION — entrySet() ===");

        System.out.println("Score report:");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            String name  = entry.getKey();    // retrieve the key
            int    score = entry.getValue();  // retrieve the value
            // Assign a letter grade based on the numeric score
            String grade = score >= 90 ? "A" : score >= 80 ? "B" : score >= 70 ? "C" : "D";
            System.out.printf("  %-10s %3d  [%s]%n", name, score, grade);
        }

        // forEach with a lambda — more concise for simple iteration (Java 8+)
        System.out.println("\nforEach lambda — names with score >= 90:");
        scores.forEach((name, score) -> {
            if (score >= 90) {
                System.out.println("  " + name + " scored " + score);
            }
        });

        // keySet() — iterate over keys only
        System.out.println("\nAll students (keySet): " + scores.keySet());

        // values() — iterate over values only (may contain duplicates)
        System.out.println("All scores  (values): " + scores.values());

        // ─── 4. REMOVE — deletion ─────────────────────────────────────────────
        // remove(key) deletes the entry and returns the removed value (or null).
        // remove(key, value) — conditional remove: only deletes if the value matches.
        System.out.println("\n=== 4. REMOVE — deletion ===");

        Integer removedEve = scores.remove("Eve");   // remove by key — O(1) avg
        System.out.println("Removed Eve (score was " + removedEve + ")");
        System.out.println("Map after remove: " + scores);

        // Conditional remove — only removes if key maps to the exact value given
        boolean removed = scores.remove("Frank", 99);  // Frank's score is 70, not 99
        System.out.println("Conditional remove Frank=99: " + removed + " (no change)");
        boolean removed2 = scores.remove("Frank", 70); // correct value — removes it
        System.out.println("Conditional remove Frank=70: " + removed2 + " (removed)");
        System.out.println("Map after conditional removes: " + scores);

        // ─── 5. PRACTICAL EXAMPLE: word frequency counter ─────────────────────
        // A classic Map use-case: count occurrences of each word in a sentence.
        System.out.println("\n=== 5. Practical: word frequency counter ===");
        String text = "to be or not to be that is the question to be";
        String[] words = text.split(" ");  // split on whitespace

        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            // getOrDefault returns 0 for unseen words; we increment and store
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        // Use a TreeMap to print results in alphabetical key order
        new TreeMap<>(freq).forEach((word, count) ->
            System.out.printf("  %-10s → %d%n", word, count)
        );

        // ─── 6. MAP IMPLEMENTATIONS COMPARISON ────────────────────────────────
        // All three implement Map<K,V> but differ in key ordering.
        System.out.println("\n=== 6. Map implementations — ordering comparison ===");
        List<String[]> entries = List.of(
            new String[]{"Banana", "2"}, new String[]{"Apple", "5"},
            new String[]{"Cherry", "1"}, new String[]{"Date", "3"}
        );

        Map<String, String> hashMap   = new HashMap<>();
        Map<String, String> treeMap   = new TreeMap<>();
        Map<String, String> linkedMap = new LinkedHashMap<>();

        for (String[] e : entries) {
            hashMap.put(e[0], e[1]);    // no order guarantee
            treeMap.put(e[0], e[1]);    // sorted by key
            linkedMap.put(e[0], e[1]);  // insertion order preserved
        }

        System.out.println("HashMap   (no order)      : " + hashMap);
        System.out.println("TreeMap   (sorted keys)   : " + treeMap);
        System.out.println("LinkedHashMap (insert ord): " + linkedMap);
    }
}
