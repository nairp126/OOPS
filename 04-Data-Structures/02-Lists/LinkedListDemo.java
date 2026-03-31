/**
 * Module: 04-Data-Structures
 * Concept: LinkedList — a doubly-linked list that implements both List and Deque.
 *
 * Unlike ArrayList (backed by an array), LinkedList stores each element in a
 * "node" that holds a value plus pointers to the previous and next nodes.
 * This makes insertions/deletions at the head or tail O(1), but random access O(n).
 */

import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListDemo {

    public static void main(String[] args) {

        // ── 1. CREATION ──────────────────────────────────────────────────────
        // LinkedList<E> implements List<E> and Deque<E>
        LinkedList<String> tasks = new LinkedList<>();

        // ── 2. ADDING ELEMENTS ───────────────────────────────────────────────
        tasks.addLast("Write tests");          // append to tail  — O(1)
        tasks.addLast("Review PR");
        tasks.addLast("Deploy to staging");

        tasks.addFirst("Check emails");        // prepend to head — O(1)

        tasks.add(2, "Fix critical bug");      // insert at index 2 — O(n) to traverse

        System.out.println("After adding: " + tasks);
        // [Check emails, Write tests, Fix critical bug, Review PR, Deploy to staging]

        // ── 3. ACCESSING ELEMENTS ────────────────────────────────────────────
        System.out.println("First task : " + tasks.getFirst());  // O(1) — head pointer
        System.out.println("Last task  : " + tasks.getLast());   // O(1) — tail pointer
        System.out.println("Index 2    : " + tasks.get(2));      // O(n) — must traverse

        // ── 4. REMOVING ELEMENTS ─────────────────────────────────────────────
        String done = tasks.removeFirst();     // remove head — O(1)
        System.out.println("Completed  : " + done);

        tasks.removeLast();                    // remove tail — O(1)

        tasks.remove(1);                       // remove by index — O(n) to find node

        System.out.println("Remaining  : " + tasks);

        // ── 5. UTILITY METHODS ───────────────────────────────────────────────
        System.out.println("Size       : " + tasks.size());
        System.out.println("Contains 'Review PR': " + tasks.contains("Review PR"));

        // ── 6. ITERATION — for-each loop ─────────────────────────────────────
        System.out.println("\n--- Today's Tasks ---");
        for (String task : tasks) {           // internally uses the list's iterator
            System.out.println("  • " + task);
        }

        // ── 7. USING AS A DEQUE (double-ended queue) ─────────────────────────
        // LinkedList also implements Deque, so it can act as a stack or queue.
        LinkedList<String> history = new LinkedList<>();

        history.push("action_1");  // push() adds to the FRONT (same as addFirst)
        history.push("action_2");
        history.push("action_3");

        System.out.println("\n--- Undo History (Deque/Stack mode) ---");
        System.out.println("Stack: " + history);

        String undone = history.pop();         // pop() removes from the FRONT — O(1)
        System.out.println("Undone: " + undone);
        System.out.println("After undo: " + history);

        // ── 8. PERFORMANCE NOTE ──────────────────────────────────────────────
        // Use LinkedList when:
        //   • You frequently add/remove at the head or tail
        //   • You need a Queue or Deque
        // Prefer ArrayList when:
        //   • You need fast random access (get by index)
        //   • Memory overhead of node pointers matters
    }
}
