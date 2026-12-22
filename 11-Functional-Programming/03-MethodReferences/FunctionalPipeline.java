// FunctionalPipeline.java — 11-Functional-Programming/03-MethodReferences
// Concept: Combining method references with stream pipelines
// Module: 11-Functional-Programming
//
// Method references make stream pipelines more readable by replacing
// verbose lambdas with concise references to existing methods.

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FunctionalPipeline {

    record Product(String name, String category, double price, boolean inStock) {}

    // Static method — used as a static method reference
    static boolean isExpensive(Product p) { return p.price() > 50; }

    // Instance method — used as an instance-unbound method reference
    String formatProduct(Product p) {
        return String.format("%-15s $%.2f", p.name(), p.price());
    }

    public static void main(String[] args) {
        List<Product> catalog = List.of(
            new Product("Laptop",    "Electronics", 999.99, true),
            new Product("Mouse",     "Electronics",  29.99, true),
            new Product("Keyboard",  "Electronics",  79.99, false),
            new Product("Desk",      "Furniture",   249.99, true),
            new Product("Chair",     "Furniture",   149.99, true),
            new Product("Notebook",  "Stationery",    4.99, true),
            new Product("Pen",       "Stationery",    1.99, true)
        );

        // --- Static method reference as filter predicate ---
        List<Product> expensive = catalog.stream()
            .filter(FunctionalPipeline::isExpensive)  // static method reference
            .filter(Product::inStock)                  // instance-unbound method reference
            .sorted(Comparator.comparingDouble(Product::price).reversed())
            .toList();

        System.out.println("Expensive in-stock products:");
        FunctionalPipeline formatter = new FunctionalPipeline();
        expensive.forEach(p -> System.out.println("  " + formatter.formatProduct(p)));

        // --- Group by category using method reference ---
        var byCategory = catalog.stream()
            .collect(Collectors.groupingBy(
                Product::category,                          // classifier method reference
                Collectors.mapping(Product::name, Collectors.toList())  // downstream
            ));

        System.out.println("\nProducts by category:");
        byCategory.forEach((cat, names) -> System.out.println("  " + cat + ": " + names));

        // --- Constructor reference: String::new ---
        List<String> names = catalog.stream()
            .map(Product::name)          // instance-unbound: Product → String
            .map(String::new)            // constructor reference: copy each string
            .sorted(String::compareTo)   // instance-unbound: compare two strings
            .toList();
        System.out.println("\nAll product names (sorted): " + names);
    }
}
