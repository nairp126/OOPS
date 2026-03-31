# 01-Basics: Java Fundamentals

Welcome to the **Basics** module! This folder contains the foundational building blocks of Java programming. Whether you are a complete beginner or brushing up on syntax, this guide will walk you through the core concepts.

---

## ⚡ Quick Reference

- Java is **statically typed** — every variable must declare its type before use (`int`, `double`, `String`, etc.)
- Every Java program starts execution at `public static void main(String[] args)`
- **Control flow** (`if/else`, `switch`) lets your program make decisions; **loops** (`for`, `while`) let it repeat work
- **Methods** are named, reusable blocks of code — define once, call many times
- Java's `javax.swing.Timer` fires events on a fixed interval, making it easy to build time-based features like a stopwatch

---

## 🎓 Concepts & Analogies

### 1. Classes & Objects

**Concept**: A `Class` is a blueprint or template. An `Object` is a real-world instance created from that blueprint.

**Analogy**: Think of a `Class` as the architectural engineer's *blueprint* for a house. You can't live in the blueprint itself — but you can build 50 identical houses (Objects) from one blueprint (Class). Each house has the same structure, but its own address and paint colour.

```java
HelloStudent student1 = new HelloStudent();          // default constructor
HelloStudent student2 = new HelloStudent("Alice", 20); // parameterized constructor
```

---

### 2. Variables & Data Types

**Concept**: Variables are containers for storing data values. Java is statically typed, meaning you must declare what kind of data goes in the box (`int`, `double`, `String`, `boolean`, etc.).

**Analogy**: A variable is like a labelled moving box. The label says "Kitchen Items" (`String`) — you can't put a mattress (`int`) in it. The type is the rule enforced at compile time, not at runtime.

```java
int age = 20;           // whole numbers
double price = 9.99;    // decimals
String name = "Alice";  // text
boolean active = true;  // true/false flag
```

---

### 3. Control Flow (If/Else, Switch)

**Concept**: Deciding which code to run based on conditions.

**Analogy**:
- **If/Else** is a fork in the road. If the traffic light is green, go; else, stop.
- **Switch** is a vending machine. You press button `1`, you get Coke. You press `2`, you get Pepsi. It jumps directly to the matching slot — no need to check every option in sequence.

```java
// If/Else — evaluates boolean expressions (ranges, compound conditions)
if (average >= 90) { grade = 'A'; }
else if (average >= 75) { grade = 'B'; }
else { grade = 'F'; }

// Switch — matches a single value against fixed cases
switch (day) {
    case 1: dayName = "Monday"; break;
    case 7: dayName = "Sunday"; break;
    default: dayName = "Invalid"; break;
}
```

**Visual Aid — Control Flow Decision Tree:**

```
         [Condition?]
        /             \
      true           false
       |               |
  [Run block A]   [Run block B]
       |               |
       +-------+-------+
               |
          [Continue]
```

For a `switch`, the flow jumps directly to the matching `case` label, bypassing all others — like a lookup table rather than a chain of checks.

---

### 4. Loops

**Concept**: Repeating a block of code multiple times.

**Analogy**: Doing 10 push-ups. The action (push-up) is the same each time; you repeat it until you hit the count (`for` loop) or until you're too tired (`while` loop with a condition). A `break` is like stopping early because you pulled a muscle.

```java
// for loop — use when you know the count upfront
for (int i = 1; i <= 10; i++) { System.out.println(i); }

// while loop — use when the stop condition is dynamic
int i = 1;
while (i <= 10) { System.out.println(i); i++; }
```

---

### 5. Methods

**Concept**: A named, reusable block of code that performs a specific task. Methods can accept inputs (parameters) and return a result.

**Analogy**: A method is like a coffee machine. You put in coffee beans and water (parameters), press a button (call the method), and get espresso back (return value). You don't need to know the internal mechanics every time you want a coffee.

```java
public static double area(double radius) {
    return Math.PI * radius * radius; // formula hidden inside the method
}
// Caller just does: double a = area(2.5);
```

