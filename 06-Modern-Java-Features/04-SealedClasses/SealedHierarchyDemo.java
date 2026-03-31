// SealedHierarchyDemo.java — 06-Modern-Java-Features/04-SealedClasses
// Concept: Sealed classes with permits, final/non-sealed subclasses
// Module: 06-Modern-Java-Features
//
// Sealed classes (Java 17) restrict which classes can extend or implement them.
// This gives the compiler a complete picture of the type hierarchy, enabling
// exhaustive switch expressions without a default case.
//
// Subclasses of a sealed class must be one of:
//   final      — cannot be extended further
//   sealed     — can be extended, but only by its own permits list
//   non-sealed — open for extension by anyone (opt-out of sealing)

public class SealedHierarchyDemo {

    // Sealed interface — only these three types can implement it
    sealed interface Result<T> permits Success, Failure, Pending {}

    // final: Success cannot be subclassed
    record Success<T>(T value) implements Result<T> {}

    // final: Failure cannot be subclassed
    record Failure<T>(String error, int code) implements Result<T> {}

    // non-sealed: Pending can be extended by anyone
    non-sealed static class Pending<T> implements Result<T> {
        private final String message;
        Pending(String message) { this.message = message; }
        public String getMessage() { return message; }
    }

    // Process a result — exhaustive switch (no default needed)
    static <T> String process(Result<T> result) {
        return switch (result) {
            case Success<T> s  -> "OK: " + s.value();
            case Failure<T> f  -> "ERROR " + f.code() + ": " + f.error();
            case Pending<T> p  -> "PENDING: " + p.getMessage();
            // No default needed — compiler knows all subtypes
        };
    }

    public static void main(String[] args) {
        Result<String> ok      = new Success<>("Data loaded");
        Result<String> err     = new Failure<>("Not found", 404);
        Result<String> waiting = new Pending<>("Fetching from server...");

        System.out.println(process(ok));
        System.out.println(process(err));
        System.out.println(process(waiting));

        // Sealed classes work great with pattern matching
        for (Result<String> r : new Result[]{ok, err, waiting}) {
            if (r instanceof Success<String> s) {
                System.out.println("Success value: " + s.value());
            }
        }
    }
}
