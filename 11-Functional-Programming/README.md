# 11-Functional-Programming: Think in Functions

> **Start here first:** [06-Modern-Java-Features](../06-Modern-Java-Features/README.md) introduces streams.

Java 8 introduced a functional programming style that lets you treat behavior as data — passing functions around, composing them, and processing collections declaratively with the Stream API.

---

## ⚡ Quick Reference

- A **lambda** is an anonymous function: `(params) -> body` — no class, no name, just behavior.
- **Functional interfaces** have exactly one abstract method; lambdas implement them inline.
- The four built-in workhorses: `Function<T,R>` (transform), `Predicate<T>` (test), `Consumer<T>` (consume), `Supplier<T>` (produce).
- **Method references** (`Class::method`) are shorthand lambdas when the lambda just calls an existing method.
- A **Stream pipeline** = source → intermediate ops (lazy) → terminal op (triggers execution).

---

## 🎓 Concepts & Analogies

### 1. Lambda Expressions

**Analogy:** A lambda is like a **sticky note with instructions**. Instead of writing a full letter (a named class), you jot down a quick note — `"multiply by 2"` — and hand it to whoever needs it. The recipient doesn't care who wrote it; they just follow the instruction.

Lambdas implement a **functional interface** — any interface with exactly one abstract method. The compiler infers the types from context.

```java
// Before lambdas: anonymous inner class
Runnable r1 = new Runnable() {
    public void run() { System.out.println("Hello"); }
};

// With lambda: same thing, much shorter
Runnable r2 = () -> System.out.println("Hello");

// Two-arg lambda for Comparator
Comparator<String> byLength = (a, b) -> a.length() - b.length();
```

---

### 2. Functional Interfaces

**Analogy:** Think of functional interfaces as **job descriptions**. `Function` is the "transformer" role (takes input, returns output). `Predicate` is the "gatekeeper" (decides yes/no). `Consumer` is the "worker" (does something, returns nothing). `Supplier` is the "vending machine" (produces a value on demand, takes nothing).

| Interface | Signature | Purpose |
|---|---|---|
| `Function<T,R>` | `R apply(T t)` | Transform T → R |
| `Predicate<T>` | `boolean test(T t)` | Test a condition |
| `Consumer<T>` | `void accept(T t)` | Consume a value |
| `Supplier<T>` | `T get()` | Produce a value |

Each supports composition: `andThen`, `compose`, `and`, `or`, `negate`.

---

### 3. Method References

**Analogy:** A method reference is like **speed-dial**. Instead of writing out the full instructions `(x) -> System.out.println(x)`, you just say "use the println button" — `System.out::println`. Same result, less noise.

Four types:

| Type | Syntax | Equivalent Lambda |
|---|---|---|
| Static | `ClassName::staticMethod` | `(x) -> ClassName.staticMethod(x)` |
| Unbound instance | `ClassName::instanceMethod` | `(obj, x) -> obj.instanceMethod(x)` |
| Bound instance | `instance::instanceMethod` | `(x) -> instance.instanceMethod(x)` |
| Constructor | `ClassName::new` | `(x) -> new ClassName(x)` |

---

### 4. Stream API Pipeline

**Analogy:** A Stream pipeline is like an **assembly line**. Raw materials (your data) enter at one end. Each station (intermediate operation) does one transformation — filter out defects, reshape parts, sort them. The final station (terminal operation) packages the finished product. Nothing moves until the packaging station starts — that's the "lazy evaluation" of intermediate ops.

```
Source → filter() → map() → sorted() → collect()
  ↑                                         ↑
data in                               result out
```

Key rules:
- Intermediate ops are **lazy** — they don't execute until a terminal op is called.
- A stream can only be consumed **once**.
- Streams do **not** modify the original collection.

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [LambdaBasics.java](./01-Lambdas/LambdaBasics.java) | **Lambda Expressions** | Demonstrates Runnable, Comparator, and a custom `@FunctionalInterface` using lambda syntax. |
| [FunctionalInterfaces.java](./01-Lambdas/FunctionalInterfaces.java) | **Built-in Functional Interfaces** | Shows `Function`, `Predicate`, `Consumer`, and `Supplier` with composition (`andThen`, `and`, `negate`). |
| [HigherOrderFunctions.java](./01-Lambdas/HigherOrderFunctions.java) | **Higher-Order Functions** | Functions that take or return other functions; `Predicate` factory and `Comparator.comparing`. |
| [StreamPipeline.java](./02-Streams/StreamPipeline.java) | **Stream Pipeline Basics** | Builds a complete pipeline: List source → `filter` → `map` → `collect`. |
| [StreamAdvanced.java](./02-Streams/StreamAdvanced.java) | **Advanced Stream Ops** | Demonstrates `flatMap`, `sorted`, `distinct`, `reduce`, and `Collectors.groupingBy`. |
| [ParallelStreams.java](./02-Streams/ParallelStreams.java) | **Parallel Streams** | `.parallel()` for multi-core processing; `forEachOrdered` to preserve order; when to use parallel. |
| [MethodRefDemo.java](./03-MethodReferences/MethodRefDemo.java) | **Method References** | Covers all four method reference types: static, unbound instance, bound instance, and constructor. |
| [ComparatorMethodRefs.java](./03-MethodReferences/ComparatorMethodRefs.java) | **Comparator + Method Refs** | Multi-key sorting with `Comparator.comparing`, `thenComparing`, `reversed`, and `nullsLast`. |
| [FunctionalPipeline.java](./03-MethodReferences/FunctionalPipeline.java) | **Functional Pipeline** | Combines static, instance-unbound, and constructor method references in a stream pipeline. |

