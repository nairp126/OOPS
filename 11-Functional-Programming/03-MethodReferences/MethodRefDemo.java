// MethodRefDemo.java — 11-Functional-Programming/03-MethodReferences
// Concept: Method References — all four types
// Module: 11-Functional-Programming
//
// A method reference is shorthand for a lambda that does nothing but call an existing method.
// Syntax: ClassName::methodName  or  instance::methodName
//
// Four types:
//   1. Static method reference:          ClassName::staticMethod
//   2. Unbound instance method reference: ClassName::instanceMethod
//   3. Bound instance method reference:   instance::instanceMethod
//   4. Constructor reference:             ClassName::new

import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class MethodRefDemo {

    // ─── Helper class used in constructor reference demo ──────────────────────
    static class Person {
        String name;
        int age;

        // Constructor used by constructor reference
        Person(String name) {
            this.name = name;
            this.age  = 0; // default age
        }

        // Constructor used by two-arg constructor reference
        Person(String name, int age) {
            this.name = name;
            this.age  = age;
        }

        // Instance method — used in unbound and bound reference demos
        String getNameUpperCase() {
            return name.toUpperCase(); // returns the name in uppercase
        }

        @Override
        public String toString() {
            return "Person{name='" + name + "', age=" + age + "}";
        }
    }

    // ─── Static helper method — used in static method reference demo ──────────
    // A static method that checks whether a string is a valid (non-blank) name
    static boolean isValidName(String name) {
        return name != null && !name.isBlank(); // null-safe blank check
    }

    // ─── Static method for transforming a string ──────────────────────────────
    static String formatName(String name) {
        // Trim whitespace and capitalize the first letter
        String trimmed = name.trim();
        if (trimmed.isEmpty()) return trimmed;
        return Character.toUpperCase(trimmed.charAt(0)) + trimmed.substring(1).toLowerCase();
    }

    public static void main(String[] args) {

        List<String> rawNames = Arrays.asList("  alice ", "BOB", "charlie", "", "  diana  ", null, "eve");

        // ─── 1. Static Method Reference: ClassName::staticMethod ──────────────
        // Equivalent lambda: (s) -> MethodRefDemo.isValidName(s)
        // Use when the lambda just delegates to a static method with the same signature.

        List<String> validNames = rawNames.stream()
            .filter(MethodRefDemo::isValidName)   // static ref: replaces s -> isValidName(s)
            .collect(Collectors.toList());

        System.out.println("Valid names (static ref filter): " + validNames);

        // Apply formatName to each valid name using a static method reference
        List<String> formattedNames = validNames.stream()
            .map(MethodRefDemo::formatName)        // static ref: replaces s -> formatName(s)
            .collect(Collectors.toList());

        System.out.println("Formatted names (static ref map): " + formattedNames);

        System.out.println();

        // ─── 2. Unbound Instance Method Reference: ClassName::instanceMethod ──
        // The instance is NOT fixed — the stream element itself becomes the receiver.
        // Equivalent lambda: (s) -> s.toUpperCase()
        // Use when you want to call an instance method on each element of the stream.

        List<String> upperNames = formattedNames.stream()
            .map(String::toUpperCase)              // unbound: each String element calls toUpperCase()
            .collect(Collectors.toList());

        System.out.println("Uppercased (unbound instance ref): " + upperNames);

        // Another unbound example: String::length — calls length() on each element
        List<Integer> nameLengths = formattedNames.stream()
            .map(String::length)                   // unbound: (s) -> s.length()
            .collect(Collectors.toList());

        System.out.println("Name lengths (unbound instance ref): " + nameLengths);

        // Unbound reference on a custom class: Person::getNameUpperCase
        List<Person> people = formattedNames.stream()
            .map(Person::new)                      // constructor ref (see section 4 below)
            .collect(Collectors.toList());

        List<String> personUpperNames = people.stream()
            .map(Person::getNameUpperCase)         // unbound: (p) -> p.getNameUpperCase()
            .collect(Collectors.toList());

        System.out.println("Person upper names (unbound on custom class): " + personUpperNames);

        System.out.println();

        // ─── 3. Bound Instance Method Reference: instance::instanceMethod ──────
        // The instance IS fixed — the same object is used for every call.
        // Equivalent lambda: (x) -> fixedInstance.someMethod(x)
        // Use when you want to call a method on a specific, pre-existing object.

        String prefix = "Hello, ";
        // 'prefix' is the fixed instance; concat is called on it with each stream element
        Function<String, String> greeter = prefix::concat; // bound: (s) -> prefix.concat(s)
        List<String> greetings = formattedNames.stream()
            .map(greeter)                          // applies "Hello, ".concat(name) for each name
            .collect(Collectors.toList());

        System.out.println("Greetings (bound instance ref): " + greetings);

        // Another bound example: System.out::println — System.out is the fixed PrintStream instance
        System.out.println("Printing with bound ref (System.out::println):");
        formattedNames.forEach(System.out::println); // bound: (s) -> System.out.println(s)

        System.out.println();

        // ─── 4. Constructor Reference: ClassName::new ─────────────────────────
        // Equivalent lambda: (x) -> new ClassName(x)
        // Use when a functional interface's method signature matches a constructor.

        // Single-arg constructor: Person(String name)
        // Function<String, Person> matches: String → Person
        Function<String, Person> personFactory = Person::new; // (name) -> new Person(name)
        Person p1 = personFactory.apply("Zara");
        System.out.println("Created via constructor ref: " + p1);

        // Supplier<Person> — no-arg constructor (using String's no-arg isn't ideal; use a custom one)
        Supplier<List<String>> listFactory = java.util.ArrayList::new; // () -> new ArrayList<>()
        List<String> newList = listFactory.get(); // creates a fresh ArrayList
        newList.add("item");
        System.out.println("List from constructor ref: " + newList);

        // Two-arg constructor: Person(String name, int age)
        // BiFunction<String, Integer, Person> matches: (String, Integer) → Person
        BiFunction<String, Integer, Person> personWithAge = Person::new; // (name, age) -> new Person(name, age)
        Person p2 = personWithAge.apply("Leo", 30);
        System.out.println("Created with age via constructor ref: " + p2);

        // Practical: convert a list of names into a list of Person objects
        List<Person> personList = formattedNames.stream()
            .map(Person::new)                      // constructor ref: each name → new Person(name)
            .collect(Collectors.toList());

        System.out.println("Person list from constructor ref: " + personList);
    }
}
