// ShapePolymorphism.java — 02-OOP-Fundamentals/06-Polymorphism
// Concept: Runtime polymorphism via abstract class and method overriding
// Module: 02-OOP-Fundamentals
//
// Polymorphism means "many forms".  The same method call (area(), perimeter())
// behaves differently depending on the actual object type at runtime.
// This is resolved by the JVM through dynamic dispatch.

public class ShapePolymorphism {

    // Abstract base — defines the contract for all shapes
    abstract static class Shape {
        protected String color;

        Shape(String color) { this.color = color; }

        public abstract double area();
        public abstract double perimeter();

        // Concrete method that uses the abstract methods — template method pattern
        public void printInfo() {
            System.out.printf("%-12s color=%-8s area=%8.2f  perimeter=%8.2f%n",
                getClass().getSimpleName(), color, area(), perimeter());
        }
    }

    static class Circle extends Shape {
        private double radius;

        Circle(String color, double radius) {
            super(color);
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;  // π r²
        }

        @Override
        public double perimeter() {
            return 2 * Math.PI * radius;  // 2πr
        }
    }

    static class Rectangle extends Shape {
        private double width, height;

        Rectangle(String color, double width, double height) {
            super(color);
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() { return width * height; }

        @Override
        public double perimeter() { return 2 * (width + height); }
    }

    static class Triangle extends Shape {
        private double a, b, c;  // three side lengths

        Triangle(String color, double a, double b, double c) {
            super(color);
            this.a = a; this.b = b; this.c = c;
        }

        @Override
        public double area() {
            // Heron's formula: area = √(s(s-a)(s-b)(s-c)) where s = semi-perimeter
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }

        @Override
        public double perimeter() { return a + b + c; }
    }

    public static void main(String[] args) {
        // All stored as Shape — the actual type is resolved at runtime
        Shape[] shapes = {
            new Circle("red", 5),
            new Rectangle("blue", 4, 6),
            new Triangle("green", 3, 4, 5),
        };

        System.out.println("Shape report:");
        double totalArea = 0;
        for (Shape s : shapes) {
            s.printInfo();          // dynamic dispatch — calls the correct override
            totalArea += s.area();  // each call goes to the right subclass
        }
        System.out.printf("%nTotal area: %.2f%n", totalArea);
    }
}
