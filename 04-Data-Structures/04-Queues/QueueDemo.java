/**
 * Module: 04-Data-Structures
 * Concept: Queue — a First-In, First-Out (FIFO) data structure.
 *
 * Think of a queue as a line at a coffee shop: the first person to join
 * the line is the first person to be served. New people join at the back
 * (tail) and leave from the front (head).
 *
 * Java's Queue interface is commonly implemented by LinkedList and ArrayDeque.
 * We use LinkedList here because it is the most common teaching example.
 */

import java.util.LinkedList;
import java.util.Queue;

public class QueueDemo {

    public static void main(String[] args) {

        // ── 1. BASIC QUEUE OPERATIONS ─────────────────────────────────────────
        // Declare as Queue<E> (interface) backed by LinkedList
        Queue<String> printQueue = new LinkedList<>();

        // offer() — add an element to the TAIL of the queue — O(1)
        // (prefer offer() over add(); offer() returns false on failure, add() throws)
        printQueue.offer("Document_A.pdf");
        printQueue.offer("Report_Q3.docx");
        printQueue.offer("Invoice_007.pdf");

        System.out.println("Print queue: " + printQueue);

        // peek() — look at the HEAD element WITHOUT removing it — O(1)
        // Returns null if the queue is empty (safe alternative to element())
        System.out.println("Next to print (peek): " + printQueue.peek());

        // poll() — remove and return the HEAD element — O(1)
        // Returns null if the queue is empty (safe alternative to remove())
        String printed = printQueue.poll();
        System.out.println("Printed: " + printed);
        System.out.println("Queue after poll: " + printQueue);

        // isEmpty() and size()
        System.out.println("Is empty? " + printQueue.isEmpty());
        System.out.println("Jobs remaining: " + printQueue.size());

        // ── 2. PRACTICAL EXAMPLE: TASK SCHEDULER ─────────────────────────────
        // Simulate a simple round-robin task scheduler.
        // Each task gets one "time slice" per cycle; if not done, it re-queues.
        System.out.println("\n--- Task Scheduler ---");

        Queue<String> scheduler = new LinkedList<>();
        scheduler.offer("Task-A");
        scheduler.offer("Task-B");
        scheduler.offer("Task-C");

        int cycles = 0;
        int maxCycles = 6;  // run for 6 time slices total

        while (!scheduler.isEmpty() && cycles < maxCycles) {
            String current = scheduler.poll();  // dequeue the next task
            cycles++;
            System.out.println("Cycle " + cycles + ": running " + current);

            // Simulate: Task-B finishes after its first slice; others re-queue
            if (!current.equals("Task-B")) {
                scheduler.offer(current);       // re-enqueue unfinished tasks
            } else {
                System.out.println("  → " + current + " completed!");
            }
        }

        System.out.println("Remaining in queue: " + scheduler);

        // ── 3. POLL ON EMPTY QUEUE ────────────────────────────────────────────
        // poll() returns null instead of throwing an exception — safe to call
        Queue<Integer> empty = new LinkedList<>();
        System.out.println("\nPoll on empty queue: " + empty.poll());  // null, no crash
        System.out.println("Peek on empty queue: " + empty.peek());   // null, no crash
    }
}
