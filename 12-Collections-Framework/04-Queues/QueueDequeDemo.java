// QueueDequeDemo.java — 12-Collections-Framework/04-Queues
// Concept: Queue and Deque — FIFO queues and double-ended queues
// Module: 12-Collections-Framework
//
// Queue — a single-ended FIFO (First-In, First-Out) structure.
//   Elements enter at the tail and leave at the head.
//   Think of a checkout line: the first person in is the first served.
//
// Deque (double-ended queue) — extends Queue; supports insert/remove at BOTH ends.
//   Can be used as a queue (FIFO) or a stack (LIFO).
//   Think of a deck of cards: you can deal from the top or the bottom.
//
// Key implementations:
//   ArrayDeque  — backed by a resizable array; preferred for most use-cases
//   LinkedList  — also implements Deque; slightly more memory per element
//
// Queue API:
//   offer(e)  — add to tail (returns false if capacity exceeded, never throws)
//   poll()    — remove and return head (returns null if empty, never throws)
//   peek()    — inspect head without removing (returns null if empty)
//
// Deque extras:
//   offerFirst(e) / push(e)  — add to front
//   offerLast(e)             — add to back (same as offer)
//   pollFirst() / pop()      — remove from front (same as poll)
//   pollLast()               — remove from back
//   peekFirst() / peekLast() — inspect without removing

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class QueueDequeDemo {

    public static void main(String[] args) {

        // ─── 1. LinkedList as a Queue (FIFO) ──────────────────────────────────
        // LinkedList implements both List and Deque, so it can act as a Queue.
        // Useful when you need a queue and also need to iterate by index
        // (though ArrayDeque is faster for pure queue operations).
        System.out.println("=== 1. LinkedList as Queue (FIFO) ===");

        Queue<String> queue = new LinkedList<>();

        // offer() — add to the tail of the queue; returns true on success
        queue.offer("Task-A");   // queue: [Task-A]
        queue.offer("Task-B");   // queue: [Task-A, Task-B]
        queue.offer("Task-C");   // queue: [Task-A, Task-B, Task-C]
        System.out.println("Queue after offers: " + queue);

        // peek() — inspect the head without removing it; returns null if empty
        String head = queue.peek();
        System.out.println("peek() → " + head + "  (queue unchanged: " + queue + ")");

        // poll() — remove and return the head; returns null if empty (safe, no exception)
        String first = queue.poll();   // removes Task-A
        System.out.println("poll() → " + first + "  (queue now: " + queue + ")");

        String second = queue.poll();  // removes Task-B
        System.out.println("poll() → " + second + "  (queue now: " + queue + ")");

        // Polling an empty queue returns null — no exception thrown
        queue.poll(); // removes Task-C
        String fromEmpty = queue.poll();
        System.out.println("poll() on empty → " + fromEmpty + "  (null, not an exception)");

        // ─── 2. ArrayDeque as a Queue (FIFO) ──────────────────────────────────
        // ArrayDeque is the preferred Queue implementation — faster than LinkedList
        // because it avoids per-node object allocation.
        System.out.println("\n=== 2. ArrayDeque as Queue (FIFO) ===");

        Queue<Integer> taskQueue = new ArrayDeque<>();

        // Simulate a task scheduler: enqueue jobs, process them in order
        for (int jobId = 1; jobId <= 5; jobId++) {
            taskQueue.offer(jobId);   // enqueue job at the tail
        }
        System.out.println("Jobs queued: " + taskQueue);

        System.out.print("Processing jobs: ");
        while (!taskQueue.isEmpty()) {
            int job = taskQueue.poll();   // dequeue from the head — FIFO order
            System.out.print(job + " ");
        }
        System.out.println("(done)");

        // ─── 3. ArrayDeque as a Deque (double-ended) ──────────────────────────
        // Deque allows insertion and removal at both ends.
        System.out.println("\n=== 3. ArrayDeque as Deque (double-ended) ===");

        Deque<String> deque = new ArrayDeque<>();

        // offerLast / offer — add to the back (tail)
        deque.offerLast("Middle");   // deque: [Middle]
        deque.offerLast("End");      // deque: [Middle, End]

        // offerFirst — add to the front (head)
        deque.offerFirst("Start");   // deque: [Start, Middle, End]

        System.out.println("Deque after mixed inserts: " + deque);

        // peekFirst / peekLast — inspect without removing
        System.out.println("peekFirst() → " + deque.peekFirst());  // Start
        System.out.println("peekLast()  → " + deque.peekLast());   // End

        // pollFirst — remove from the front
        System.out.println("pollFirst() → " + deque.pollFirst());  // Start
        System.out.println("Deque now: " + deque);

        // pollLast — remove from the back
        System.out.println("pollLast()  → " + deque.pollLast());   // End
        System.out.println("Deque now: " + deque);

        // ─── 4. ArrayDeque as a Stack (LIFO) ──────────────────────────────────
        // Deque can replace the legacy java.util.Stack class.
        // push() adds to the front; pop() removes from the front — LIFO behaviour.
        System.out.println("\n=== 4. ArrayDeque as Stack (LIFO) ===");

        Deque<String> stack = new ArrayDeque<>();

        // push(e) — equivalent to offerFirst(e); adds to the top of the stack
        stack.push("Frame-1");   // stack: [Frame-1]
        stack.push("Frame-2");   // stack: [Frame-2, Frame-1]
        stack.push("Frame-3");   // stack: [Frame-3, Frame-2, Frame-1]
        System.out.println("Stack after pushes: " + stack);

        // peek() — inspect the top without removing
        System.out.println("peek() (top) → " + stack.peek());  // Frame-3

        // pop() — equivalent to pollFirst(); removes from the top — LIFO order
        System.out.println("pop() → " + stack.pop());  // Frame-3
        System.out.println("pop() → " + stack.pop());  // Frame-2
        System.out.println("Stack now: " + stack);

        // ─── 5. Practical: palindrome checker using a Deque ───────────────────
        // A Deque is perfect for palindrome checking: compare front and back
        // characters simultaneously, working inward.
        System.out.println("\n=== 5. Practical: palindrome checker ===");
        checkPalindrome("racecar");
        checkPalindrome("hello");
        checkPalindrome("madam");
        checkPalindrome("java");

        // ─── 6. API comparison summary ────────────────────────────────────────
        System.out.println("\n=== 6. API summary ===");
        System.out.println("  Queue  : offer(tail) | poll(head) | peek(head)");
        System.out.println("  Deque  : offerFirst/Last | pollFirst/Last | peekFirst/Last");
        System.out.println("  Stack  : push(front) | pop(front) | peek(front)");
        System.out.println("  Prefer ArrayDeque over LinkedList for pure queue/stack use.");
    }

    /**
     * Checks whether a word is a palindrome using a Deque.
     * Characters are loaded into the deque, then compared from both ends inward.
     */
    private static void checkPalindrome(String word) {
        Deque<Character> deque = new ArrayDeque<>();

        // Load each character into the deque (left-to-right = front-to-back)
        for (char c : word.toCharArray()) {
            deque.offerLast(c);   // append each character to the tail
        }

        boolean isPalindrome = true;
        // Compare the front and back characters, shrinking inward each iteration
        while (deque.size() > 1) {
            char front = deque.pollFirst();  // remove from front
            char back  = deque.pollLast();   // remove from back
            if (front != back) {
                isPalindrome = false;
                break;  // mismatch found — not a palindrome
            }
        }

        System.out.println("  \"" + word + "\" is" + (isPalindrome ? "" : " NOT") + " a palindrome");
    }
}
