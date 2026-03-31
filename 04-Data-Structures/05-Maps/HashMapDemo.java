/**
 * Module: 04-Data-Structures
 * Concept: HashMap — a key-value store with O(1) average-case lookup.
 *
 * Think of a HashMap like a dictionary: you look up a word (key) and
 * instantly get its definition (value). Internally, Java hashes the key
 * to find the correct "bucket", making get/put/remove all O(1) on average.
 *
 * Demonstrates all four core operations required by Property 16:
 *   put()      — insertion
 *   get()      — lookup
 *   entrySet() — iteration
 *   remove()   — removal
 */

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {

        // ── 1. CREATION ───────────────────────────────────────────────────────
        // HashMap<K, V>: K = key type, V = value type
        HashMap<String, Integer> grades = new HashMap<>();

        // ── 2. PUT — insertion ────────────────────────────────────────────────
        // put(key, value) — adds or overwrites the entry for that key — O(1) avg
        grades.put("Alice", 92);
        grades.put("Bob",   78);
        grades.put("Carol", 85);
        grades.put("Dave",  91);
        grades.put("Eve",   67);

        System.out.println("Grade book: " + grades);

        // Overwriting an existing key — the old value is replaced and returned
        Integer oldGrade = grades.put("Bob", 82);  // Bob retook the exam
        System.out.println("Bob's old grade: " + oldGrade + ", new grade: " + grades.get("Bob"));

        // ── 3. GET — lookup ───────────────────────────────────────────────────
        // get(key) — returns the value, or null if the key doesn't exist — O(1) avg
        int aliceGrade = grades.get("Alice");
        System.out.println("Alice's grade: " + aliceGrade);

        // getOrDefault(key, defaultValue) — safe lookup that avoids NullPointerException
        int frankGrade = grades.getOrDefault("Frank", 0);  // Frank not in map → 0
        System.out.println("Frank's grade (default): " + frankGrade);

        // containsKey() — check existence without retrieving the value
        System.out.println("Has Carol? " + grades.containsKey("Carol"));
        System.out.println("Has Zara?  " + grades.containsKey("Zara"));

        // ── 4. ITERATION — entrySet() ─────────────────────────────────────────
        // entrySet() returns a Set of Map.Entry<K,V> pairs — iterate key+value together
        System.out.println("\n--- Grade Report ---");
        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            String student = entry.getKey();
            int score      = entry.getValue();
            String letter  = score >= 90 ? "A" : score >= 80 ? "B" : score >= 70 ? "C" : "D";
            System.out.printf("  %-8s %3d  (%s)%n", student, score, letter);
        }

        // Alternative: forEach with a lambda (Java 8+)
        System.out.println("\nSize of grade book: " + grades.size());

        // ── 5. REMOVE — removal ───────────────────────────────────────────────
        // remove(key) — deletes the entry and returns the removed value — O(1) avg
        Integer removed = grades.remove("Eve");
        System.out.println("\nRemoved Eve (grade was " + removed + ")");
        System.out.println("Grade book after removal: " + grades);

        // ── 6. PRACTICAL EXAMPLE: WORD FREQUENCY COUNTER ─────────────────────
        // Count how many times each word appears in a sentence.
        System.out.println("\n--- Word Frequency Counter ---");
        String sentence = "the quick brown fox jumps over the lazy dog the fox";
        String[] words  = sentence.split(" ");  // split on whitespace

        HashMap<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            // getOrDefault returns 0 for unseen words; we then increment and store
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        // Print words that appear more than once
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println("  \"" + entry.getKey() + "\" appears " + entry.getValue() + " times");
            }
        }
    }
}
