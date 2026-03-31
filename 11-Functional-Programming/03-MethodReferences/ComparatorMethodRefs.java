// ComparatorMethodRefs.java — 11-Functional-Programming/03-MethodReferences
// Concept: Method references with Comparator for sorting
// Module: 11-Functional-Programming
//
// Method references shine when used with Comparator.comparing() —
// they make sort expressions read like plain English.

import java.util.Comparator;
import java.util.List;

public class ComparatorMethodRefs {

    record Employee(String name, String department, double salary, int yearsExp) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee("Alice",   "Engineering", 95000, 5),
            new Employee("Bob",     "Marketing",   72000, 3),
            new Employee("Carol",   "Engineering", 88000, 7),
            new Employee("Dave",    "HR",          65000, 2),
            new Employee("Eve",     "Marketing",   78000, 4),
            new Employee("Frank",   "Engineering", 95000, 6)
        );

        // --- Single-key sort with method reference ---
        List<Employee> byName = employees.stream()
            .sorted(Comparator.comparing(Employee::name))  // method reference as key extractor
            .toList();
        System.out.println("By name:");
        byName.forEach(e -> System.out.println("  " + e.name()));

        // --- Reverse order ---
        List<Employee> bySalaryDesc = employees.stream()
            .sorted(Comparator.comparingDouble(Employee::salary).reversed())
            .toList();
        System.out.println("\nBy salary (desc):");
        bySalaryDesc.forEach(e -> System.out.printf("  %-10s $%.0f%n", e.name(), e.salary()));

        // --- Multi-key sort: department then salary descending ---
        Comparator<Employee> byDeptThenSalary = Comparator
            .comparing(Employee::department)                          // primary key
            .thenComparingDouble(Employee::salary).reversed();        // secondary key (desc)

        List<Employee> multiSort = employees.stream()
            .sorted(Comparator.comparing(Employee::department)
                .thenComparingDouble(Employee::salary).reversed())
            .toList();
        System.out.println("\nBy department, then salary (desc):");
        multiSort.forEach(e ->
            System.out.printf("  %-15s %-10s $%.0f%n", e.department(), e.name(), e.salary()));

        // --- Null-safe sorting ---
        List<String> withNulls = List.of("banana", null, "apple", null, "cherry");
        List<String> nullsLast = withNulls.stream()
            .sorted(Comparator.nullsLast(Comparator.naturalOrder()))
            .toList();
        System.out.println("\nNulls last: " + nullsLast);
    }
}
