// SwitchPatternMatching.java — 06-Modern-Java-Features/02-Switch
// Concept: Switch pattern matching with type patterns and guards (Java 21)
// Module: 06-Modern-Java-Features
//
// Java 21 extended switch to support:
//   • Type patterns: case Integer i → ...
//   • Guarded patterns: case Integer i when i > 0 → ...
//   • Null handling: case null → ...
// This replaces long if-else instanceof chains.

public class SwitchPatternMatching {

    // Format any object into a human-readable string
    static String format(Object obj) {
        return switch (obj) {
            case null              -> "null";                          // explicit null case
            case Integer i when i < 0 -> "negative int: " + i;       // guarded pattern
            case Integer i         -> "int: " + i;
            case Double d          -> String.format("double: %.2f", d);
            case String s when s.isEmpty() -> "empty string";
            case String s          -> "string: \"" + s + "\"";
            case int[] arr         -> "int array of length " + arr.length;
            default                -> "unknown: " + obj.getClass().getSimpleName();
        };
    }

    // Compute a discount based on customer type
    sealed interface Customer permits RegularCustomer, PremiumCustomer, EmployeeCustomer {}
    record RegularCustomer(String name)                    implements Customer {}
    record PremiumCustomer(String name, int loyaltyYears)  implements Customer {}
    record EmployeeCustomer(String name, String department) implements Customer {}

    static double discount(Customer c) {
        return switch (c) {
            case EmployeeCustomer ec                          -> 0.30;  // 30% for employees
            case PremiumCustomer pc when pc.loyaltyYears() >= 5 -> 0.20;  // 20% for 5+ years
            case PremiumCustomer pc                           -> 0.10;  // 10% for premium
            case RegularCustomer rc                           -> 0.00;  // no discount
        };
    }

    public static void main(String[] args) {
        // Pattern matching switch on Object
        Object[] values = {42, -7, 3.14, "hello", "", null, new int[]{1, 2, 3}};
        System.out.println("format() results:");
        for (Object v : values) {
            System.out.println("  " + format(v));
        }

        // Customer discount
        Customer[] customers = {
            new RegularCustomer("Alice"),
            new PremiumCustomer("Bob", 3),
            new PremiumCustomer("Carol", 7),
            new EmployeeCustomer("Dave", "Engineering"),
        };
        System.out.println("\nCustomer discounts:");
        for (Customer c : customers) {
            System.out.printf("  %-30s → %.0f%%%n",
                c.getClass().getSimpleName() + "(" + switch(c) {
                    case RegularCustomer r  -> r.name();
                    case PremiumCustomer p  -> p.name();
                    case EmployeeCustomer e -> e.name();
                } + ")",
                discount(c) * 100);
        }
    }
}