---

### 6. Time & Events (Stopwatch)

**Concept**: `javax.swing.Timer` fires an `ActionEvent` at a fixed interval (e.g., every 1000 ms). You attach a listener that runs your logic each tick.

**Analogy**: A stopwatch is like a metronome. Every beat (tick), the metronome fires a signal. Your code is the musician who responds to each beat — in this case, by incrementing a counter and updating the display.

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [Hello.java](./01-HelloWorld/Hello.java) | **Classes & Constructors** | Classic "Hello World" turned object-oriented. Demonstrates default vs parameterized constructors, `this` keyword, and encapsulation with private fields. |
| [HelloWorld.java](./01-HelloWorld/HelloWorld.java) | **Program Entry Point** | The minimal Java program — `public static void main`. Shows `System.out.println` vs `print` and basic string concatenation. |
| [HelloStudent.java](./01-HelloWorld/HelloStudent.java) | **Instance Methods** | A `HelloStudent` class with fields, constructors, and a `greet()` method. Demonstrates object independence. |
| [AreaCalculator.java](./02-Variables/AreaCalculator.java) | **Method Overloading** | Calculates areas for rectangle, square, circle, and triangle. Shows how methods share a name but differ by parameter signature. |
| [ToDoListSimple.java](./02-Variables/ToDoListSimple.java) | **Variables & Swing GUI** | A mini To-Do List app. Uses `DefaultListModel` and `JList` to manage and display a list of strings; demonstrates event listeners and the EDT. |
| [TypeCasting.java](./02-Variables/TypeCasting.java) | **Type Conversion** | Widening and narrowing casts, `char`↔`int` conversion, and `Integer.parseInt` / `String.valueOf`. |
| [GradeCalculator.java](./03-ControlFlow/GradeCalculator.java) | **If-Else Logic** | Reads three subject marks, computes the average, and assigns a letter grade. Shows ordered range checks with `if-else-if`. |
| [DayOfWeekSwitch.java](./03-ControlFlow/DayOfWeekSwitch.java) | **Switch Statements** | Maps an integer (1–7) to a day name. Demonstrates `case`, `break`, and `default` in a `switch` block. |
| [NumberGuess.java](./03-ControlFlow/NumberGuess.java) | **Boolean Expressions** | Classifies numbers and checks ranges. Shows compound boolean operators (`&&`, `||`) and the ternary operator. |
| [PatternPrinting.java](./04-Loops/PatternPrinting.java) | **Nested Loops** | Prints a descending number triangle. The outer loop controls rows; the inner loop controls columns — a classic 2D iteration pattern. |
| [FibonacciLoop.java](./04-Loops/FibonacciLoop.java) | **While Loop** | Generates the Fibonacci sequence using a `while` loop and variable swapping. Also demonstrates `do-while`. |
| [MultiplicationTable.java](./04-Loops/MultiplicationTable.java) | **Nested For Loops** | Prints a 9×9 multiplication table with formatted output. Demonstrates `break` and `continue`. |
| [Stopwatch.java](./05-Time/Stopwatch.java) | **Timing & Events** | A working Swing stopwatch. Uses `javax.swing.Timer` to fire events every second, updating a label — introduction to event-driven programming. |
| [DateTimeDemo.java](./05-Time/DateTimeDemo.java) | **java.time API** | `LocalDate`, `LocalTime`, `LocalDateTime`, `Duration`, and `DateTimeFormatter` — the modern date/time API. |
| [TimerDemo.java](./05-Time/TimerDemo.java) | **Benchmarking** | `System.nanoTime()` for high-resolution timing. Compares a loop sum vs the Gauss formula to illustrate O(n) vs O(1). |

---

## 🙋 Interview Bank

### Q1: What is method overloading, and why is it useful?

**Answer**: Method overloading lets a class define multiple methods with the same name but different parameter lists (different types, count, or order). The compiler picks the right version at compile time based on the arguments you pass.

