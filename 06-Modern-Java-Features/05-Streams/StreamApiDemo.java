import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * StreamApiDemo — demonstrates the Java Stream API with a complete pipeline.
 *
 * A Stream pipeline has three parts:
 *   1. Source       — where the data comes from (e.g., a List)
 *   2. Intermediate — lazy operations that transform the stream (filter, map, sorted, distinct, limit)
 *   3. Terminal     — triggers execution and produces a result (collect, forEach, count, reduce)
 */
public class StreamApiDemo {

    public static void main(String[] args) {

        // --- Source data ---
        List<String> names = List.of(
            "Alice", "Bob", "Anna", "Charlie", "Anna", "David", "Alice", "Eve"
        );

        System.out.println("Original list: " + names);
        System.out.println();

        // ---------------------------------------------------------------
        // Pipeline 1: filter → distinct → sorted → collect
        // Goal: unique names that start with 'A', sorted alphabetically
        // ---------------------------------------------------------------
        List<String> aNames = names.stream()                    // source: stream from the list
            .filter(n -> n.startsWith("A"))                     // intermediate: keep only names starting with 'A'
            .distinct()                                         // intermediate: remove duplicates
            .sorted()                                           // intermediate: sort alphabetically
            .collect(Collectors.toList());                      // terminal: gather results into a new List

        System.out.println("Unique A-names (sorted): " + aNames);
        // Output: [Alice, Anna]

        // ---------------------------------------------------------------
        // Pipeline 2: filter → map → limit → collect
        // Goal: first 3 names longer than 3 characters, uppercased
        // ---------------------------------------------------------------
        List<String> longNames = names.stream()                 // source
            .filter(n -> n.length() > 3)                        // intermediate: keep names with more than 3 chars
            .map(String::toUpperCase)                           // intermediate: transform each name to uppercase
            .limit(3)                                           // intermediate: take only the first 3 results
            .collect(Collectors.toList());                      // terminal: collect into a List

        System.out.println("First 3 long names (uppercased): " + longNames);
        // Output: [ALICE, ANNA, CHARLIE]  (order follows original list, duplicates included before distinct)

        // ---------------------------------------------------------------
        // Pipeline 3: terminal operation — forEach (side effect, no return value)
        // Goal: print each unique name with its character count
        // ---------------------------------------------------------------
        System.out.println("\nAll unique names with lengths:");
        names.stream()
            .distinct()                                         // intermediate: remove duplicates
            .sorted()                                           // intermediate: alphabetical order
            .forEach(n -> System.out.println("  " + n + " (" + n.length() + " chars)")); // terminal: print each

        // ---------------------------------------------------------------
        // Pipeline 4: terminal operation — count
        // Goal: count how many names have more than 4 characters
        // ---------------------------------------------------------------
        long countLong = names.stream()
            .filter(n -> n.length() > 4)                        // intermediate: filter by length
            .distinct()                                         // intermediate: deduplicate before counting
            .count();                                           // terminal: returns a long

        System.out.println("\nUnique names longer than 4 chars: " + countLong);

        // ---------------------------------------------------------------
        // Pipeline 5: terminal operation — reduce
        // Goal: concatenate all unique names into a single comma-separated string
        // ---------------------------------------------------------------
        String combined = names.stream()
            .distinct()                                         // intermediate: unique names only
            .sorted()                                           // intermediate: alphabetical
            .reduce("", (a, b) -> a.isEmpty() ? b : a + ", " + b); // terminal: fold into one string

        System.out.println("Combined: " + combined);

        // ---------------------------------------------------------------
        // Pipeline 6: flatMap — flatten a list of lists
        // Goal: collect all individual characters from all names (unique, sorted)
        // ---------------------------------------------------------------
        List<String> chars = names.stream()
            .distinct()                                         // intermediate: unique names
            .flatMap(n -> n.chars()                             // intermediate: split each name into chars
                           .mapToObj(c -> String.valueOf((char) c)))
            .distinct()                                         // intermediate: unique characters only
            .sorted()                                           // intermediate: alphabetical
            .collect(Collectors.toList());                      // terminal: collect

        System.out.println("Unique characters across all names: " + chars);
    }
}
