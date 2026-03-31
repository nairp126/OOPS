// ListComparison.java — 12-Collections-Framework/01-Lists
// Concept: ArrayList vs LinkedList — performance characteristics and trade-offs
// Module: 12-Collections-Framework
//
// Both ArrayList and LinkedList implement the List interface, but their
// internal structures lead to very different performance profiles:
//
//   ArrayList  — backed by a resizable array
//                O(1) random access (get by index)
//                O(n) insertion/deletion in the middle (elements must shift)
//
//   LinkedList — backed by a doubly-linked list of nodes
//                O(n) random access (must traverse from head)
//                O(1) insertion/deletion at head/tail (just re-link pointers)
//
// Rule of thumb: use ArrayList by default; switch to LinkedList only when
// you need frequent head/tail insertions or queue/deque behaviour.

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListComparison {

    // Number of elements used in each benchmark — large enough to show a difference
    private static final int N = 100_000;

    public static void main(String[] args) {

        // ─── 1. CREATION ──────────────────────────────────────────────────────
        // Both are declared as List<Integer> — we program to the interface,
        // not the concrete type, which keeps the rest of the code flexible.
        List<Integer> arrayList  = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // ─── 2. BENCHMARK: add at end ─────────────────────────────────────────
        // ArrayList: amortised O(1) — occasionally resizes the backing array
        // LinkedList: O(1) — always just appends a new node at the tail
        long start = System.nanoTime();
        for (int i = 0; i < N; i++) {
            arrayList.add(i);          // append to end of the dynamic array
        }
        long arrayListAddTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < N; i++) {
            linkedList.add(i);         // append a new node to the tail of the chain
        }
        long linkedListAddTime = System.nanoTime() - start;

        System.out.println("=== Add at end (" + N + " elements) ===");
        System.out.printf("  ArrayList  : %,d ns%n", arrayListAddTime);
        System.out.printf("  LinkedList : %,d ns%n", linkedListAddTime);
        System.out.println("  Both are fast here; ArrayList is often faster due to cache locality.");

        // ─── 3. BENCHMARK: random access (get by index) ───────────────────────
        // ArrayList: O(1) — index directly into the backing array
        // LinkedList: O(n) — must walk the chain from the head to reach index i
        int sum = 0;  // accumulate to prevent the JIT from optimising the loop away

        start = System.nanoTime();
        for (int i = 0; i < N; i++) {
            sum += arrayList.get(i);   // direct array index — very fast
        }
        long arrayListGetTime = System.nanoTime() - start;

        sum = 0;
        start = System.nanoTime();
        for (int i = 0; i < N; i++) {
            sum += linkedList.get(i);  // traverses from head each time — very slow
        }
        long linkedListGetTime = System.nanoTime() - start;

        System.out.println("\n=== Random access get(i) (" + N + " reads) ===");
        System.out.printf("  ArrayList  : %,d ns%n", arrayListGetTime);
        System.out.printf("  LinkedList : %,d ns%n", linkedListGetTime);
        System.out.println("  ArrayList wins decisively — LinkedList get(i) is O(n).");
        System.out.println("  (sum=" + sum + " — printed to prevent dead-code elimination)");

        // ─── 4. BENCHMARK: insert at the beginning ────────────────────────────
        // ArrayList: O(n) — every existing element must shift one position right
        // LinkedList: O(1) — just prepend a new node and update the head pointer
        List<Integer> alSmall  = new ArrayList<>();
        List<Integer> llSmall  = new LinkedList<>();
        int smallN = 10_000;  // smaller N because ArrayList insert-at-0 is very slow

        start = System.nanoTime();
        for (int i = 0; i < smallN; i++) {
            alSmall.add(0, i);         // insert at index 0 — shifts all existing elements
        }
        long arrayListInsertTime = System.nanoTime() - start;

        start = System.nanoTime();
        for (int i = 0; i < smallN; i++) {
            ((LinkedList<Integer>) llSmall).addFirst(i);  // prepend — O(1) pointer update
        }
        long linkedListInsertTime = System.nanoTime() - start;

        System.out.println("\n=== Insert at beginning (" + smallN + " inserts) ===");
        System.out.printf("  ArrayList  : %,d ns%n", arrayListInsertTime);
        System.out.printf("  LinkedList : %,d ns%n", linkedListInsertTime);
        System.out.println("  LinkedList wins — head insertion is O(1) vs O(n) for ArrayList.");

        // ─── 5. BENCHMARK: remove from the middle ─────────────────────────────
        // ArrayList: O(n) — elements after the removed index must shift left
        // LinkedList: O(n) to find the node, then O(1) to unlink it
        // (For mid-list removal, both are O(n) — LinkedList's advantage is with iterators)
        List<Integer> alMid = new ArrayList<>();
        List<Integer> llMid = new LinkedList<>();
        int midN = 5_000;

        for (int i = 0; i < midN; i++) { alMid.add(i); }
        for (int i = 0; i < midN; i++) { llMid.add(i); }

        start = System.nanoTime();
        while (!alMid.isEmpty()) {
            alMid.remove(alMid.size() / 2);  // always remove the middle element
        }
        long arrayListRemoveTime = System.nanoTime() - start;

        start = System.nanoTime();
        while (!llMid.isEmpty()) {
            llMid.remove(llMid.size() / 2);  // same — must traverse to find the midpoint
        }
        long linkedListRemoveTime = System.nanoTime() - start;

        System.out.println("\n=== Remove from middle (" + midN + " removes) ===");
        System.out.printf("  ArrayList  : %,d ns%n", arrayListRemoveTime);
        System.out.printf("  LinkedList : %,d ns%n", linkedListRemoveTime);
        System.out.println("  Both are O(n) here; ArrayList often wins due to cache efficiency.");

        // ─── 6. SUMMARY ───────────────────────────────────────────────────────
        System.out.println("\n=== Summary: When to use each ===");
        System.out.println("  ArrayList  → default choice; fast iteration and random access");
        System.out.println("  LinkedList → frequent head/tail inserts; implementing a queue/deque");
    }
}
