// ListOperations.java — 12-Collections-Framework/01-Lists
// Concept: Common List operations — add, remove, sort, search, subList
// Module: 12-Collections-Framework
//
// List is the most commonly used collection.  This file demonstrates
// the full range of List operations beyond basic add/get.

import java.util.Comparator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListOperations {

    public static void main(String[] args) {

        // --- Building a list ---
        List<String> fruits = new ArrayList<>(List.of("Banana", "Apple", "Cherry", "Date", "Apple"));
        System.out.println("Initial: " + fruits);

        // --- Adding elements ---
        fruits.add("Elderberry");           // add at end
        fruits.add(0, "Avocado");           // add at specific index (shifts others right)
        fruits.addAll(List.of("Fig", "Grape")); // add all from another collection
        System.out.println("After adds: " + fruits);

        // --- Removing elements ---
        fruits.remove("Apple");             // remove first occurrence by value
        fruits.remove(0);                   // remove by index
        fruits.removeIf(s -> s.length() > 6); // remove all matching a predicate
        System.out.println("After removes: " + fruits);

        // --- Searching ---
        List<String> sorted = new ArrayList<>(List.of("Apple", "Banana", "Cherry", "Date"));
        System.out.println("\nindexOf('Banana'): " + sorted.indexOf("Banana"));
        System.out.println("contains('Cherry'): " + sorted.contains("Cherry"));

        // Binary search requires a sorted list — O(log n) vs O(n) for indexOf
        Collections.sort(sorted);
        int idx = Collections.binarySearch(sorted, "Cherry");
        System.out.println("binarySearch('Cherry'): index " + idx);

        // --- Sorting ---
        List<String> names = new ArrayList<>(List.of("Charlie", "Alice", "Bob", "Dave"));
        Collections.sort(names);                                    // natural order
        System.out.println("\nSorted: " + names);
        names.sort((a, b) -> b.compareTo(a));                      // reverse order
        System.out.println("Reversed: " + names);
        names.sort(Comparator.comparingInt(String::length));        // by length
        System.out.println("By length: " + names);

        // --- subList: a view of a portion of the list ---
        List<Integer> numbers = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        List<Integer> middle = numbers.subList(3, 7);  // indices 3..6 (exclusive end)
        System.out.println("\nsubList(3,7): " + middle);
        middle.clear();  // modifying the subList modifies the original list
        System.out.println("After subList.clear(): " + numbers);

        // --- Immutable lists ---
        List<String> immutable = List.of("a", "b", "c");
        try {
            immutable.add("d");  // throws UnsupportedOperationException
        } catch (UnsupportedOperationException e) {
            System.out.println("\nList.of() is immutable — cannot add elements");
        }
    }
}
