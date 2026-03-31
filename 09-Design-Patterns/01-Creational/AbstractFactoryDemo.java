// AbstractFactoryDemo.java — 09-Design-Patterns/01-Creational
// Concept: Abstract Factory — create families of related objects
// Module: 09-Design-Patterns
//
// Abstract Factory provides an interface for creating families of related objects
// without specifying their concrete classes.
//
// Factory Method: creates ONE product
// Abstract Factory: creates a FAMILY of related products
//
// Example: UI toolkit — Light theme vs Dark theme
// Each theme provides a consistent set of components (Button, Checkbox, etc.)

public class AbstractFactoryDemo {

    // --- Product interfaces ---
    interface Button   { void render(); }
    interface Checkbox { void render(); }

    // --- Light theme products ---
    static class LightButton   implements Button   { public void render() { System.out.println("[ Light Button ]"); } }
    static class LightCheckbox implements Checkbox { public void render() { System.out.println("☐ Light Checkbox"); } }

    // --- Dark theme products ---
    static class DarkButton   implements Button   { public void render() { System.out.println("[ Dark Button  ]"); } }
    static class DarkCheckbox implements Checkbox { public void render() { System.out.println("■ Dark Checkbox"); } }

    // --- Abstract Factory interface ---
    interface UIFactory {
        Button   createButton();
        Checkbox createCheckbox();
    }

    // --- Concrete factories — each creates a consistent family ---
    static class LightThemeFactory implements UIFactory {
        public Button   createButton()   { return new LightButton(); }
        public Checkbox createCheckbox() { return new LightCheckbox(); }
    }

    static class DarkThemeFactory implements UIFactory {
        public Button   createButton()   { return new DarkButton(); }
        public Checkbox createCheckbox() { return new DarkCheckbox(); }
    }

    // --- Client code — works with any factory through the abstract interface ---
    static void renderUI(UIFactory factory) {
        Button   btn = factory.createButton();    // client doesn't know the concrete type
        Checkbox chk = factory.createCheckbox();
        btn.render();
        chk.render();
    }

    public static void main(String[] args) {
        System.out.println("Light theme:");
        renderUI(new LightThemeFactory());

        System.out.println("\nDark theme:");
        renderUI(new DarkThemeFactory());

        // Switching themes requires only changing the factory — client code is unchanged
        String userPreference = "dark";
        UIFactory factory = userPreference.equals("dark") ? new DarkThemeFactory() : new LightThemeFactory();
        System.out.println("\nUser preference (" + userPreference + "):");
        renderUI(factory);
    }
}
