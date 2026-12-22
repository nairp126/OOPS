// ReactiveDemo.java — 08-Concurrency-Performance/03-Async
// Concept: CompletableFuture chaining, combining, and error handling
// Module: 08-Concurrency-Performance
//
// CompletableFuture supports a rich set of composition methods:
//   thenApply()    — transform the result (like Stream.map)
//   thenCompose()  — chain dependent async operations (like Stream.flatMap)
//   thenCombine()  — combine two independent futures
//   exceptionally()— handle errors and provide a fallback
//   allOf()        — wait for multiple futures to complete

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class ReactiveDemo {

    // Simulate async data fetching
    static CompletableFuture<String> fetchUser(int id) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(50);  // simulate network latency
            return "User#" + id;
        });
    }

    static CompletableFuture<String> fetchOrders(String user) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(30);
            return user + " has 3 orders";
        });
    }

    static CompletableFuture<Double> fetchExchangeRate(String currency) {
        return CompletableFuture.supplyAsync(() -> {
            sleep(40);
            return currency.equals("EUR") ? 1.08 : 1.0;
        });
    }

    static void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
    }

    public static void main(String[] args) throws Exception {

        // --- thenApply: transform result ---
        CompletableFuture<String> upper = CompletableFuture
            .supplyAsync(() -> "hello")
            .thenApply(String::toUpperCase);  // runs when supplyAsync completes
        System.out.println("thenApply: " + upper.get());

        // --- thenCompose: chain dependent async operations ---
        // fetchOrders depends on the result of fetchUser — sequential async chain
        String result = fetchUser(42)
            .thenCompose(user -> fetchOrders(user))  // user is the result of fetchUser
            .get();
        System.out.println("thenCompose: " + result);

        // --- thenCombine: combine two independent futures ---
        // Both run in parallel — total time ≈ max(50ms, 40ms) not 50+40ms
        CompletableFuture<String> userFuture = fetchUser(1);
        CompletableFuture<Double> rateFuture = fetchExchangeRate("EUR");

        String combined = userFuture.thenCombine(rateFuture,
            (user, rate) -> user + " rate=" + rate).get();
        System.out.println("thenCombine: " + combined);

        // --- exceptionally: handle errors with a fallback ---
        CompletableFuture<String> withFallback = CompletableFuture
            .<String>supplyAsync(() -> { throw new RuntimeException("Service down"); })
            .exceptionally(ex -> "Fallback: " + ex.getMessage());
        System.out.println("exceptionally: " + withFallback.get());

        // --- allOf: wait for multiple futures ---
        List<CompletableFuture<String>> futures = List.of(
            fetchUser(1), fetchUser(2), fetchUser(3)
        );
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).get();
        futures.forEach(f -> {
            try { System.out.println("allOf result: " + f.get()); }
            catch (Exception e) { e.printStackTrace(); }
        });
    }
}
