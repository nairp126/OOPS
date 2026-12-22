# 06-Modern-Java-Features: Java 17+

> **Related:** [11-Functional-Programming](../11-Functional-Programming/README.md) goes further into lambdas and streams.

Welcome to the **Modern Era**! Java has evolved massively since Java 8.  
This module covers the "Game Changer" features introduced between Java 14 and Java 21 that make code cleaner, safer, and more expressive.

---

## ⚡ Quick Reference

- **Records** replace verbose POJOs — one line replaces 50 lines of boilerplate
- **Enhanced Switch** uses `->` arrows, returns values, and eliminates fall-through bugs
- **Text Blocks** (`"""`) let you write multi-line strings without escape characters
- **Sealed Classes** restrict which classes can extend a type, enabling exhaustive pattern matching
- **Stream API** chains `filter`, `map`, `sorted`, and `collect` into readable data pipelines

---

## 🚀 Concepts & Analogies

## ⚡ Quick Reference

- **Records** replace verbose POJOs — one line replaces 50 lines of boilerplate
- **Enhanced Switch** uses `->` arrows, returns values, and eliminates fall-through bugs
- **Text Blocks** (`"""`) let you write multi-line strings without escape characters
- **Sealed Classes** restrict which classes can extend a type, enabling exhaustive pattern matching
- **Stream API** chains `filter`, `map`, `sorted`, and `collect` into readable data pipelines

---

## 🚀 Concepts & Analogies

### 1. Records (Java 14)

**Concept**: Concise data carriers.  
**Why**: Writing POJOs (Plain Old Java Objects) involves 90% boilerplate (getters, toString, equals).  
**Benefit**: `record User(String name) {}` replaces 50 lines of code.

**Analogy**: A Record is like a pre-printed form — the fields are fixed and labelled, you just fill in the values. A regular class is like a blank sheet of paper where you have to draw the form yourself every time.

### 2. Enhanced Switch (Java 14)

**Concept**: Switch as an expression.  
**Why**: The old `switch` was error-prone (forgot `break`?) and couldn't return values.  
**Benefit**: Use `->` arrows. No fall-through errors. Can be used in assignments: `int days = switch(month) { ... }`.

**Analogy**: The old switch is like a vending machine where you press a button and have to manually stop the machine from dispensing everything. The new switch is like a menu — you pick one item and only that item is served.

### 3. Text Blocks (Java 15)

**Concept**: Multi-line strings.  
**Why**: Embedding JSON/SQL used to look like `"SELECT * FROM \n" + " WHERE id = 1"`.  
**Benefit**: Use `"""` to write strings exactly as they appear.

**Analogy**: Text blocks are like copy-pasting from a document directly into your code — no need to manually add `\n` and `+` on every line.

### 4. Sealed Classes (Java 17)

**Concept**: Controlled inheritance.  
**Why**: Sometimes you want to represent a fixed hierarchy (e.g., `Result` is either `Success` or `Failure`, nothing else).  
**Benefit**: You declare exactly *who* can extend your class using `permits`.

## Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [UserRecord.java](./01-Records/UserRecord.java) | **Records** | Comparing the old verbose Class way vs the new 1-line Record way. |
| [RecordAdvanced.java](./01-Records/RecordAdvanced.java) | **Record Features** | Compact constructors for validation, custom methods, and implementing interfaces. |
| [RecordPatterns.java](./01-Records/RecordPatterns.java) | **Record Patterns** | Pattern matching switch with sealed interfaces and record deconstruction (Java 21). |
| [EnhancedSwitch.java](./02-Switch/EnhancedSwitch.java) | **Switch** | Using the arrow syntax to simplify logic. |
| [SwitchExpressionDemo.java](./02-Switch/SwitchExpressionDemo.java) | **Switch Expressions** | Switch as an expression with `yield` for multi-statement blocks. |
| [SwitchPatternMatching.java](./02-Switch/SwitchPatternMatching.java) | **Pattern Matching Switch** | Type patterns, guarded patterns (`when`), and null handling (Java 21). |
| [JsonString.java](./03-TextBlocks/JsonString.java) | **Text Blocks** | Writing clean JSON without escape characters. |
| [HtmlTemplate.java](./03-TextBlocks/HtmlTemplate.java) | **Text Block Formatting** | HTML and SQL text blocks with `String.formatted()` for interpolation. |
| [TextBlockFormatting.java](./03-TextBlocks/TextBlockFormatting.java) | **Indentation Rules** | Indentation stripping, trailing newline control, `\s` and line-continuation escapes. |
| [ShapeHierarchy.java](./04-SealedClasses/ShapeHierarchy.java) | **Sealed Classes** | A Shape interface that strictly permits only Circle and Rectangle. |
| [SealedHierarchyDemo.java](./04-SealedClasses/SealedHierarchyDemo.java) | **Sealed + Records** | `Result<T>` sealed interface with `Success`, `Failure`, `Pending` variants. |
| [SealedInterfaceExample.java](./04-SealedClasses/SealedInterfaceExample.java) | **Domain Modelling** | Payment methods as a sealed interface — exhaustive switch without default. |
| [StreamApiDemo.java](./05-Streams/StreamApiDemo.java) | **Stream API** | Complete pipeline: filter, map, sorted, distinct, and collect. |
| [CollectorsDemo.java](./05-Streams/CollectorsDemo.java) | **Advanced Collectors** | `groupingBy`, `partitioningBy`, `joining`, and `toMap` collectors. |
| [OptionalDemo.java](./05-Streams/OptionalDemo.java) | **Optional** | `Optional.of`, `orElse`, `map`, `flatMap`, and `ifPresent` for null-safe code. |lti-statement blocks. |
| [SwitchPatternMatching.java](./02-Switch/SwitchPatternMatching.java) | **Pattern Matching Switch** | Type patterns, guarded patterns (`when`), and null handling (Java 21). |
| [JsonString.java](./03-TextBlocks/JsonString.java) | **Text Blocks** | Writing clean JSON without escape characters. |
| [HtmlTemplate.java](./03-TextBlocks/HtmlTemplate.java) | **Text Block Formatting** | HTML and SQL text blocks with `String.formatted()` for interpolation. |
| [TextBlockFormatting.java](./03-TextBlocks/TextBlockFormatting.java) | **Indentation Rules** | Indentation stripping, trailing newline control, `\s` and line-continuation escapes. |
| [ShapeHierarchy.java](./04-SealedClasses/ShapeHierarchy.java) | **Sealed Classes** | A Shape interface that strictly permits only Circle and Rectangle. |
| [SealedHierarchyDemo.java](./04-SealedClasses/SealedHierarchyDemo.java) | **Sealed + Records** | `Result<T>` sealed interface with `Success`, `Failure`, `Pending` variants. |
| [SealedInterfaceExample.java](./04-SealedClasses/SealedInterfaceExample.java) | **Domain Modelling** | Payment methods as a sealed interface — exhaustive switch without default. |
| [StreamApiDemo.java](./05-Streams/StreamApiDemo.java) | **Stream API** | Complete pipeline: filter, map, sorted, distinct, and collect. |
| [CollectorsDemo.java](./05-Streams/CollectorsDemo.java) | **Advanced Collectors** | `groupingBy`, `partitioningBy`, `joining`, and `toMap` collectors. |
| [OptionalDemo.java](./05-Streams/OptionalDemo.java) | **Optional** | `Optional.of`, `orElse`, `map`, `flatMap`, and `ifPresent` for null-safe code. |shed products (results) come out the other end.

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [UserRecord.java](./01-Records/UserRecord.java) | **Records** | Comparing the old verbose Class way vs the new 1-line Record way. |
| [EnhancedSwitch.java](./02-Switch/EnhancedSwitch.java) | **Switch** | Using the arrow syntax to simplify logic. |
| [JsonString.java](./03-TextBlocks/JsonString.java) | **Text Blocks** | Writing clean JSON without escape characters. |
| [ShapeHierarchy.java](./04-SealedClasses/ShapeHierarchy.java) | **Sealed Classes** | A Shape interface that strictly permits only Circle and Rectangle. |
| [StreamApiDemo.java](./05-Streams/StreamApiDemo.java) | **Stream API** | Complete pipeline: filter, map, sorted, distinct, and collect. |

---

## 🙋 Interview Bank

### Q1: What is the difference between a Record and a regular Class?

