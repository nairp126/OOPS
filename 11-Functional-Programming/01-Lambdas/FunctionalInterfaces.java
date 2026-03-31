// FunctionalInterfaces.java — 11-Functional-Programming/01-Lambdas
// Concept: Built-in Functional Interfaces (Function, Predicate, Consumer, Supplier)
// Module: 11-Functional-Programming
//
// Java provides four core functional interfaces in java.util.function:
//   Function<T,R>  — transforms a value of type T into type R
//   Predicate<T>   — tests a value and returns true/false
//   Consumer<T>    — consumes a value, returns nothing (side effects)
//   Supplier<T>    — produces a value, takes no input

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaces {

    public static void main(String[] args) {

        // ─── 1. Function<T, R> ────────────────────────────────────────────────
        // Signature: R apply(T t)
        // Use when you need to transform one type into another.

        Function<String, Integer> strLength = s -> s.length(); // String → Integer
        System.out.println("Length of 'hello': " + strLength.apply("hello")); // 5

        Function<String, String> toUpper = String::toUpperCase; // method reference shorthand
        System.out.println("Uppercased: " + toUpper.apply("java")); // JAVA

        // andThen: chain two Functions — first apply strLength, then pass result to next
        // f.andThen(g) means: g(f(x))  — left to right
        Function<String, String> lengthAsString = strLength.andThen(Object::toString);
        System.out.println("Length as string: " + lengthAsString.apply("hello")); // "5"

        // compose: reverse order — f.compose(g) means: f(g(x))  — right to left
        Function<Integer, Integer> times2  = x -> x * 2;
        Function<Integer, Integer> plus10  = x -> x + 10;
        // compose: plus10 runs first, then times2 → (5+10)*2 = 30
        int composed = times2.compose(plus10).apply(5);
        System.out.println("compose (plus10 then times2) of 5: " + composed); // 30

        // andThen: times2 runs first, then plus10 → (5*2)+10 = 20
        int chained = times2.andThen(plus10).apply(5);
        System.out.println("andThen (times2 then plus10) of 5: " + chained); // 20

        System.out.println();

        // ─── 2. Predicate<T> ──────────────────────────────────────────────────
        // Signature: boolean test(T t)
        // Use when you need to evaluate a condition on a value.

        Predicate<String> isLong    = s -> s.length() > 5;   // true if length > 5
        Predicate<String> startsWithJ = s -> s.startsWith("J"); // true if starts with J

        System.out.println("'Java' is long: "    + isLong.test("Java"));    // false (4 chars)
        System.out.println("'JavaScript' is long: " + isLong.test("JavaScript")); // true

        // and: both predicates must be true (logical AND)
        Predicate<String> longAndStartsJ = isLong.and(startsWithJ);
        System.out.println("'JavaScript' long AND starts-J: " + longAndStartsJ.test("JavaScript")); // true
        System.out.println("'Java' long AND starts-J: "       + longAndStartsJ.test("Java"));       // false

        // or: at least one predicate must be true (logical OR)
        Predicate<String> longOrStartsJ = isLong.or(startsWithJ);
        System.out.println("'Java' long OR starts-J: " + longOrStartsJ.test("Java")); // true (starts with J)

        // negate: flip the result of the predicate
        Predicate<String> isShort = isLong.negate(); // true when length <= 5
        System.out.println("'Hi' is short: " + isShort.test("Hi")); // true

        System.out.println();

        // ─── 3. Consumer<T> ───────────────────────────────────────────────────
        // Signature: void accept(T t)
        // Use when you want to perform an action on a value without returning anything.

        Consumer<String> printLine  = s -> System.out.println(">> " + s);
        Consumer<String> printUpper = s -> System.out.println(">> " + s.toUpperCase());

        printLine.accept("hello consumer"); // >> hello consumer

        // andThen: chain two Consumers — first printLine, then printUpper, on the same input
        Consumer<String> printBoth = printLine.andThen(printUpper);
        printBoth.accept("chained"); // prints ">> chained" then ">> CHAINED"

        // Practical use: iterate a list and apply a Consumer to each element
        List<String> fruits = List.of("apple", "banana", "cherry");
        fruits.forEach(printLine); // forEach accepts a Consumer<T>

        System.out.println();

        // ─── 4. Supplier<T> ───────────────────────────────────────────────────
        // Signature: T get()
        // Use when you need to produce a value lazily (on demand) without any input.

        Supplier<String> greeting  = () -> "Hello, World!";   // produces a String
        Supplier<Double> randomNum = Math::random;             // produces a random double

        System.out.println(greeting.get());  // Hello, World!
        System.out.println("Random: " + randomNum.get()); // some random double

        // Practical use: lazy initialization — only compute the value when needed
        Supplier<List<String>> defaultList = () -> List.of("default", "values");
        List<String> data = null;
        // If data is null, use the supplier to get a fallback value
        List<String> result = (data != null) ? data : defaultList.get();
        System.out.println("Result: " + result); // [default, values]
    }
}
