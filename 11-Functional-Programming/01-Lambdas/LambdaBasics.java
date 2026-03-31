// LambdaBasics.java — 11-Functional-Programming/01-Lambdas
// Concept: Lambda Expressions
// Module: 11-Functional-Programming
//
// A lambda is an anonymous function: (parameters) -> body
// It implements a functional interface (an interface with exactly one abstract method).
// Lambdas eliminate the boilerplate of anonymous inner classes.

import java.util.Arrays;
import java.util.List;

public class LambdaBasics {

    // ─── Custom Functional Interface ──────────────────────────────────────────
    // @FunctionalInterface enforces the "exactly one abstract method" rule at compile time.
    // Default and static methods are allowed and do NOT count toward the limit.
    @FunctionalInterface
    interface Greeter {
        // The single abstract method — this is what a lambda will implement
        String greet(String name);

        // Default method: allowed in functional interfaces, does not break the contract
        default String greetLoudly(String name) {
            return greet(name).toUpperCase();
        }
    }

    public static void main(String[] args) {

        // ─── 1. Runnable — no-arg, no-return lambda ────────────────────────────
        // Runnable is a built-in functional interface: void run()
        // Before lambdas you needed an anonymous inner class; now it's one line.
        Runnable sayHello = () -> System.out.println("Hello from a lambda!");
        sayHello.run(); // invoke the lambda — prints: Hello from a lambda!

        // Multi-line lambda body uses curly braces
        Runnable countdown = () -> {
            for (int i = 3; i >= 1; i--) {
                System.out.println("Countdown: " + i); // print each step
            }
            System.out.println("Go!");
        };
        countdown.run(); // triggers the multi-line body

        // ─── 2. Comparator — two-arg lambda ───────────────────────────────────
        // Comparator<T> has one abstract method: int compare(T o1, T o2)
        // Returning negative means o1 < o2, zero means equal, positive means o1 > o2.

        List<String> words = Arrays.asList("banana", "fig", "apple", "kiwi", "date");

        // Sort by string length (shortest first) using a two-arg lambda
        words.sort((a, b) -> a.length() - b.length()); // a.length()-b.length() gives the comparison result
        System.out.println("Sorted by length: " + words);

        // Sort alphabetically — Comparator.comparing is a factory that wraps a key extractor
        words.sort((a, b) -> a.compareTo(b)); // natural alphabetical order
        System.out.println("Sorted alphabetically: " + words);

        // ─── 3. Custom @FunctionalInterface ───────────────────────────────────
        // Assign a lambda to our custom Greeter interface.
        // The lambda body must match the signature: String greet(String name)
        Greeter formal = name -> "Good day, " + name + "."; // single param — no parentheses needed
        Greeter casual = name -> "Hey " + name + "!";       // different behavior, same interface

        System.out.println(formal.greet("Alice"));       // Good day, Alice.
        System.out.println(casual.greet("Bob"));         // Hey Bob!

        // The default method works too — it calls our lambda's greet() internally
        System.out.println(formal.greetLoudly("Alice")); // GOOD DAY, ALICE.

        // ─── 4. Lambdas capturing variables ───────────────────────────────────
        // Lambdas can capture local variables from the enclosing scope,
        // but those variables must be effectively final (not reassigned after capture).
        String prefix = "Dear"; // effectively final — never reassigned below
        Greeter polite = name -> prefix + " " + name; // captures 'prefix' from outer scope
        System.out.println(polite.greet("Professor")); // Dear Professor

        // ─── 5. Storing lambdas in an array ───────────────────────────────────
        // Lambdas are objects — you can store them in collections or arrays.
        Greeter[] greeters = {
            name -> "Hi " + name,          // casual
            name -> "Hello, " + name + ".", // formal
            name -> "Yo " + name + "!"      // very casual
        };

        for (Greeter g : greeters) {
            System.out.println(g.greet("World")); // each lambda produces a different greeting
        }
    }
}
