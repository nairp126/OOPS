// TreeMapDemo.java — 04-Data-Structures/05-Maps
// Concept: TreeMap — a sorted Map implementation backed by a Red-Black tree
// Module: 04-Data-Structures
//
// TreeMap vs HashMap:
//   HashMap  — O(1) average for put/get/remove, NO ordering guarantee
//   TreeMap  — O(log n) for put/get/remove, keys always sorted (natural or custom order)
//
// Use TreeMap when you need:
//   • Keys in sorted order
//   • Range queries (subMap, headMap, tailMap)
//   • First/last key lookups

import java.util.Map;
import java.util.TreeMap;

public class TreeMapDemo {

    public static void main(String[] args) {

        // --- Basic TreeMap: keys sorted in natural (alphabetical) order ---
        TreeMap<String, Integer> scores = new TreeMap<>();
        scores.put("Charlie", 78);
        scores.put("Alice",   95);
        scores.put("Eve",     88);
        scores.put("Bob",     82);
        scores.put("Diana",   91);

        System.out.println("Scores (sorted by name):");
        // entrySet() iterates in key-sorted order — guaranteed by TreeMap
        for (Map.Entry<String, Integer> e : scores.entrySet()) {
            System.out.printf("  %-10s %d%n", e.getKey(), e.getValue());
        }

        // --- Navigation methods unique to TreeMap ---
        System.out.println("\nNavigation:");
        System.out.println("First key : " + scores.firstKey());   // Alice
        System.out.println("Last key  : " + scores.lastKey());    // Eve
        System.out.println("Floor of 'D': " + scores.floorKey("D"));    // Charlie (≤ D)
        System.out.println("Ceiling of 'D': " + scores.ceilingKey("D")); // Diana (≥ D)

        // --- get() and remove() ---
        int aliceScore = scores.get("Alice");  // O(log n) lookup by key
        System.out.println("\nAlice's score: " + aliceScore);
        scores.remove("Eve");  // O(log n) removal — tree rebalances automatically
        System.out.println("After removing Eve: " + scores.keySet());

        // --- Range views ---
        // subMap(from, inclusive, to, inclusive)
        System.out.println("\nNames from Bob to Diana (inclusive):");
        scores.subMap("Bob", true, "Diana", true)
              .forEach((name, score) -> System.out.println("  " + name + ": " + score));

        // headMap: all entries with keys strictly less than the given key
        System.out.println("\nNames before 'Charlie':");
        scores.headMap("Charlie").forEach((name, score) ->
            System.out.println("  " + name + ": " + score));

        // --- Reverse order ---
        System.out.println("\nScores in reverse alphabetical order:");
        scores.descendingMap().forEach((name, score) ->
            System.out.printf("  %-10s %d%n", name, score));
    }
}
