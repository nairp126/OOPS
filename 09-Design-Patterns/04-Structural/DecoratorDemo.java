// DecoratorDemo.java — 09-Design-Patterns/04-Structural
// Concept: Decorator pattern — add behaviour to objects dynamically
// Module: 09-Design-Patterns
//
// The Decorator pattern wraps an object to add new behaviour without
// modifying the original class.  Decorators can be stacked (composed).
//
// Difference from inheritance:
//   Inheritance: behaviour added at compile time, applies to all instances
//   Decorator:   behaviour added at runtime, applies to specific instances

public class DecoratorDemo {

    // Component interface — both the real object and decorators implement this
    interface Coffee {
        String getDescription();
        double getCost();
    }

    // Concrete component — the base object being decorated
    static class SimpleCoffee implements Coffee {
        public String getDescription() { return "Coffee"; }
        public double getCost()        { return 1.00; }
    }

    // Abstract decorator — wraps a Coffee and delegates to it
    abstract static class CoffeeDecorator implements Coffee {
        protected final Coffee wrapped;  // the object being decorated

        CoffeeDecorator(Coffee coffee) { this.wrapped = coffee; }

        // Default: delegate to the wrapped object
        public String getDescription() { return wrapped.getDescription(); }
        public double getCost()        { return wrapped.getCost(); }
    }

    // Concrete decorators — each adds one feature
    static class MilkDecorator extends CoffeeDecorator {
        MilkDecorator(Coffee c) { super(c); }
        public String getDescription() { return wrapped.getDescription() + ", Milk"; }
        public double getCost()        { return wrapped.getCost() + 0.25; }
    }

    static class SugarDecorator extends CoffeeDecorator {
        SugarDecorator(Coffee c) { super(c); }
        public String getDescription() { return wrapped.getDescription() + ", Sugar"; }
        public double getCost()        { return wrapped.getCost() + 0.10; }
    }

    static class WhipDecorator extends CoffeeDecorator {
        WhipDecorator(Coffee c) { super(c); }
        public String getDescription() { return wrapped.getDescription() + ", Whip"; }
        public double getCost()        { return wrapped.getCost() + 0.50; }
    }

    static void printOrder(Coffee c) {
        System.out.printf("%-40s $%.2f%n", c.getDescription(), c.getCost());
    }

    public static void main(String[] args) {
        // Build different drinks by composing decorators
        Coffee plain = new SimpleCoffee();
        printOrder(plain);

        Coffee latte = new MilkDecorator(new SugarDecorator(new SimpleCoffee()));
        printOrder(latte);

        Coffee fancy = new WhipDecorator(new MilkDecorator(new MilkDecorator(new SimpleCoffee())));
        printOrder(fancy);

        // Decorators can be applied multiple times (double sugar)
        Coffee sweet = new SugarDecorator(new SugarDecorator(new SimpleCoffee()));
        printOrder(sweet);
    }
}
