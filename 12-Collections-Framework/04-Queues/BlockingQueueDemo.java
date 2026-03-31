// BlockingQueueDemo.java — 12-Collections-Framework/04-Queues
// Concept: BlockingQueue — thread-safe queue for producer-consumer pattern
// Module: 12-Collections-Framework
//
// BlockingQueue extends Queue with blocking operations:
//   put(e)   — blocks if the queue is full (waits for space)
//   take()   — blocks if the queue is empty (waits for an element)
//
// This makes it perfect for the producer-consumer pattern without
// manual synchronization (no wait/notify needed).
//
// Implementations:
//   ArrayBlockingQueue  — bounded, backed by an array
//   LinkedBlockingQueue — optionally bounded, backed by linked nodes
//   PriorityBlockingQueue — unbounded, priority-ordered

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class BlockingQueueDemo {

    public static void main(String[] args) throws InterruptedException {

        // Bounded queue with capacity 5
        BlockingQueue<String> queue = new ArrayBlockingQueue<>(5);
        AtomicInteger produced = new AtomicInteger(0);
        AtomicInteger consumed = new AtomicInteger(0);

        // --- Producer thread: generates tasks ---
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 10; i++) {
                    String task = "Task-" + i;
                    queue.put(task);  // blocks if queue is full (capacity=5)
                    System.out.println("[Producer] Added: " + task + " (queue size: " + queue.size() + ")");
                    produced.incrementAndGet();
                    Thread.sleep(50);  // simulate work
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        // --- Consumer thread: processes tasks ---
        Thread consumer = new Thread(() -> {
            try {
                while (true) {
                    // poll with timeout — returns null if nothing arrives within 500ms
                    String task = queue.poll(500, TimeUnit.MILLISECONDS);
                    if (task == null) break;  // no more tasks
                    System.out.println("[Consumer] Processing: " + task);
                    consumed.incrementAndGet();
                    Thread.sleep(100);  // simulate slower processing
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();

        System.out.println("\nProduced: " + produced.get() + ", Consumed: " + consumed.get());

        // --- offer() and poll() (non-blocking alternatives) ---
        BlockingQueue<Integer> bq = new ArrayBlockingQueue<>(3);
        System.out.println("\nnon-blocking offer/poll:");
        System.out.println("offer(1): " + bq.offer(1));  // true
        System.out.println("offer(2): " + bq.offer(2));  // true
        System.out.println("offer(3): " + bq.offer(3));  // true
        System.out.println("offer(4): " + bq.offer(4));  // false — queue full
        System.out.println("poll():   " + bq.poll());    // 1
        System.out.println("poll():   " + bq.poll());    // 2
    }
}
