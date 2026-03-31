// CollectorsDemo.java — 06-Modern-Java-Features/05-Streams
// Concept: Advanced Collectors — groupingBy, partitioningBy, joining, toMap
// Module: 06-Modern-Java-Features
//
// Collectors.toList() is just the beginning. The Collectors utility class
// provides powerful terminal operations for grouping, partitioning, and
// summarizing stream data.

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CollectorsDemo {

    record Employee(String name, String dept, double salary) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
            new Employee("Alice",   "Engineering", 95000),
            new Employee("Bob",     "Marketing",   72000),
            new Employee("Carol",   "Engineering", 88000),
            new Employee("Dave",    "HR",          65000),
            new Employee("Eve",     "Marketing",   78000),
            new Employee("Frank",   "Engineering", 102000),
            new Employee("Grace",   "HR",          70000)
        );

        // --- groupingBy: group elements by a classifier ---
        Map<String, List<Employee>> byDept = employees.stream()
            .collect(Collectors.groupingBy(Employee::dept));  // group by department

        System.out.println("Employees by department:");
        byDept.forEach((dept, emps) -> {
            System.out.println("  " + dept + ":");
            emps.forEach(e -> System.out.println("    " + e.name()));
        });

        // --- groupingBy + downstream collector: count per group ---
        Map<String, Long> countByDept = employees.stream()
            .collect(Collectors.groupingBy(Employee::dept, Collectors.counting()));
        System.out.println("\nHeadcount by department: " + countByDept);

        // --- groupingBy + averagingDouble: average salary per department ---
        Map<String, Double> avgSalary = employees.stream()
            .collect(Collectors.groupingBy(
                Employee::dept,
                Collectors.averagingDouble(Employee::salary)
            ));
        System.out.println("\nAverage salary by department:");
        avgSalary.forEach((dept, avg) -> System.out.printf("  %-15s $%.0f%n", dept, avg));

        // --- partitioningBy: split into two groups (true/false) ---
        Map<Boolean, List<Employee>> highEarners = employees.stream()
            .collect(Collectors.partitioningBy(e -> e.salary() >= 80000));
        System.out.println("\nHigh earners (≥$80k): " +
            highEarners.get(true).stream().map(Employee::name).toList());
        System.out.println("Others: " +
            highEarners.get(false).stream().map(Employee::name).toList());

        // --- joining: concatenate strings ---
        String names = employees.stream()
            .map(Employee::name)
            .sorted()
            .collect(Collectors.joining(", ", "[", "]"));  // delimiter, prefix, suffix
        System.out.println("\nAll names: " + names);

        // --- toMap: convert stream to a Map ---
        Map<String, Double> salaryMap = employees.stream()
            .collect(Collectors.toMap(Employee::name, Employee::salary));
        System.out.println("\nAlice's salary: $" + salaryMap.get("Alice"));
    }
}