---

## 🙋 Interview Bank

### Q1: What is the difference between a lambda and an anonymous inner class?

**Answer:** Both implement an interface inline, but lambdas are more concise and have different scoping rules. An anonymous inner class creates a new scope (its own `this`), while a lambda captures the enclosing class's `this`. Lambdas also cannot have state (fields), whereas anonymous inner classes can.

```java
// Anonymous inner class — has its own 'this', can have fields
Runnable r1 = new Runnable() {
    public void run() { System.out.println("anon class"); }
};

// Lambda — no new scope, no fields, 'this' refers to enclosing class
Runnable r2 = () -> System.out.println("lambda");
```

---

### Q2: What is a functional interface and how does `@FunctionalInterface` help?

**Answer:** A functional interface has exactly one abstract method. The `@FunctionalInterface` annotation is optional but recommended — it causes a compile-time error if you accidentally add a second abstract method, protecting the contract.

```java
@FunctionalInterface
interface Transformer {
    String transform(String input); // exactly one abstract method
    // default methods are allowed — they don't count
    default String transformAndTrim(String s) { return transform(s).trim(); }
}
```

---

### Q3: What is the difference between `map` and `flatMap` in the Stream API?

**Answer:** `map` applies a function to each element and produces one output per input (1-to-1). `flatMap` applies a function that returns a stream per element, then flattens all those streams into one (1-to-many, then flatten).

```java
List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4));

// map produces Stream<List<Integer>> — still nested
nested.stream().map(l -> l).forEach(System.out::println);

// flatMap flattens to Stream<Integer>
nested.stream()
      .flatMap(List::stream)   // each List becomes a stream, then merged
      .forEach(System.out::println); // prints 1 2 3 4
```

---

### Q4: Compare `Function.andThen` vs `Function.compose` — what is the difference?

**Answer:** Both chain two functions, but the order differs. `f.andThen(g)` runs `f` first, then `g` (left-to-right). `f.compose(g)` runs `g` first, then `f` (right-to-left).

```java
Function<Integer, Integer> times2 = x -> x * 2;
Function<Integer, Integer> plus3  = x -> x + 3;

// andThen: times2 first, then plus3 → (5*2)+3 = 13
int r1 = times2.andThen(plus3).apply(5);  // 13

// compose: plus3 first, then times2 → (5+3)*2 = 16
int r2 = times2.compose(plus3).apply(5);  // 16
```

---

### Q5: What is lazy evaluation in streams and why does it matter?

**Answer:** Intermediate stream operations (`filter`, `map`, `sorted`, etc.) are lazy — they build a pipeline description but do no work until a terminal operation (`collect`, `forEach`, `count`) is called. This matters for performance: if you chain `filter` before `map`, only elements that pass the filter are mapped, avoiding unnecessary work.

```java
List<String> names = List.of("Alice", "Bob", "Charlie");
// Nothing executes here — just builds the pipeline
Stream<String> pipeline = names.stream()
    .filter(n -> n.length() > 3)
    .map(String::toUpperCase);

// Execution starts NOW when terminal op is called
List<String> result = pipeline.collect(Collectors.toList());
```

---

### Q6: What are the four types of method references and when would you use each?

**Answer:** Use method references whenever a lambda does nothing but call an existing method — they're more readable.

```java
// 1. Static: Integer::parseInt  →  (s) -> Integer.parseInt(s)
List.of("1","2","3").stream().map(Integer::parseInt).forEach(System.out::println);

// 2. Unbound instance: String::toUpperCase  →  (s) -> s.toUpperCase()
List.of("a","b").stream().map(String::toUpperCase).forEach(System.out::println);

// 3. Bound instance: System.out::println  →  (x) -> System.out.println(x)
List.of("hello","world").forEach(System.out::println);

// 4. Constructor: ArrayList::new  →  () -> new ArrayList<>()
Supplier<List<String>> listFactory = ArrayList::new;
```

---

## 📋 Cheat Sheet

```java
// Lambdas
Runnable r = () -> System.out.println("hi");    // no-arg
Comparator<String> c = (a, b) -> a.compareTo(b); // two-arg
Function<String, Integer> f = s -> s.length();  // single-arg
// Built-in interfaces: Function<T,R>, Predicate<T>, Consumer<T>, Supplier<T>
// Composition
f1.andThen(f2)  // f2(f1(x)) left-to-right  |  f1.compose(f2) right-to-left
p1.and(p2)  p1.or(p2)  p1.negate()
// Method references
ClassName::staticMethod      // static
ClassName::instanceMethod    // unbound instance
instance::instanceMethod     // bound instance
ClassName::new               // constructor
// Stream pipeline
list.stream()
    .filter(x -> x > 0)              // intermediate (lazy)
    .map(String::valueOf)            // intermediate (lazy)
    .sorted()                        // intermediate (lazy)
    .collect(Collectors.toList());   // terminal — triggers execution
// Other terminals: count(), findFirst(), forEach(), reduce(id, fn)
// Grouping:  Collectors.groupingBy(keyFn)
```
