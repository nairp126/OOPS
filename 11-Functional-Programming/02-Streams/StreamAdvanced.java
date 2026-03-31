// StreamAdvanced.java — 11-Functional-Programming/02-Streams
// Concept: Advanced Stream Operations
// Module: 11-Functional-Programming
//
// Covers: flatMap, sorted (with Comparator), distinct, reduce, and groupingBy.
// These operations handle nested data, deduplication, aggregation, and grouping.

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAdvanced {

    // Simple record-like class to represent a product
    static class Product {
        String name;
        String category;
        double price;

        Product(String name, String category, double price) {
            this.name     = name;
            this.category = category;
            this.price    = price;
        }

        @Override
        public String toString() {
            return name + "($" + price + ")"; // compact display
        }
    }

    public static void main(String[] args) {

        // ─── 1. flatMap — flatten nested collections ───────────────────────────
        // flatMap applies a function that returns a Stream per element,
        // then merges (flattens) all those streams into one.
        // Use it when each element contains a sub-collection you want to process.

        List<List<String>> departments = List.of(
            List.of("Alice", "Bob"),          // Engineering team
            List.of("Charlie", "Diana"),      // Marketing team
            List.of("Eve", "Frank", "Grace")  // Sales team
        );

        // Without flatMap we'd have Stream<List<String>> — still nested.
        // flatMap(List::stream) turns each inner List into a Stream, then merges them.
        List<String> allEmployees = departments.stream()
            .flatMap(List::stream)            // flatten: Stream<List<String>> → Stream<String>
            .sorted()                         // sort alphabetically
            .collect(Collectors.toList());    // terminal: collect into a flat List

        System.out.println("All employees (flattened + sorted): " + allEmployees);

        // flatMap with strings: split each sentence into individual words
        List<String> sentences = List.of("hello world", "java streams", "flat map demo");
        List<String> words = sentences.stream()
            .flatMap(s -> Arrays.stream(s.split(" "))) // split each sentence, stream the words
            .collect(Collectors.toList());

        System.out.println("Words: " + words);

        System.out.println();

        // ─── 2. sorted — custom ordering ──────────────────────────────────────
        // sorted() uses natural order; sorted(Comparator) uses a custom order.

        List<Integer> numbers = List.of(5, 3, 8, 1, 9, 2, 7, 4, 6);

        List<Integer> ascending  = numbers.stream()
            .sorted()                                  // natural ascending order
            .collect(Collectors.toList());

        List<Integer> descending = numbers.stream()
            .sorted((a, b) -> b - a)                   // custom: reverse order (b-a flips the sign)
            .collect(Collectors.toList());

        System.out.println("Ascending:  " + ascending);
        System.out.println("Descending: " + descending);

        System.out.println();

        // ─── 3. distinct — remove duplicates ──────────────────────────────────
        // distinct() uses equals() to identify duplicates and keeps only the first occurrence.

        List<String> tags = List.of("java", "streams", "java", "lambda", "streams", "functional");

        List<String> uniqueTags = tags.stream()
            .distinct()                                // remove duplicate strings
            .sorted()                                  // sort for consistent output
            .collect(Collectors.toList());

        System.out.println("Unique tags: " + uniqueTags);

        System.out.println();

        // ─── 4. reduce — aggregate to a single value ──────────────────────────
        // reduce(identity, accumulator) folds the stream into one value.
        // identity: the starting value (also returned if stream is empty)
        // accumulator: a function (current result, next element) → new result

        List<Integer> scores = List.of(10, 20, 30, 40, 50);

        // Sum all scores: starts at 0, adds each element
        int total = scores.stream()
            .reduce(0, (sum, score) -> sum + score); // 0+10+20+30+40+50 = 150
        System.out.println("Total score: " + total);

        // Find the maximum value using reduce
        int max = scores.stream()
            .reduce(Integer.MIN_VALUE, (a, b) -> a > b ? a : b); // keep the larger of the two
        System.out.println("Max score: " + max);

        // Concatenate strings with reduce
        String combined = List.of("Java", "is", "fun").stream()
            .reduce("", (acc, word) -> acc.isEmpty() ? word : acc + " " + word);
        System.out.println("Combined: " + combined);

        System.out.println();

        // ─── 5. groupingBy — partition into a Map ─────────────────────────────
        // Collectors.groupingBy(classifier) groups elements by a key function,
        // producing a Map<Key, List<Element>>.

        List<Product> products = List.of(
            new Product("Laptop",   "Electronics", 999.99),
            new Product("Phone",    "Electronics", 699.99),
            new Product("Shirt",    "Clothing",    29.99),
            new Product("Jeans",    "Clothing",    59.99),
            new Product("Headphones","Electronics",149.99),
            new Product("Jacket",   "Clothing",    89.99)
        );

        // Group products by category — result is Map<String, List<Product>>
        Map<String, List<Product>> byCategory = products.stream()
            .collect(Collectors.groupingBy(p -> p.category)); // key = category name

        byCategory.forEach((category, items) ->
            System.out.println(category + ": " + items) // print each group
        );

        System.out.println();

        // groupingBy with a downstream collector: count items per category
        Map<String, Long> countByCategory = products.stream()
            .collect(Collectors.groupingBy(
                p -> p.category,          // classifier: group by category
                Collectors.counting()     // downstream: count elements in each group
            ));
        System.out.println("Count by category: " + countByCategory);

        // groupingBy with averaging: average price per category
        Map<String, Double> avgPriceByCategory = products.stream()
            .collect(Collectors.groupingBy(
                p -> p.category,                          // classifier
                Collectors.averagingDouble(p -> p.price)  // downstream: average the price field
            ));
        System.out.println("Avg price by category: " + avgPriceByCategory);
    }
}
