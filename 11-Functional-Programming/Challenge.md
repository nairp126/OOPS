# Challenge: Functional Programming in Java

---

## 🟢 Beginner

**Problem:** Write a program that uses a lambda to implement a custom `@FunctionalInterface` called `NumberChecker` with a single method `boolean check(int n)`. Create three instances of `NumberChecker` using lambdas:
1. One that returns `true` if the number is even.
2. One that returns `true` if the number is positive.
3. One that returns `true` if the number is a perfect square (e.g., 1, 4, 9, 16).

Test each checker against the numbers `[-4, 0, 1, 4, 7, 9, 16]` and print the results.

**Acceptance Criteria:**
- `NumberChecker` is annotated with `@FunctionalInterface`.
- All three checkers are implemented as lambdas (no anonymous inner classes).
- Output clearly shows which numbers pass each checker.
- The program compiles and runs with `javac`/`java` (Java 17+).

---

## 🟡 Intermediate

**Problem:** Using the four built-in functional interfaces (`Function`, `Predicate`, `Consumer`, `Supplier`), build a small "data enrichment" pipeline for a list of raw product name strings:

1. Use a `Predicate<String>` to filter out blank or null entries.
2. Use a `Function<String, String>` to trim and title-case each name (e.g., `"  laptop  "` → `"Laptop"`).
3. Use `Function.andThen` to chain a second `Function` that appends `" [VERIFIED]"` to each name.
4. Use a `Consumer<String>` to print each enriched name.
5. Use a `Supplier<List<String>>` to provide the initial raw data list.

**Acceptance Criteria:**
- Each step uses the correct functional interface type.
- `andThen` is used to chain at least two `Function` instances.
- The `Supplier` is called to obtain the data (not a hardcoded variable).
- No streams are used — iterate manually with a loop.
- Output shows only the enriched, non-blank names.

<details><summary>Hint</summary>

Start by defining your `Supplier<List<String>>` that returns a `List.of(...)` with some blank entries mixed in. Then loop over `supplier.get()`, apply the `Predicate` to skip blanks, and apply the chained `Function` to transform each valid entry. Finally pass the result to the `Consumer`.

For title-casing: `Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase()` after trimming.

</details>

---

## 🔴 Advanced

**Problem:** Build a data processing pipeline using the Stream API that analyses a list of `Order` objects. Each `Order` has a `customerId` (String), `product` (String), and `amount` (double).

Your pipeline must:
1. **Filter** out orders with an `amount` less than or equal to zero (invalid orders).
2. **Transform** each order into a summary string: `"<customerId>: <product> ($<amount>)"`.
3. **Group** the summaries by `customerId` using `Collectors.groupingBy`.
4. **Print** each customer's order summaries.
5. Additionally, compute the **total revenue** (sum of all valid order amounts) using `reduce` or `Collectors.summingDouble`.

The Advanced tier requires combining Stream API knowledge from this module with the `Map` and collection iteration skills from module **04-Data-Structures**.

**Acceptance Criteria:**
- `Order` is defined as a class or record with the three fields.
- The pipeline uses at least `filter`, `map`, and `collect` (with `groupingBy`).
- `reduce` or `Collectors.summingDouble` is used for the total revenue calculation.
- The result `Map<String, List<String>>` is iterated and printed using `Map.forEach` or `entrySet()`.
- Invalid orders (amount ≤ 0) are excluded from both the grouping and the revenue total.
- The program compiles and runs cleanly with Java 17+.

<details><summary>Hint</summary>

Define your `Order` class first. Build the list with a mix of valid and invalid amounts. Chain `.filter(o -> o.amount > 0)` before `.map(...)`. For grouping, use:

```java
Map<String, List<String>> grouped = orders.stream()
    .filter(o -> o.amount > 0)
    .map(o -> Map.entry(o.customerId, o.customerId + ": " + o.product + " ($" + o.amount + ")"))
    ...
```

Or map to the summary string first, then group. For revenue, run a second stream (or use `Collectors.teeing` if you want a single pass). Iterate the result map with `grouped.forEach((id, summaries) -> ...)`.

</details>
