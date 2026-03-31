// ArrayListVsLinkedList.java — 04-Data-Structures/02-Lists
// Concept: Performance comparison between ArrayList and LinkedList
// Module: 04-Data-Structures
//
// ArrayList  — backed by a resizable array
//   • O(1) get by index (random access)
//   • O(n) insert/delete in the middle (shifts elements)
//   • O(1) amortized add at the end
//
// LinkedList — doubly-linked chain of nodes
//   • O(n) get by index (must traverse from head)
//   • O(1) insert/delete at head or tail
//   • O(n) insert/delete in the middle (must find the node first)

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayListVsLinkedList {

    // Time a list operation and return elapsed nanoseconds
    static long time(Runnable op) {
        long start = System.nanoTime();
        op.run();
        return System.nanoTime() - start;
    }

    public static void main(String[] args) {
        int n = 100_000;  // number of elements

        ArrayList<Integer>  arrayList  = new ArrayList<>();
        LinkedList<Integer> linkedList = new LinkedList<>();

        // --- Add at end: both are O(1) amortized ---
        long tArrayAdd = time(() -> { for (int i = 0; i < n; i++) arrayList.add(i); });
        long tLinkedAdd = time(() -> { for (int i = 0; i < n; i++) linkedList.add(i); });
        System.out.printf("Add %,d at end  — ArrayList: %,d ns  LinkedList: %,d ns%n",
                          n, tArrayAdd, tLinkedAdd);

        // --- Random access (get by index): ArrayList wins ---
        long tArrayGet = time(() -> { for (int i = 0; i < n; i++) arrayList.get(i); });
        long tLinkedGet = time(() -> { for (int i = 0; i < n; i++) linkedList.get(i); });
        System.out.printf("Get by index   — ArrayList: %,d ns  LinkedList: %,d ns%n",
                          tArrayGet, tLinkedGet);

        // --- Insert at front: LinkedList wins ---
        long tArrayFront  = time(() -> { for (int i = 0; i < 1000; i++) arrayList.add(0, i); });
        long tLinkedFront = time(() -> { for (int i = 0; i < 1000; i++) linkedList.addFirst(i); });
        System.out.printf("Insert at front (1000x) — ArrayList: %,d ns  LinkedList: %,d ns%n",
                          tArrayFront, tLinkedFront);

        // --- When to use which ---
        System.out.println("\nGuideline:");
        System.out.println("  ArrayList  → frequent random access, rare insertions in the middle");
        System.out.println("  LinkedList → frequent insertions/deletions at head/tail (queue/deque)");
    }
}
