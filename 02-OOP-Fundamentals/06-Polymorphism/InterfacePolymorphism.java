// InterfacePolymorphism.java — 02-OOP-Fundamentals/06-Polymorphism
// Concept: Interface-based polymorphism — unrelated classes sharing a contract
// Module: 02-OOP-Fundamentals
//
// Unlike inheritance-based polymorphism, interface polymorphism lets
// completely unrelated classes be treated uniformly through a shared interface.
// A Dog and an Airplane have nothing in common — but both can implement Movable.

public class InterfacePolymorphism {

    // Shared contract — any class can implement this regardless of its hierarchy
    interface Drawable {
        void draw();
        default String getType() { return "Unknown shape"; }
    }

    interface Resizable {
        void resize(double factor);
        double getSize();
    }

    // Circle implements both interfaces
    static class Circle implements Drawable, Resizable {
        private double radius;

        Circle(double radius) { this.radius = radius; }

        @Override
        public void draw() {
            System.out.println("Drawing circle with radius " + radius);
        }

        @Override
        public String getType() { return "Circle"; }

        @Override
        public void resize(double factor) {
            radius *= factor;  // scale the radius by the given factor
        }

        @Override
        public double getSize() { return radius; }
    }

    // Square implements both interfaces — unrelated to Circle in the class hierarchy
    static class Square implements Drawable, Resizable {
        private double side;

        Square(double side) { this.side = side; }

        @Override
        public void draw() {
            System.out.println("Drawing square with side " + side);
        }

        @Override
        public String getType() { return "Square"; }

        @Override
        public void resize(double factor) { side *= factor; }

        @Override
        public double getSize() { return side; }
    }

    public static void main(String[] args) {
        // Drawable array — only the draw() contract matters here
        Drawable[] drawables = { new Circle(5), new Square(4) };
        System.out.println("Drawing all shapes:");
        for (Drawable d : drawables) {
            System.out.print("  [" + d.getType() + "] ");
            d.draw();  // polymorphic call — resolved at runtime
        }

        System.out.println("\nResizing all shapes by 2x:");
        // Resizable array — only the resize contract matters here
        Resizable[] resizables = { new Circle(3), new Square(6) };
        for (Resizable r : resizables) {
            System.out.println("  Before: " + r.getSize());
            r.resize(2.0);
            System.out.println("  After : " + r.getSize());
        }
    }
}
