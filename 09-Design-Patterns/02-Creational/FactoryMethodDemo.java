// FactoryMethodDemo.java — 09-Design-Patterns/02-Creational
// Concept: Factory Method — delegate object creation to subclasses
// Module: 09-Design-Patterns
//
// Factory Method defines an interface for creating an object but lets
// subclasses decide which class to instantiate.
//
// Difference from Simple Factory:
//   Simple Factory: one class with a static method that creates objects
//   Factory Method: abstract creator class; subclasses override the factory method

public class FactoryMethodDemo {

    // Product interface
    interface Transport {
        void deliver(String cargo);
    }

    // Concrete products
    static class Truck implements Transport {
        public void deliver(String cargo) {
            System.out.println("Truck delivering \"" + cargo + "\" by road");
        }
    }

    static class Ship implements Transport {
        public void deliver(String cargo) {
            System.out.println("Ship delivering \"" + cargo + "\" by sea");
        }
    }

    static class Drone implements Transport {
        public void deliver(String cargo) {
            System.out.println("Drone delivering \"" + cargo + "\" by air");
        }
    }

    // Abstract creator — declares the factory method
    abstract static class Logistics {
        // Factory method — subclasses override this to create the right transport
        protected abstract Transport createTransport();

        // Template method — uses the factory method
        public void planDelivery(String cargo) {
            Transport t = createTransport();  // calls the overridden factory method
            System.out.print("Planning: ");
            t.deliver(cargo);
        }
    }

    // Concrete creators — each overrides the factory method
    static class RoadLogistics extends Logistics {
        @Override
        protected Transport createTransport() { return new Truck(); }
    }

    static class SeaLogistics extends Logistics {
        @Override
        protected Transport createTransport() { return new Ship(); }
    }

    static class AirLogistics extends Logistics {
        @Override
        protected Transport createTransport() { return new Drone(); }
    }

    public static void main(String[] args) {
        String[] cargos = {"Electronics", "Furniture", "Medicine"};
        Logistics[] providers = {new RoadLogistics(), new SeaLogistics(), new AirLogistics()};

        for (int i = 0; i < cargos.length; i++) {
            providers[i].planDelivery(cargos[i]);
        }
    }
}
