// JsonLikeDemo.java — 03-Advanced-Concepts/03-Serialization
// Concept: Manual text-based serialization as an alternative to Java serialization
// Module: 03-Advanced-Concepts
//
// Java's built-in serialization produces binary .ser files that are not
// human-readable and are tightly coupled to the class structure.
// In practice, JSON (via Gson/Jackson) or XML is preferred for portability.
// This demo shows a simple manual CSV-style serialization to illustrate the concept.

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JsonLikeDemo {

    // A simple record-like class representing a product
    static class Product {
        String name;
        double price;
        int quantity;

        Product(String name, double price, int quantity) {
            this.name = name;
            this.price = price;
            this.quantity = quantity;
        }

        // Serialize to a CSV line: name,price,quantity
        public String toCsv() {
            return name + "," + price + "," + quantity;
        }

        // Deserialize from a CSV line
        public static Product fromCsv(String line) {
            String[] parts = line.split(",");  // split on comma
            return new Product(parts[0], Double.parseDouble(parts[1]), Integer.parseInt(parts[2]));
        }

        @Override
        public String toString() {
            return String.format("Product{name='%s', price=%.2f, qty=%d}", name, price, quantity);
        }
    }

    public static void main(String[] args) throws IOException {
        List<Product> inventory = List.of(
            new Product("Apple",  0.99, 100),
            new Product("Banana", 0.49, 200),
            new Product("Cherry", 2.99,  50)
        );

        String csvFile = "inventory.csv";

        // --- Write (serialize) ---
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile))) {
            bw.write("name,price,quantity");  // header row
            bw.newLine();
            for (Product p : inventory) {
                bw.write(p.toCsv());
                bw.newLine();
            }
        }
        System.out.println("Written to " + csvFile);

        // --- Read (deserialize) ---
        List<Product> loaded = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            br.readLine();  // skip header
            String line;
            while ((line = br.readLine()) != null) {
                loaded.add(Product.fromCsv(line));
            }
        }

        System.out.println("Loaded " + loaded.size() + " products:");
        for (Product p : loaded) System.out.println("  " + p);

        // Clean up
        new File(csvFile).delete();

        System.out.println("\nNote: in production, use a library like Gson or Jackson");
        System.out.println("for JSON serialization — it handles edge cases automatically.");
    }
}
