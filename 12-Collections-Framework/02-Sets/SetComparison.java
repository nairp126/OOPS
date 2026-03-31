// SetComparison.java — 12-Collections-Framework/02-Sets
// Concept: HashSet vs TreeSet vs LinkedHashSet — ordering and performance
// Module: 12-Collections-Framework
//
// All three implement the Set interface, which means:
//   • No duplicate elements — adding an element already present is a no-op
//   • No index-based access — you iterate, not get(i)
//
// They differ in how they order elements and their performance:
//
//   HashSet        — hash table; O(1) avg add/contains; NO guaranteed order
//   TreeSet        — red-black tree; O(log n) add/contains; SORTED order
//   LinkedHashSet  — hash table + linked list; O(1) avg; INSERTION order
//
// Choosing the right Set:
//   • Need fast membership test, don't care about order → HashSet
//   • Need elements sorted (or range queries)           → TreeSet
//   • Need to preserve the order elements were added    → LinkedHashSet

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetComparison {

    public static void main(String[] args) {

        // ─── Source data — intentionally out of alphabetical order ────────────
        // We use the same input for all three sets so the ordering difference
        // is clearly visible in the output.
        List<String> fruits = List.of(
            "Mango", "Apple", "Banana", "Cherry", "Apple", "Mango", "Date"
        );
        // Note: "Apple" and "Mango" appear twice — Sets will reject the duplicates.

        System.out.println("Input (with duplicates): " + fruits);
        System.out.println();

        // ─── 1. HashSet — no guaranteed order ─────────────────────────────────
        // Internally uses a hash table; each element is placed in a bucket
        // determined by its hashCode(). Iteration order is unpredictable.
        Set<String> hashSet = new HashSet<>(fruits);  // constructor accepts any Collection
        System.out.println("HashSet (no order guarantee): " + hashSet);
        // Duplicates are silently dropped; order varies between JVM runs.

        // ─── 2. TreeSet — sorted order ────────────────────────────────────────
        // Internally uses a red-black tree; elements are kept in their natural
        // sorted order (Comparable) or by a supplied Comparator.
        Set<String> treeSet = new TreeSet<>(fruits);
        System.out.println("TreeSet  (sorted order)     : " + treeSet);
        // Expected: [Apple, Banana, Cherry, Date, Mango] — alphabetical

        // ─── 3. LinkedHashSet — insertion order ───────────────────────────────
        // Extends HashSet with a doubly-linked list that tracks insertion order.
        // Iteration always replays elements in the order they were first added.
        Set<String> linkedHashSet = new LinkedHashSet<>(fruits);
        System.out.println("LinkedHashSet (insert order): " + linkedHashSet);
        // Expected: [Mango, Apple, Banana, Cherry, Date] — first-seen order

        // ─── 4. Duplicate rejection demo ──────────────────────────────────────
        System.out.println("\n--- Duplicate rejection ---");
        Set<String> demo = new LinkedHashSet<>();
        boolean added1 = demo.add("Java");    // true  — new element
        boolean added2 = demo.add("Python");  // true  — new element
        boolean added3 = demo.add("Java");    // false — already present, no-op
        System.out.println("add(\"Java\")   → " + added1);
        System.out.println("add(\"Python\") → " + added2);
        System.out.println("add(\"Java\")   → " + added3 + "  (duplicate rejected)");
        System.out.println("Set contents: " + demo);

        // ─── 5. Membership test — contains() ──────────────────────────────────
        // All three sets support contains(); HashSet and LinkedHashSet are O(1) avg,
        // TreeSet is O(log n).
        System.out.println("\n--- Membership test (contains) ---");
        System.out.println("hashSet.contains(\"Apple\")  → " + hashSet.contains("Apple"));
        System.out.println("hashSet.contains(\"Grape\")  → " + hashSet.contains("Grape"));
        System.out.println("treeSet.contains(\"Cherry\") → " + treeSet.contains("Cherry"));

        // ─── 6. TreeSet range operations ──────────────────────────────────────
        // TreeSet exposes SortedSet/NavigableSet methods for range queries —
        // these are not available on HashSet or LinkedHashSet.
        System.out.println("\n--- TreeSet range operations ---");
        TreeSet<String> nav = new TreeSet<>(fruits);  // cast to TreeSet to access extra methods
        System.out.println("headSet(\"Cherry\") — elements < Cherry : " + nav.headSet("Cherry"));
        System.out.println("tailSet(\"Cherry\") — elements >= Cherry: " + nav.tailSet("Cherry"));
        System.out.println("subSet(\"B\",\"D\")  — elements in [B,D) : " + nav.subSet("B", "D"));
        System.out.println("first() : " + nav.first());  // smallest element
        System.out.println("last()  : " + nav.last());   // largest element

        // ─── 7. Set operations: union, intersection, difference ───────────────
        // Java Sets support bulk operations via addAll / retainAll / removeAll.
        System.out.println("\n--- Set algebra ---");
        Set<Integer> setA = new HashSet<>(List.of(1, 2, 3, 4, 5));
        Set<Integer> setB = new HashSet<>(List.of(3, 4, 5, 6, 7));

        Set<Integer> union = new HashSet<>(setA);
        union.addAll(setB);                  // union: all elements from both sets
        System.out.println("A ∪ B (union)       : " + new TreeSet<>(union));

        Set<Integer> intersection = new HashSet<>(setA);
        intersection.retainAll(setB);        // intersection: only elements in both
        System.out.println("A ∩ B (intersection): " + new TreeSet<>(intersection));

        Set<Integer> difference = new HashSet<>(setA);
        difference.removeAll(setB);          // difference: elements in A but not B
        System.out.println("A \\ B (difference)  : " + new TreeSet<>(difference));

        // ─── 8. Performance summary ────────────────────────────────────────────
        System.out.println("\n=== Performance summary ===");
        System.out.println("  HashSet       — O(1) avg add/contains/remove; no order");
        System.out.println("  TreeSet       — O(log n) add/contains/remove; sorted");
        System.out.println("  LinkedHashSet — O(1) avg add/contains/remove; insertion order");
    }
}
