// OptionalDemo.java — 06-Modern-Java-Features/05-Streams
// Concept: Optional<T> — a container that may or may not hold a value
// Module: 06-Modern-Java-Features
//
// Optional eliminates NullPointerExceptions by making the absence of a value
// explicit in the type system.  Instead of returning null, return Optional.empty().
// It integrates naturally with the Stream API.

import java.util.List;
import java.util.Optional;

public class OptionalDemo {

    record User(String name, String email) {}

    // Returns Optional — caller must handle the "not found" case
    static Optional<User> findByName(List<User> users, String name) {
        return users.stream()
            .filter(u -> u.name().equalsIgnoreCase(name))
            .findFirst();  // terminal op — returns Optional<User>
    }

    public static void main(String[] args) {
        List<User> users = List.of(
            new User("Alice", "alice@example.com"),
            new User("Bob",   "bob@example.com")
        );

        // --- Creating Optionals ---
        Optional<String> present = Optional.of("hello");       // must be non-null
        Optional<String> empty   = Optional.empty();           // explicitly empty
        Optional<String> maybe   = Optional.ofNullable(null);  // null → empty

        System.out.println("present: " + present);
        System.out.println("empty  : " + empty);
        System.out.println("maybe  : " + maybe);

        // --- Consuming an Optional ---
        Optional<User> found = findByName(users, "Alice");

        // isPresent / isEmpty
        System.out.println("\nFound Alice? " + found.isPresent());

        // get() — only call when you're sure it's present (throws if empty)
        if (found.isPresent()) {
            System.out.println("Email: " + found.get().email());
        }

        // ifPresent — run a lambda only if a value exists
        found.ifPresent(u -> System.out.println("Hello, " + u.name()));

        // orElse — provide a default value when empty
        User user = findByName(users, "Zara").orElse(new User("Guest", "guest@example.com"));
        System.out.println("\nZara or default: " + user.name());

        // orElseGet — lazily compute the default (preferred for expensive defaults)
        String email = findByName(users, "Bob")
            .map(User::email)           // transform the value if present
            .orElseGet(() -> "no-email");
        System.out.println("Bob's email: " + email);

        // orElseThrow — throw a specific exception when empty
        try {
            findByName(users, "Nobody")
                .orElseThrow(() -> new RuntimeException("User not found"));
        } catch (RuntimeException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // --- Chaining with map and flatMap ---
        Optional<String> upperEmail = findByName(users, "Alice")
            .map(User::email)
            .map(String::toUpperCase);
        System.out.println("\nAlice's email (upper): " + upperEmail.orElse("N/A"));
    }
}
