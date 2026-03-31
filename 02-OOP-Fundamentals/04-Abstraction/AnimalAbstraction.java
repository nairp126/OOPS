// AnimalAbstraction.java — 02-OOP-Fundamentals/04-Abstraction
// Concept: Abstract classes, abstract methods, and template method pattern
// Module: 02-OOP-Fundamentals
//
// An abstract class defines a contract (abstract methods) and shared
// behaviour (concrete methods).  You cannot instantiate it directly —
// you must create a concrete subclass that implements all abstract methods.

public class AnimalAbstraction {

    // Abstract class — defines WHAT animals do, not HOW
    abstract static class Animal {
        protected String name;

        Animal(String name) {
            this.name = name;
        }

        // Abstract method — subclasses MUST provide an implementation
        public abstract String sound();

        // Abstract method — each animal moves differently
        public abstract String move();

        // Concrete method — shared by all animals (template method pattern)
        // Calls abstract methods whose implementations are provided by subclasses
        public void describe() {
            System.out.println(name + " says \"" + sound() + "\" and " + move());
        }
    }

    // Concrete subclass — must implement all abstract methods
    static class Dog extends Animal {
        Dog(String name) { super(name); }

        @Override
        public String sound() { return "Woof"; }

        @Override
        public String move() { return "runs on four legs"; }
    }

    static class Bird extends Animal {
        Bird(String name) { super(name); }

        @Override
        public String sound() { return "Tweet"; }

        @Override
        public String move() { return "flies with wings"; }
    }

    static class Fish extends Animal {
        Fish(String name) { super(name); }

        @Override
        public String sound() { return "..."; }  // fish don't make audible sounds

        @Override
        public String move() { return "swims with fins"; }
    }

    public static void main(String[] args) {
        // Cannot do: new Animal("X") — abstract classes cannot be instantiated
        // Animal a = new Animal("X");  // compile error

        // Store all animals as the abstract type — polymorphism in action
        Animal[] animals = {
            new Dog("Rex"),
            new Bird("Tweety"),
            new Fish("Nemo"),
        };

        for (Animal a : animals) {
            a.describe();  // calls the concrete template method, which calls abstract methods
        }
    }
}
