// RecordAdvanced.java — 06-Modern-Java-Features/01-Records
// Concept: Records with compact constructors, custom methods, and interfaces
// Module: 06-Modern-Java-Features
//
// Java 16 Records are immutable data carriers. The compiler auto-generates:
//   • A canonical constructor
//   • Accessor methods (no "get" prefix)
//   • equals(), hashCode(), toString()
// You can add custom methods, implement interfaces, and use compact constructors.

import java.util.List;

public class RecordAdvanced {

    // Basic record — all fields are final and public via accessors
    record Point(double x, double y) {
        // Compact constructor — runs before the canonical constructor
        // Used for validation (no need to assign fields — that happens automatically)
        Point {
            if (Double.isNaN(x) || Double.isNaN(y)) {
                throw new IllegalArgumentException("Coordinates cannot be NaN");
            }
        }

        // Custom instance method — records can have methods
        public double distanceTo(Point other) {
            double dx = this.x - other.x;
            double dy = this.y - other.y;
            return Math.sqrt(dx * dx + dy * dy);
        }

        // Static factory method — alternative to the constructor
        public static Point origin() {
            return new Point(0, 0);
        }
    }

    // Record implementing an interface
    interface Describable {
        String describe();
    }

    record Person(String name, int age) implements Describable {
        // Compact constructor with validation
        Person {
            if (name == null || name.isBlank()) throw new IllegalArgumentException("Name required");
            if (age < 0 || age > 150)           throw new IllegalArgumentException("Invalid age");
            name = name.trim();  // normalize the name (allowed in compact constructors)
        }

        @Override
        public String describe() {
            return name + " is " + age + " years old";
        }
    }

    public static void main(String[] args) {
        // Point usage
        Point p1 = new Point(3, 4);
        Point p2 = Point.origin();
        System.out.println("p1 = " + p1);                          // auto-generated toString
        System.out.println("Distance p1→origin: " + p1.distanceTo(p2));  // 5.0

        // Records are immutable — no setters
        // p1.x = 10;  // compile error: x is final

        // equals() and hashCode() are auto-generated based on all fields
        Point p3 = new Point(3, 4);
        System.out.println("p1.equals(p3): " + p1.equals(p3));  // true

        // Person usage
        List<Person> people = List.of(
            new Person("  Alice  ", 30),  // name gets trimmed by compact constructor
            new Person("Bob",       25)
        );
        people.forEach(p -> System.out.println(p.describe()));

        // Validation in action
        try {
            new Person("", 25);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
