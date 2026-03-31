# 🤖 Challenge: Modern Java Features

**Topic**: Records, Enhanced Switch, Text Blocks, Sealed Classes, Stream API

---

## 🟢 Beginner — The Product Record

### Problem Statement

A small e-commerce app needs to store product data. Your job is to model a product using a **Record** and display it cleanly using a **Text Block**.

### Tasks

1. Create a `record` called `Product` with three components: `String name`, `double price`, and `String category`.
2. Create at least three `Product` instances (e.g., a book, a laptop, a pen).
3. Print a formatted product catalogue using a **Text Block** as the template.
4. Use the auto-generated `toString()` to print one product directly.

### Acceptance Criteria

- `Product` must be declared as a `record` (no manual getters or setters).
- The catalogue output must use a text block (`"""`).
- The program must compile and run without errors.
- Calling `product.name()` and `product.price()` must return the correct values.

---

## 🟡 Intermediate — The Order Processor

### Problem Statement

Extend the product model to process orders. An order has a status (`PENDING`, `SHIPPED`, `DELIVERED`, `CANCELLED`), and the system must produce a human-readable message for each status using an **enhanced switch expression**.

### Tasks

1. Reuse (or recreate) the `Product` record from the Beginner tier.
2. Create a `record` called `Order` with components: `Product product`, `int quantity`, and `String status`.
3. Write a method `String describeOrder(Order order)` that uses an **enhanced switch expression** on `order.status()` to return a descriptive message:
   - `"PENDING"` → `"Your order for <name> is being prepared."`
   - `"SHIPPED"` → `"Your order for <name> is on its way!"`
   - `"DELIVERED"` → `"Your order for <name> has arrived. Enjoy!"`
   - `"CANCELLED"` → `"Your order for <name> was cancelled."`
   - default → `"Unknown status."`
4. Print the result for at least three different orders.

### Acceptance Criteria

- `Order` must be a `record`.
- The status message must be produced by a **switch expression** (not a switch statement) — the result is assigned to a variable.
- No `break` statements inside the switch.
- The method must handle the `default` case.

<details><summary>Hint</summary>

Use the arrow (`->`) syntax in your switch expression so each case directly returns a value:

```java
String message = switch (order.status()) {
    case "PENDING"   -> "Your order for " + order.product().name() + " is being prepared.";
    case "SHIPPED"   -> ...;
    // ...
    default          -> "Unknown status.";
};
```

Remember: `order.product().name()` chains the record accessors — no `get` prefix needed.

</details>

---

## 🔴 Advanced — The Product Pipeline

### Problem Statement

Build a small data processing pipeline that combines **Records**, **Sealed Classes**, and the **Stream API** to analyse a product catalogue.

### Tasks

1. Define a `sealed interface Category permits Electronics, Books, Stationery {}` with three `record` implementations, each carrying a `String label`.
2. Create a `record Product(String name, double price, Category category)`.
3. Build a `List<Product>` with at least 8 products across all three categories.
4. Using the **Stream API**, produce the following outputs:
   - A `List<String>` of product names in the `Electronics` category, sorted alphabetically.
   - The **average price** of all `Books` (use `mapToDouble` + `average()`).
   - The **most expensive product** overall (use `max` or `reduce`).
   - A `Map<String, List<Product>>` grouping products by their category label (use `Collectors.groupingBy`).
5. Print all four results clearly labelled.

### Acceptance Criteria

- `Category` must be a `sealed interface` with `permits`.
- `Product` must be a `record`.
- All four analyses must use Stream pipelines (no manual for-loops for the analysis logic).
- The grouping map must use `Collectors.groupingBy`.
- Code must compile and produce correct output.

<details><summary>Hint</summary>

For filtering by category type, use `instanceof` pattern matching inside `filter`:

```java
List<String> electronics = products.stream()
    .filter(p -> p.category() instanceof Electronics)
    .map(Product::name)
    .sorted()
    .collect(Collectors.toList());
```

For the average price of Books:

```java
OptionalDouble avgBookPrice = products.stream()
    .filter(p -> p.category() instanceof Books)
    .mapToDouble(Product::price)
    .average();
```

For grouping by category label, access the label through the sealed type:

```java
Map<String, List<Product>> grouped = products.stream()
    .collect(Collectors.groupingBy(p -> switch (p.category()) {
        case Electronics e -> e.label();
        case Books b       -> b.label();
        case Stationery s  -> s.label();
    }));
```

</details>
