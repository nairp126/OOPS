// PriorityQueueDemo.java — 04-Data-Structures/04-Queues
// Concept: PriorityQueue — a queue that dequeues the highest-priority item first
// Module: 04-Data-Structures
//
// A PriorityQueue does NOT follow strict FIFO order.
// Instead, poll() always returns the element with the lowest natural order
// (or the highest priority according to a custom Comparator).
// Internally it uses a min-heap data structure.

import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueDemo {

    static class Task {
        String name;
        int priority;  // lower number = higher priority (1 = urgent, 5 = low)

        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        @Override
        public String toString() {
            return "[P" + priority + "] " + name;
        }
    }

    public static void main(String[] args) {

        // --- Natural ordering: Integer min-heap ---
        // poll() always returns the smallest integer
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(30);
        minHeap.offer(10);
        minHeap.offer(50);
        minHeap.offer(20);

        System.out.print("Min-heap poll order: ");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " ");  // 10 20 30 50
        }
        System.out.println();

        // --- Max-heap using reversed comparator ---
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.offer(30);
        maxHeap.offer(10);
        maxHeap.offer(50);
        maxHeap.offer(20);

        System.out.print("Max-heap poll order: ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " ");  // 50 30 20 10
        }
        System.out.println();

        // --- Custom object: tasks ordered by priority number ---
        PriorityQueue<Task> taskQueue = new PriorityQueue<>(
            Comparator.comparingInt(t -> t.priority)  // lowest priority number first
        );

        taskQueue.offer(new Task("Write report",    3));
        taskQueue.offer(new Task("Fix critical bug", 1));
        taskQueue.offer(new Task("Team meeting",    2));
        taskQueue.offer(new Task("Update docs",     4));
        taskQueue.offer(new Task("Code review",     2));

        System.out.println("\nTask execution order (by priority):");
        while (!taskQueue.isEmpty()) {
            System.out.println("  " + taskQueue.poll());
        }
    }
}