```java
public static double area(double radius) { ... }          // circle
public static double area(double length, double breadth) { ... } // rectangle
// Caller: area(2.5) → circle; area(4, 3) → rectangle
```

It improves readability — you call `area()` regardless of shape, and Java figures out the math.

---

### Q2: Explain `public static void main(String[] args)` line by line.

**Answer**:
- `public` — accessible from anywhere; the JVM must be able to call it
- `static` — belongs to the class, not an instance; no object needs to be created first
- `void` — returns nothing
- `main` — the exact name the JVM looks for as the program entry point
- `String[] args` — an array of command-line arguments passed when launching the program

---

### Q3: What is the difference between `break` and `continue` in a loop?

**Answer**:
- `break` exits the loop entirely — execution jumps to the first statement after the loop.
- `continue` skips the rest of the current iteration and jumps back to the loop condition check.

```java
for (int i = 0; i < 5; i++) {
    if (i == 2) continue; // skips printing 2
    if (i == 4) break;    // stops before printing 4
    System.out.println(i); // prints 0, 1, 3
}
```

---

### Q4: What is the difference between a `for` loop and a `while` loop? When would you choose one over the other?

**Answer**: Both repeat a block of code, but they suit different situations:

| | `for` loop | `while` loop |
|---|---|---|
| Best when | Iteration count is known upfront | Stop condition depends on runtime state |
| Counter management | Built into the syntax | Manual (`i++` inside the body) |
| Readability | Compact for index-based loops | Clearer for event/flag-driven loops |

```java
// for — iterate over 10 items
for (int i = 0; i < 10; i++) { ... }

// while — keep reading until user types "quit"
String input = "";
while (!input.equals("quit")) { input = scanner.nextLine(); }
```

---

### Q5: What is the difference between `==` and `.equals()` when comparing Strings?

**Answer**: `==` checks **reference equality** — whether two variables point to the exact same object in memory. `.equals()` checks **value equality** — whether the contents of the two strings are the same.

```java
String a = new String("hello");
String b = new String("hello");
System.out.println(a == b);       // false — different objects
System.out.println(a.equals(b));  // true  — same content
```

Always use `.equals()` (or `Objects.equals()`) when comparing String values.

---

### Q6: What happens if you forget `break` in a `switch` statement?

**Answer**: Execution "falls through" to the next `case` and runs its code too, even if the value doesn't match. This is a common bug.

```java
int x = 1;
switch (x) {
    case 1: System.out.println("One");   // no break!
    case 2: System.out.println("Two");   // also runs
    case 3: System.out.println("Three"); // also runs
}
// Output: One  Two  Three
```

Add `break` after each case (or use the modern arrow-syntax `case 1 -> "One"`) to prevent fall-through.

---

### Q7: What is the default constructor, and when does Java provide one automatically?

**Answer**: A default constructor is a no-argument constructor. Java generates one automatically **only if you define no constructors at all**. The moment you write any constructor, Java stops providing the default one.

```java
class Dog {
    String name;
    // No constructor defined → Java provides Dog() automatically
}

class Cat {
    String name;
    Cat(String name) { this.name = name; } // defined one constructor
    // Java no longer provides Cat() — calling new Cat() would be a compile error
}
```

---

## 📋 Cheat Sheet

```java
// Variable declaration
int count = 0;  double price = 9.99;  String name = "Alice";  boolean active = true;

// If / Else
if (score >= 90) { grade = 'A'; }
else if (score >= 75) { grade = 'B'; }
else { grade = 'F'; }

// Switch
switch (day) {
    case 1:  dayName = "Monday";  break;
    case 7:  dayName = "Sunday";  break;
    default: dayName = "Invalid"; break;
}

// For loop
for (int i = 0; i < 10; i++) { System.out.println(i); }

// While loop
int i = 0;
while (i < 10) { System.out.println(i); i++; }

// Method declaration
public static int add(int a, int b) { return a + b; }
```
