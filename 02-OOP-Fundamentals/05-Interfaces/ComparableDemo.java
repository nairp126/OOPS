// ComparableDemo.java — 02-OOP-Fundamentals/05-Interfaces
// Concept: Implementing the Comparable interface for natural ordering
// Module: 02-OOP-Fundamentals
//
// The java.lang.Comparable<T> interface has one method: compareTo(T other).
// Implementing it lets your objects be sorted by Arrays.sort() and
// Collections.sort() without any extra code.

import java.util.Arrays;

public class ComparableDemo {

    // Product implements Comparable so it can be sorted by price
    static class Product implements Comparable<Product> {
        private String name;
        private double price;

        Product(String name, double price) {
            this.name = name;
            this.price = price;
        }

        // compareTo contract:
        //   return negative  → this comes BEFORE other
        //   return zero      → this and other are EQUAL
        //   return positive  → this comes AFTER other
        @Override
        public int compareTo(Product other) {
            // Double.compare handles NaN and -0.0 correctly
            return Double.compare(this.price, other.price);
        }

        @Override
        public String toString() {
            return String.format("%-15s $%.2f", name, price);
        }
    }

    public static void main(String[] args) {
        Product[] products = {
            new Product("Laptop",     999.99),
            new Product("Mouse",       29.99),
            new Product("Keyboard",    79.99),
            new Product("Monitor",    349.99),
            new Product("USB Hub",     19.99),
        };

        System.out.println("Before sorting:");
        for (Product p : products) System.out.println("  " + p);

        // Arrays.sort uses compareTo internally — no custom comparator needed
        Arrays.sort(products);

        System.out.println("\nAfter sorting by price (ascending):");
        for (Product p : products) System.out.println("  " + p);

        // Cheapest and most expensive are now at the ends of the sorted array
        System.out.println("\nCheapest : " + products[0]);
        System.out.println("Most exp : " + products[products.length - 1]);
    }
}
