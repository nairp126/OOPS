// RecordPatterns.java — 06-Modern-Java-Features/01-Records
// Concept: Record patterns in switch expressions (Java 21)
// Module: 06-Modern-Java-Features
//
// Java 21 introduced record patterns, allowing you to deconstruct a record
// directly in a pattern match (instanceof or switch).
// This eliminates boilerplate accessor calls.

public class RecordPatterns {

    // Sealed hierarchy of geometric shapes (sealed = only these subclasses exist)
    sealed interface Shape permits Circle, Rectangle, Triangle {}

    record Circle(double radius)                    implements Shape {}
    record Rectangle(double width, double height)   implements Shape {}
    record Triangle(double base, double height)     implements Shape {}

    // Compute area using pattern matching switch (Java 21+)
    static double area(Shape shape) {
        return switch (shape) {
            // Record pattern: deconstructs the record and binds its components
            case Circle(double r)           -> Math.PI * r * r;
            case Rectangle(double w, double h) -> w * h;
            case Triangle(double b, double h)  -> 0.5 * b * h;
        };
    }

    static String describe(Shape shape) {
        return switch (shape) {
            case Circle c    -> String.format("Circle with radius %.1f", c.radius());
            case Rectangle r -> String.format("Rectangle %.1f × %.1f", r.width(), r.height());
            case Triangle t  -> String.format("Triangle base=%.1f height=%.1f", t.base(), t.height());
        };
    }

    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 8),
        };

        for (Shape s : shapes) {
            System.out.printf("%-40s area = %.2f%n", describe(s), area(s));
        }
    }
}
