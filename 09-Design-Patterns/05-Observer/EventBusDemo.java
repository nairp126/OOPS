// EventBusDemo.java — 09-Design-Patterns/05-Observer
// Concept: Observer pattern with a generic event bus
// Module: 09-Design-Patterns
//
// An event bus decouples publishers from subscribers.
// Publishers fire events without knowing who is listening.
// Subscribers register for specific event types.
// This is the foundation of GUI frameworks, Spring events, and message queues.

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class EventBusDemo {

    // Generic event bus — maps event type names to a list of handlers
    static class EventBus {
        private final Map<String, List<Consumer<Object>>> handlers = new HashMap<>();

        // Subscribe: register a handler for an event type
        @SuppressWarnings("unchecked")
        public <T> void subscribe(String eventType, Consumer<T> handler) {
            handlers.computeIfAbsent(eventType, k -> new ArrayList<>())
                    .add((Consumer<Object>) handler);
        }

        // Publish: notify all subscribers of an event
        public void publish(String eventType, Object event) {
            List<Consumer<Object>> subs = handlers.getOrDefault(eventType, List.of());
            subs.forEach(h -> h.accept(event));
        }
    }

    // Event data classes
    record UserRegistered(String username, String email) {}
    record OrderPlaced(String orderId, double amount) {}

    public static void main(String[] args) {
        EventBus bus = new EventBus();

        // Subscribe multiple handlers to the same event
        bus.subscribe("user.registered", (UserRegistered e) ->
            System.out.println("[EmailService] Sending welcome email to " + e.email()));

        bus.subscribe("user.registered", (UserRegistered e) ->
            System.out.println("[Analytics] New user registered: " + e.username()));

        bus.subscribe("order.placed", (OrderPlaced e) ->
            System.out.println("[Inventory] Reserving stock for order " + e.orderId()));

        bus.subscribe("order.placed", (OrderPlaced e) ->
            System.out.printf("[Billing] Charging $%.2f for order %s%n", e.amount(), e.orderId()));

        // Publish events — publishers don't know about the subscribers
        System.out.println("--- User registers ---");
        bus.publish("user.registered", new UserRegistered("alice", "alice@example.com"));

        System.out.println("\n--- Order placed ---");
        bus.publish("order.placed", new OrderPlaced("ORD-001", 149.99));
    }
}
