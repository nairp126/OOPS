// HigherOrderFunctions.java — 11-Functional-Programming/01-Lambdas
// Concept: Higher-order functions — functions that take or return other functions
// Module: 11-Functional-Programming
//
// A higher-order function either:
//   • Takes a function as a parameter (e.g., sort with a Comparator)
//   • Returns a function as a result (e.g., a factory that creates validators)
// Java supports this via functional interfaces and lambdas.

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class HigherOrderFunctions {

    // --- Function that takes a function as a parameter ---
    // Applies a transformation to every element and returns a new array
    static <T, R> List<R> transform(List<T> list, Function<T, R> mapper) {
        return list.stream().map(mapper).toList();
    }

    // --- Function that returns a function ---
    // Creates a Predicate that checks if a string starts with a given prefix
    static Predicate<String> startsWith(String prefix) {
        return s -> s.startsWith(prefix);  // returns a lambda (a function)
    }

    // Creates a Comparator that sorts by a given field extractor
    static <T, R extends Comparable<R>> Comparator<T> by(Function<T, R> extractor) {
        return Comparator.comparing(extractor);
    }

    record Person(String name, int age) {}

    public static void main(String[] args) {
        List<String> words = List.of("banana", "apple", "cherry", "avocado", "blueberry");

        // --- Passing functions as arguments ---
        List<String> upper = transform(words, String::toUpperCase);  // method reference
        List<Integer> lengths = transform(words, String::length);
        System.out.println("Uppercase: " + upper);
        System.out.println("Lengths  : " + lengths);

        // --- Using a function factory ---
        Predicate<String> startsWithA = startsWith("a");
        Predicate<String> startsWithB = startsWith("b");

        List<String> aWords = words.stream().filter(startsWithA).toList();
        List<String> bWords = words.stream().filter(startsWithB).toList();
        System.out.println("\nStarts with 'a': " + aWords);
        System.out.println("Starts with 'b': " + bWords);

        // --- Composing predicates ---
        Predicate<String> longAWord = startsWithA.and(s -> s.length() > 5);
        System.out.println("Starts with 'a' AND length > 5: " +
            words.stream().filter(longAWord).toList());

        // --- Sorting with a function-returning function ---
        List<Person> people = List.of(
            new Person("Charlie", 30),
            new Person("Alice",   25),
            new Person("Bob",     35)
        );

        List<Person> byName = people.stream().sorted(by(Person::name)).toList();
        List<Person> byAge  = people.stream().sorted(by(Person::age)).toList();
        System.out.println("\nBy name: " + byName.stream().map(Person::name).toList());
        System.out.println("By age : " + byAge.stream().map(p -> p.name() + "(" + p.age() + ")").toList());
    }
}
