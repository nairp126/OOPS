// ScheduledExecutorDemo.java — 08-Concurrency-Performance/02-Executors
// Concept: ScheduledExecutorService for delayed and periodic tasks
// Module: 08-Concurrency-Performance
//
// ScheduledExecutorService extends ExecutorService with scheduling capabilities:
//   schedule()             — run once after a delay
//   scheduleAtFixedRate()  — run repeatedly at a fixed interval (from start time)
//   scheduleWithFixedDelay — run repeatedly with a fixed delay between completions

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ScheduledExecutorDemo {

    public static void main(String[] args) throws InterruptedException {

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(2);

        // --- schedule(): run once after a delay ---
        System.out.println("Scheduling one-shot task (500ms delay)...");
        ScheduledFuture<?> oneShot = scheduler.schedule(
            () -> System.out.println("One-shot task executed!"),
            500, TimeUnit.MILLISECONDS
        );

        // --- scheduleAtFixedRate(): run every N ms regardless of task duration ---
        // If the task takes longer than the period, the next run starts immediately after
        AtomicInteger tickCount = new AtomicInteger(0);
        ScheduledFuture<?> ticker = scheduler.scheduleAtFixedRate(
            () -> System.out.println("Tick #" + tickCount.incrementAndGet()),
            100,   // initial delay
            200,   // period
            TimeUnit.MILLISECONDS
        );

        // Let the ticker run for ~1 second
        Thread.sleep(1100);
        ticker.cancel(false);  // stop the periodic task (false = don't interrupt if running)
        System.out.println("Ticker cancelled after " + tickCount.get() + " ticks");

        // --- scheduleWithFixedDelay(): N ms gap between end of one run and start of next ---
        // Better when task duration varies and you want consistent gaps
        ScheduledFuture<?> delayed = scheduler.scheduleWithFixedDelay(
            () -> {
                System.out.println("Fixed-delay task running...");
                try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            },
            0,    // start immediately
            300,  // 300ms after each completion
            TimeUnit.MILLISECONDS
        );

        Thread.sleep(800);
        delayed.cancel(false);

        scheduler.shutdown();
        scheduler.awaitTermination(2, TimeUnit.SECONDS);
        System.out.println("Scheduler shut down.");
    }
}
