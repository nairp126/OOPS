// Builder Pattern — 09-Design-Patterns/06-Builder
// Concept: Separate the construction of a complex object from its representation,
// allowing the same construction process to create different configurations.
// Analogy: Ordering a custom burger — you specify each topping step by step
// rather than choosing from a fixed menu.

public class BuilderDemo {

    // ─── 1. Product Class ─────────────────────────────────────────────────────
    // The complex object we want to build. It has many optional fields, making
    // telescoping constructors (new Pizza(a, b, c, d, e, ...)) unreadable.
    static class Pizza {

        // Required fields
        private final String size;   // e.g. "Large"
        private final String crust;  // e.g. "Thin"

        // Optional fields — not every pizza has all toppings
        private final boolean cheese;
        private final boolean pepperoni;
        private final boolean mushrooms;
        private final boolean extraSauce;
        private final String notes;

        // Private constructor — only the Builder can call this
        private Pizza(Builder builder) {
            this.size       = builder.size;
            this.crust      = builder.crust;
            this.cheese     = builder.cheese;
            this.pepperoni  = builder.pepperoni;
            this.mushrooms  = builder.mushrooms;
            this.extraSauce = builder.extraSauce;
            this.notes      = builder.notes;
        }

        @Override
        public String toString() {
            return "Pizza{" +
                "size='"      + size      + "'" +
                ", crust='"   + crust     + "'" +
                ", cheese="   + cheese    +
                ", pepperoni=" + pepperoni +
                ", mushrooms=" + mushrooms +
                ", extraSauce=" + extraSauce +
                (notes != null ? ", notes='" + notes + "'" : "") +
                "}";
        }

        // ─── 2. Static Inner Builder Class ────────────────────────────────────
        // Mirrors the Product's fields. Each setter returns 'this' (the Builder)
        // enabling a fluent / method-chaining API.
        static class Builder {

            // Required — must be provided in the Builder constructor
            private final String size;
            private final String crust;

            // Optional — default to false / null
            private boolean cheese     = false;
            private boolean pepperoni  = false;
            private boolean mushrooms  = false;
            private boolean extraSauce = false;
            private String  notes      = null;

            // Builder constructor takes only the mandatory fields
            public Builder(String size, String crust) {
                this.size  = size;
                this.crust = crust;
            }

            // Each optional setter returns 'this' so calls can be chained
            public Builder cheese(boolean value) {
                this.cheese = value;
                return this; // fluent API — enables method chaining
            }

            public Builder pepperoni(boolean value) {
                this.pepperoni = value;
                return this;
            }

            public Builder mushrooms(boolean value) {
                this.mushrooms = value;
                return this;
            }

            public Builder extraSauce(boolean value) {
                this.extraSauce = value;
                return this;
            }

            public Builder notes(String text) {
                this.notes = text;
                return this;
            }

            // Terminal method — assembles and returns the final Product
            public Pizza build() {
                return new Pizza(this); // pass the fully configured Builder to Pizza
            }
        }
    }

    // ─── 3. Demo ──────────────────────────────────────────────────────────────
    public static void main(String[] args) {

        // Build a fully loaded pizza using the fluent API
        Pizza meatLover = new Pizza.Builder("Large", "Thick")
                .cheese(true)
                .pepperoni(true)
                .extraSauce(true)
                .notes("Well done please")
                .build(); // constructs the final Pizza object

        System.out.println("Order 1: " + meatLover);

        // Build a minimal veggie pizza — only required fields + mushrooms
        Pizza veggie = new Pizza.Builder("Medium", "Thin")
                .cheese(true)
                .mushrooms(true)
                .build();

        System.out.println("Order 2: " + veggie);

        // Build a plain pizza — only required fields, all optionals stay default
        Pizza plain = new Pizza.Builder("Small", "Stuffed")
                .build();

        System.out.println("Order 3: " + plain);

        // Key benefit: no ambiguous constructor like new Pizza("Large","Thick",true,true,false,true,null)
        // Each step is self-documenting via the method name.
    }
}
