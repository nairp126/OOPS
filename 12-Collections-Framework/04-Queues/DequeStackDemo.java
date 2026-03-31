// DequeStackDemo.java — 12-Collections-Framework/04-Queues
// Concept: Deque as both a Stack and a Queue
// Module: 12-Collections-Framework
//
// Deque (Double-Ended Queue) supports insertion and removal at both ends.
// It can be used as:
//   Stack (LIFO): push/pop/peek at the front
//   Queue (FIFO): offer at back, poll from front
//
// ArrayDeque is the preferred implementation — faster than LinkedList for both.
// The legacy Stack class is deprecated in favor of Deque.

import java.util.ArrayDeque;
import java.util.Deque;

public class DequeStackDemo {

    public static void main(String[] args) {

        // --- Using Deque as a Stack (LIFO) ---
        Deque<String> stack = new ArrayDeque<>();
        System.out.println("=== Stack (LIFO) ===");
        stack.push("First");   // push = addFirst
        stack.push("Second");
        stack.push("Third");
        System.out.println("Stack: " + stack);
        System.out.println("peek(): " + stack.peek());   // look at top without removing
        System.out.println("pop():  " + stack.pop());    // remove from top
        System.out.println("pop():  " + stack.pop());
        System.out.println("Stack after pops: " + stack);

        // --- Using Deque as a Queue (FIFO) ---
        Deque<String> queue = new ArrayDeque<>();
        System.out.println("\n=== Queue (FIFO) ===");
        queue.offer("First");   // offer = addLast
        queue.offer("Second");
        queue.offer("Third");
        System.out.println("Queue: " + queue);
        System.out.println("peek():  " + queue.peek());   // look at front
        System.out.println("poll():  " + queue.poll());   // remove from front
        System.out.println("poll():  " + queue.poll());
        System.out.println("Queue after polls: " + queue);

        // --- Double-ended operations ---
        Deque<Integer> deque = new ArrayDeque<>();
        System.out.println("\n=== Double-ended operations ===");
        deque.addFirst(3);   // [3]
        deque.addFirst(2);   // [2, 3]
        deque.addFirst(1);   // [1, 2, 3]
        deque.addLast(4);    // [1, 2, 3, 4]
        deque.addLast(5);    // [1, 2, 3, 4, 5]
        System.out.println("Deque: " + deque);
        System.out.println("peekFirst(): " + deque.peekFirst());  // 1
        System.out.println("peekLast():  " + deque.peekLast());   // 5
        System.out.println("pollFirst(): " + deque.pollFirst());  // removes 1
        System.out.println("pollLast():  " + deque.pollLast());   // removes 5
        System.out.println("After: " + deque);

        // --- Palindrome check using Deque ---
        System.out.println("\n=== Palindrome check ===");
        String[] words = {"racecar", "hello", "level", "world"};
        for (String word : words) {
            Deque<Character> chars = new ArrayDeque<>();
            for (char c : word.toCharArray()) chars.addLast(c);
            boolean isPalindrome = true;
            while (chars.size() > 1) {
                if (!chars.pollFirst().equals(chars.pollLast())) {
                    isPalindrome = false;
                    break;
                }
            }
            System.out.printf("  %-10s → %s%n", word, isPalindrome ? "palindrome" : "not a palindrome");
        }
    }
}
