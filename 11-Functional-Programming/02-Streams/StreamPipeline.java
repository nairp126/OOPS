// StreamPipeline.java — 11-Functional-Programming/02-Streams
// Concept: Stream API — Basic Pipeline (source → intermediate ops → terminal op)
// Module: 11-Functional-Programming
//
// A Stream pipeline has three stages:
//   1. Source       — creates the stream from a data source (List, array, etc.)
//   2. Intermediate — lazy transformations; each returns a new Stream
//   3. Terminal     — triggers execution and produces a result (or side effect)
//
// Streams do NOT modify the original collection.
// Intermediate operations are lazy — nothing runs until the terminal op is called.

import java.util.List;
import java.util.stream.Collectors;

public class StreamPipeline {

    public static void main(String[] args) {

        // ─── Source data ───────────────────────────────────────────────────────
        // A plain List of employee names — this is our stream source.
        List<String> employees = List.of(
            "Alice", "Bob", "Charlie", "Anna", "David", "Beth", "Carlos", "Eve"
        );

        System.out.println("All employees: " + employees);
        System.out.println();

        // ─── Pipeline 1: filter → map → collect ───────────────────────────────
        // Goal: get the uppercased names of employees whose name starts with a vowel.

        List<String> vowelNames = employees.stream()              // SOURCE: stream from the List
            .filter(name -> {                                      // INTERMEDIATE: keep only vowel-starting names
                char first = name.charAt(0);                      // get the first character
                return "AEIOUaeiou".indexOf(first) >= 0;          // true if it's a vowel
            })
            .map(String::toUpperCase)                             // INTERMEDIATE: transform each name to uppercase
            .collect(Collectors.toList());                        // TERMINAL: gather results into a new List

        System.out.println("Vowel-starting names (uppercased): " + vowelNames);
        // Expected: [ALICE, ANNA, EVE]

        // ─── Pipeline 2: filter → map → collect (to sorted list) ──────────────
        // Goal: collect names longer than 4 characters, sorted alphabetically.

        List<String> longNames = employees.stream()               // SOURCE
            .filter(name -> name.length() > 4)                    // INTERMEDIATE: keep names with > 4 chars
            .map(name -> name + " (" + name.length() + ")")       // INTERMEDIATE: annotate with length
            .sorted()                                             // INTERMEDIATE: alphabetical sort
            .collect(Collectors.toList());                        // TERMINAL: collect into List

        System.out.println("Long names with lengths: " + longNames);

        // ─── Pipeline 3: filter → map → collect (joining) ─────────────────────
        // Goal: build a comma-separated string of short names (≤4 chars).

        String shortNamesCsv = employees.stream()                 // SOURCE
            .filter(name -> name.length() <= 4)                   // INTERMEDIATE: keep short names
            .map(String::toLowerCase)                             // INTERMEDIATE: lowercase each
            .collect(Collectors.joining(", "));                   // TERMINAL: join into one String

        System.out.println("Short names (CSV): " + shortNamesCsv);
        // Expected: bob, anna, beth, eve

        // ─── Pipeline 4: filter → map → collect (counting) ────────────────────
        // Goal: count how many names contain the letter 'a' (case-insensitive).

        long countWithA = employees.stream()                      // SOURCE
            .filter(name -> name.toLowerCase().contains("a"))     // INTERMEDIATE: names containing 'a'
            .count();                                             // TERMINAL: returns a long count

        System.out.println("Names containing 'a': " + countWithA);

        // ─── Key takeaway ──────────────────────────────────────────────────────
        // The original list is unchanged — streams produce new results without mutation.
        System.out.println("\nOriginal list unchanged: " + employees);
    }
}