**Answer**: Records are **immutable** (fields are final) and purely data-driven. They automatically generate `equals()`, `hashCode()`, and `toString()`. You cannot extend a Record (it's implicitly final). A regular class is mutable by default and requires you to write all boilerplate manually.

```java
// Record — one line
record Point(int x, int y) {}

// Equivalent class — ~30 lines of boilerplate
class Point {
    private final int x, y;
    public Point(int x, int y) { this.x = x; this.y = y; }
    public int x() { return x; }
    public int y() { return y; }
    // equals, hashCode, toString...
}
```

### Q2: Can a Record have methods?

**Answer**: Yes! You can add custom validation in the compact constructor or add helper methods. You just cannot add extra instance fields.

```java
record Temperature(double celsius) {
    Temperature { // compact constructor
        if (celsius < -273.15) throw new IllegalArgumentException("Below absolute zero");
    }
    double toFahrenheit() { return celsius * 9 / 5 + 32; }
}
```

### Q3: What is the benefit of Sealed Classes?

**Answer**: They allow for **exhaustive pattern matching**. If you write a switch on a Sealed Class, the compiler knows exactly all possible subclasses, so you don't need a default case and the compiler warns you if you miss a branch.

```java
sealed interface Shape permits Circle, Rectangle {}
// Compiler enforces all cases are handled:
double area = switch (shape) {
    case Circle c    -> Math.PI * c.radius() * c.radius();
    case Rectangle r -> r.width() * r.height();
};
```

### Q4: When should you use a Text Block vs a regular String?

**Answer**: Use a Text Block when the string spans multiple lines or contains characters that would require heavy escaping (JSON, SQL, HTML, XML). Use a regular String for short, single-line values. Text Blocks preserve indentation relative to the closing `"""`.

```java
// Text Block — readable
String json = """
        {
            "name": "Alice",
            "age": 30
        }
        """;
```

### Q5: What is the difference between `filter` and `map` in the Stream API?

**Answer**: `filter` removes elements that don't match a predicate — the output has the same type but fewer elements. `map` transforms each element into a new value — the output has the same count but potentially a different type.

```java
List<String> names = List.of("Alice", "Bob", "Charlie");
// filter: keep only names longer than 3 chars
names.stream().filter(n -> n.length() > 3);  // ["Alice", "Charlie"]
// map: convert to uppercase
names.stream().map(String::toUpperCase);      // ["ALICE", "BOB", "CHARLIE"]
```

### Q6: How does the enhanced switch expression differ from the traditional switch statement?

**Answer**: The enhanced switch uses `->` (arrow) syntax, returns a value directly, does not fall through between cases, and can be used as an expression in assignments. The traditional switch uses `:` and `break`, falls through by default, and cannot return a value.

```java
// Traditional (fall-through risk)
int result;
switch (day) {
    case MONDAY: result = 1; break;
    default:     result = 0;
}

// Enhanced (no fall-through, returns value)
int result = switch (day) {
    case MONDAY -> 1;
    default     -> 0;
};
```

### Q7: Compare `Runnable` vs a lambda expression — when would you use each?

**Answer**: A lambda is the modern, concise way to implement any single-abstract-method (SAM) interface, including `Runnable`. Use a lambda when the implementation is short and inline. Use a named class when the logic is complex, reusable, or needs to be tested independently.

```java
// Old style
Runnable r = new Runnable() {
    public void run() { System.out.println("Hello"); }
};

// Lambda
Runnable r = () -> System.out.println("Hello");
```

---

## 📋 Cheat Sheet

```java
// Record
record Point(int x, int y) {}
Point p = new Point(3, 4);
p.x(); p.y(); // auto-generated accessors

// Enhanced Switch expression
String label = switch (code) {
    case 1 -> "One";
    case 2 -> "Two";
    default -> "Other";
};

// Text Block
String sql = """
        SELECT *
        FROM users
        WHERE active = true
        """;

// Sealed class
sealed interface Result permits Success, Failure {}
record Success(String value) implements Result {}
record Failure(String error)  implements Result {}

// Stream pipeline
List<String> result = names.stream()
    .filter(n -> n.startsWith("A"))
    .map(String::toUpperCase)
    .sorted()
    .collect(Collectors.toList());
```
