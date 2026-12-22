// StructuredConcurrencyDemo.java — 08-Concurrency-Performance/04-VirtualThreads
// Concept: Structured concurrency (Java 21 preview) — scoped task management
// Module: 08-Concurrency-Performance
//
// Structured concurrency treats a group of concurrent tasks as a single unit.
// If any task fails, the others are cancelled automatically.
// This prevents "thread leaks" — tasks that keep running after their parent is done.
//
// StructuredTaskScope.ShutdownOnFailure — cancel all if any task fails
// StructuredTaskScope.ShutdownOnSuccess — cancel all once any task succeeds

// This uses a preview API, so run it on Java 21 with preview features enabled:
//   java --enable-preview --source 21 StructuredConcurrencyDemo.java
// The API changed in later Java versions, where this file will not compile.

import java.util.concurrent.StructuredTaskScope;

public class StructuredConcurrencyDemo {

    record UserProfile(String name, String email) {}
    record UserOrders(String userId, int count) {}

    // Simulate fetching user profile from a service
    static UserProfile fetchProfile(String userId) throws InterruptedException {
        Thread.sleep(50);  // simulate latency
        return new UserProfile("Alice", "alice@example.com");
    }

    // Simulate fetching order count from another service
    static UserOrders fetchOrders(String userId) throws InterruptedException {
        Thread.sleep(30);  // simulate latency
        return new UserOrders(userId, 7);
    }

    public static void main(String[] args) throws Exception {
        String userId = "user-42";

        // --- ShutdownOnFailure: both tasks must succeed ---
        // If either task throws, the other is cancelled and the exception propagates
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {
            // Fork both tasks — they run concurrently on virtual threads
            StructuredTaskScope.Subtask<UserProfile> profileTask =
                scope.fork(() -> fetchProfile(userId));
            StructuredTaskScope.Subtask<UserOrders> ordersTask =
                scope.fork(() -> fetchOrders(userId));

            scope.join();           // wait for both to complete (or one to fail)
            scope.throwIfFailed();  // re-throw if any task failed

            // Both tasks succeeded — safe to call .get()
            UserProfile profile = profileTask.get();
            UserOrders  orders  = ordersTask.get();

            System.out.println("Profile: " + profile.name() + " <" + profile.email() + ">");
            System.out.println("Orders : " + orders.count() + " orders for " + orders.userId());
        }

        // --- ShutdownOnSuccess: first task to succeed wins ---
        // Useful for redundant requests (send to multiple servers, use fastest response)
        try (var scope = new StructuredTaskScope.ShutdownOnSuccess<String>()) {
            scope.fork(() -> { Thread.sleep(100); return "Server A response"; });
            scope.fork(() -> { Thread.sleep(20);  return "Server B response"; });  // faster
            scope.fork(() -> { Thread.sleep(80);  return "Server C response"; });

            scope.join();
            System.out.println("\nFastest response: " + scope.result());
        }
    }
}
