// VehicleHierarchy.java — 02-OOP-Fundamentals/02-Inheritance
// Concept: Multi-level inheritance, super keyword, method overriding
// Module: 02-OOP-Fundamentals
//
// Demonstrates a three-level inheritance chain:
//   Vehicle (grandparent) → Car (parent) → ElectricCar (child)
// Each level adds new fields and overrides behaviour.

public class VehicleHierarchy {

    // --- Level 1: base class ---
    static class Vehicle {
        protected String brand;   // protected = accessible in subclasses
        protected int year;

        Vehicle(String brand, int year) {
            this.brand = brand;
            this.year = year;
        }

        // Method that subclasses can override
        public String describe() {
            return brand + " (" + year + ")";
        }

        public void start() {
            System.out.println(brand + ": engine starting...");
        }
    }

    // --- Level 2: extends Vehicle ---
    static class Car extends Vehicle {
        private int doors;

        Car(String brand, int year, int doors) {
            super(brand, year);  // call the parent constructor first
            this.doors = doors;
        }

        @Override  // annotation confirms we intend to override the parent method
        public String describe() {
            // super.describe() reuses the parent's implementation
            return super.describe() + ", " + doors + "-door car";
        }
    }

    // --- Level 3: extends Car ---
    static class ElectricCar extends Car {
        private int rangeKm;  // battery range in kilometres

        ElectricCar(String brand, int year, int doors, int rangeKm) {
            super(brand, year, doors);  // calls Car's constructor
            this.rangeKm = rangeKm;
        }

        @Override
        public String describe() {
            return super.describe() + ", electric, " + rangeKm + " km range";
        }

        @Override
        public void start() {
            // Electric cars don't have a combustion engine
            System.out.println(brand + ": silent electric motor ready.");
        }
    }

    public static void main(String[] args) {
        // Polymorphic array — all three types stored as Vehicle references
        Vehicle[] fleet = {
            new Vehicle("Generic", 2010),
            new Car("Toyota", 2020, 4),
            new ElectricCar("Tesla", 2023, 4, 580),
        };

        for (Vehicle v : fleet) {
            System.out.println(v.describe());  // calls the most-specific override
            v.start();
            System.out.println();
        }

        // instanceof check before downcasting
        for (Vehicle v : fleet) {
            if (v instanceof ElectricCar ec) {  // Java 16+ pattern matching
                System.out.println(ec.brand + " has " + ec.rangeKm + " km range");
            }
        }
    }
}
