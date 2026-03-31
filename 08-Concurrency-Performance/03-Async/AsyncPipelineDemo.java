// AsyncPipelineDemo.java — 08-Concurrency-Performance/03-Async
// Concept: Building an async data processing pipeline with CompletableFuture
// Module: 08-Concurrency-Performance
//
// Real-world async pipelines: fetch → validate → transform → persist
// Each stage runs asynchronously; stages are chained with thenApplyAsync/thenComposeAsync.

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AsyncPipelineDemo {

    record Order(int id, String product, double amount) {}
    record ValidatedOrder(Order order, boolean valid, String reason) {}
    record ProcessedOrder(int id, double finalAmount, String status) {}

    static void log(String msg) {
        System.out.printf("[%s] %s%n", Thread.currentThread().getName(), msg);
    }

    // Stage 1: fetch order (simulates DB/API call)
    static CompletableFuture<Order> fetchOrder(int id, ExecutorService pool) {
        return CompletableFuture.supplyAsync(() -> {
            log("Fetching order " + id);
            try { Thread.sleep(20); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
            return new Order(id, "Widget", 99.99);
        }, pool);
    }

    // Stage 2: validate
    static ValidatedOrder validate(Order order) {
        log("Validating order " + order.id());
        if (order.amount() <= 0) return new ValidatedOrder(order, false, "Invalid amount");
        return new ValidatedOrder(order, true, "OK");
    }

    // Stage 3: apply discount
    static ProcessedOrder applyDiscount(ValidatedOrder vo) {
        log("Processing order " + vo.order().id());
        if (!vo.valid()) return new ProcessedOrder(vo.order().id(), 0, "REJECTED: " + vo.reason());
        double discounted = vo.order().amount() * 0.9;  // 10% discount
        return new ProcessedOrder(vo.order().id(), discounted, "APPROVED");
    }

    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(4);

        // Build the async pipeline for 3 orders in parallel
        CompletableFuture<?>[] pipelines = new CompletableFuture[3];
        for (int i = 1; i <= 3; i++) {
            final int orderId = i;
            pipelines[i - 1] = fetchOrder(orderId, pool)
                .thenApply(AsyncPipelineDemo::validate)    // runs on pool thread
                .thenApply(AsyncPipelineDemo::applyDiscount)
                .thenAccept(result ->                       // terminal: consume the result
                    log("Result: " + result));
        }

        // Wait for all pipelines to complete
        CompletableFuture.allOf(pipelines).get();
        pool.shutdown();
        log("All orders processed.");
    }
}
