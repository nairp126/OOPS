// SetOperations.java — 12-Collections-Framework/02-Sets
// Concept: Set mathematical operations — union, intersection, difference
// Module: 12-Collections-Framework
//
// A Set contains no duplicate elements.  Java provides three main implementations:
//   HashSet      — O(1) add/contains/remove, no ordering
//   LinkedHashSet — O(1) operations, insertion order preserved
//   TreeSet      — O(log n) operations, sorted order
//
// Sets support mathematical set operations via addAll, retainAll, removeAll.

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetOperations {

    public static void main(String[] args) {

        Set<Integer> setA = new HashSet<>(Set.of(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(Set.of(3, 4, 5, 6, 7));

        System.out.println("Set A: " + new TreeSet<>(setA));  // TreeSet for sorted display
        System.out.println("Set B: " + new TreeSet<>(setB));

        // --- Union: all elements from both sets ---
        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);  // addAll adds all elements from setB (duplicates ignored)
        System.out.println("\nUnion (A ∪ B): " + new TreeSet<>(union));

        // --- Intersection: only elements in both sets ---
        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);  // retainAll removes elements NOT in setB
        System.out.println("Intersection (A ∩ B): " + new TreeSet<>(intersection));

        // --- Difference: elements in A but not in B ---
        Set<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);  // removeAll removes elements that are in setB
        System.out.println("Difference (A \\ B): " + new TreeSet<>(difference));

        // --- Symmetric difference: elements in either but not both ---
        Set<Integer> symDiff = new HashSet<>(union);
        symDiff.removeAll(intersection);
        System.out.println("Symmetric diff (A △ B): " + new TreeSet<>(symDiff));

        // --- Subset check ---
        Set<Integer> subset = Set.of(3, 4, 5);
        System.out.println("\n{3,4,5} ⊆ A? " + setA.containsAll(subset));  // true
        System.out.println("{3,4,5} ⊆ B? " + setB.containsAll(subset));  // true

        // --- Deduplication use case ---
        String[] words = {"apple", "banana", "apple", "cherry", "banana", "date"};
        Set<String> unique = new HashSet<>();
        for (String w : words) unique.add(w);
        System.out.println("\nDeduplicated: " + new TreeSet<>(unique));
        System.out.println("Original count: " + words.length + ", unique: " + unique.size());
    }
}
