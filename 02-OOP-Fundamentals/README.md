# 02-OOP-Fundamentals: The 4 Pillars of OOP

Welcome to the **OOP Fundamentals** module! This is the heart of Java. Here we move beyond simple scripts to creating robust, scalable software architectures using Object-Oriented Programming (OOP).

---

## ⚡ Quick Reference

- OOP organises code around **objects** (data + behaviour) rather than procedures
- **Encapsulation** hides internal state behind `private` fields and `public` getters/setters
- **Inheritance** lets a child class reuse and extend a parent class using `extends`
- **Polymorphism** allows one interface to represent many types — override methods with `@Override`
- **Abstraction** hides complexity via `abstract` classes and `interface` contracts

---

## 🎓 Concepts & Analogies

### 1. Encapsulation

**Concept**: Bundling data (variables) and methods (functions) together and restricting direct access to some of an object's components.

**Analogy**:
- A **Capsule**: You can't see the medicine powder inside directly; you just swallow the capsule.
- **Car Dashboard**: You use the steering wheel and pedals (public interface), but you don't mess with the engine pistons directly (private state).
- **ATM Machine**: You interact through a screen and keypad (public methods like `deposit()`, `withdraw()`), but the cash vault and transaction logic are locked away (private fields).

### 2. Inheritance

**Concept**: A mechanism where a new class inherits properties and behavior from an existing class.

**Analogy**:
- **Biological Inheritance**: You inherit traits (eye color, height) from your parents, but you also have your own unique traits.
- `Vehicle` (Parent) → `Car`, `Truck`, `Bike` (Children). They all "drive", but they are different.
- **Company Hierarchy**: A `Manager` is an `Employee` — they share salary and name fields, but a `Manager` adds a `teamSize` field and overrides `getBonus()`.

### 3. Polymorphism

**Concept**: "Many Forms". It allows unrelated objects to be treated as the same type, or the same method to behave differently.

**Analogy**:
- **"Speak" Command**: If you tell a Dog to "Speak", it barks. If you tell a Cat to "Speak", it meows. The command is the same, the behavior is different.
- **Payment Terminal**: A payment terminal calls `pay()` on whatever card you tap — credit, debit, or gift card. Each card type handles `pay()` differently, but the terminal doesn't care which type it is.

### 4. Abstraction

**Concept**: Hiding complex implementation details and showing only the essential features of the object.

**Analogy**:
- **Light Switch**: You flip the switch, light goes on. You don't need to understand the electrical wiring behind the wall to use it.
- **TV Remote**: You press "Volume Up" — you don't know (or care) whether the TV uses infrared or Bluetooth internally. The remote exposes a simple interface; the complexity is hidden.

---

### 5. SOLID Principles

Five habits that keep classes easy to change.

**Analogy**: A well-organised kitchen. Each tool has one job, you can add a new appliance without rewiring the house, and any standard plug fits any socket.

| Letter | Principle | In one line |
|---|---|---|
| S | Single Responsibility | A class should have one reason to change |
| O | Open/Closed | Add behaviour with new code, not by editing working code |
| L | Liskov Substitution | A subtype must work wherever its parent is expected |
| I | Interface Segregation | Prefer several small interfaces to one large one |
| D | Dependency Inversion | Depend on interfaces, and pass implementations in |

### 6. Enums

A type with a fixed set of named values, such as days or subscription plans.

**Analogy**: A traffic light. It can only be red, amber or green, and nothing else is allowed.

Enums can have fields, constructors and methods. Use `EnumSet` and `EnumMap` to collect them.

---

### Visual Aid — OOP Pillars Class Diagram

```mermaid
classDiagram
    class Encapsulation {
        -privateField
        +getField()
        +setField()
    }
    class Inheritance {
        +extends ParentClass
        +super()
    }
    class Polymorphism {
        +@Override method()
        +instanceOf check
    }
    class Abstraction {
        <<abstract>>
        +abstract method()
        +interface contract
    }
    Encapsulation --> Inheritance : enables reuse
    Inheritance --> Polymorphism : enables overriding
    Polymorphism --> Abstraction : enables contracts
```

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [Employee.java](./01-Classes/Employee.java) | **Encapsulation** | Uses `private` fields and `public` getters. Shows `static` vs instance variables. |
| [EmployeeDemo.java](./01-Classes/EmployeeDemo.java) | **Objects** | How to instantiate objects using different constructors (`new Employee()`). |
| [Course.java](./01-Classes/Course.java) | **Classes** | Models a university course with fields, constructor, and a formatted display method. |
| [PlayerHierarchy.java](./02-Inheritance/PlayerHierarchy.java) | **Inheritance** | `CricketPlayer` extends `Player`. Reuses code for name/age/position. |
| [SchoolSystem.java](./02-Inheritance/SchoolSystem.java) | **Inheritance** | `SchoolStudent` and `SchoolTeacher` both extend `SchoolPerson`, sharing common fields. |
| [VehicleHierarchy.java](./02-Inheritance/VehicleHierarchy.java) | **Multi-level Inheritance** | Three-level chain: `Vehicle` → `Car` → `ElectricCar`. Demonstrates `super`, `@Override`, and `instanceof` pattern matching. |
| [Logger.java](./03-Encapsulation/Logger.java) | **Final Class** | A class that cannot be extended, effectively sealing its design. |
| [LoggerDemo.java](./03-Encapsulation/LoggerDemo.java) | **Encapsulation** | Demonstrates using the `Logger` class and its encapsulated log-level control. |
| [ShapeAbstraction.java](./04-Abstraction/ShapeAbstraction.java) | **Abstraction** | `Shape` is abstract; you can't have just a "Shape", it must be a specific *kind* (Circle/Rectangle). |
| [AnimalAbstraction.java](./04-Abstraction/AnimalAbstraction.java) | **Abstract Classes** | `Animal` abstract class with `sound()` and `move()` abstract methods. Template method pattern. |
| [BankSystem.java](./05-Interfaces/BankSystem.java) | **Interfaces** | Defines a contract (`Bank`) that any Account (`deposit`, `withdraw`) must obey. |
| [PaymentSystem.java](./05-Interfaces/PaymentSystem.java) | **Multiple Interfaces** | `CreditCard` implements `Payable`, `Refundable`, and `Loggable`. Shows default methods. |
| [ComparableDemo.java](./05-Interfaces/ComparableDemo.java) | **Comparable** | Implements `Comparable<Product>` to enable natural ordering with `Arrays.sort()`. |
| [EmployeePolymorphism.java](./06-Polymorphism/EmployeePolymorphism.java) | **Polymorphism** | Treats `Manager` and `Developer` as generic `PolyEmployee`s. |
| [ShapePolymorphism.java](./06-Polymorphism/ShapePolymorphism.java) | **Runtime Polymorphism** | `Circle`, `Rectangle`, `Triangle` stored as `Shape[]`. Dynamic dispatch calls the correct `area()`. |
| [InterfacePolymorphism.java](./06-Polymorphism/InterfacePolymorphism.java) | **Interface Polymorphism** | `Circle` and `Square` implement `Drawable` and `Resizable`. Unrelated classes unified by contracts. |
| [SingleResponsibilityOpenClosed.java](./07-SOLID/SingleResponsibilityOpenClosed.java) | **SOLID: S and O** | Splits totalling from printing, and adds discounts without editing `Checkout`. |
| [LiskovSubstitution.java](./07-SOLID/LiskovSubstitution.java) | **SOLID: L** | Models flying as a separate capability, so no bird has to throw an exception. |
| [InterfaceSegregationDependencyInversion.java](./07-SOLID/InterfaceSegregationDependencyInversion.java) | **SOLID: I and D** | Injects a small `Sender` interface and swaps in a test double. |
| [EnumBasics.java](./08-Enums/EnumBasics.java) | **Enums** | `values()`, `valueOf()` and exhaustive `switch`. |
| [EnumWithBehaviour.java](./08-Enums/EnumWithBehaviour.java) | **Enum behaviour** | Constants with fields, a constructor and methods. |
| [EnumCollections.java](./08-Enums/EnumCollections.java) | **EnumSet and EnumMap** | Collections built for enum keys. |

---

## 🙋 Interview Bank

### Q1: What is the difference between an Abstract Class and an Interface?

**Answer**:

- **Abstract Class**: Partial abstraction. Can have concrete methods and instance variables. Use when classes share a common identity (e.g., `Dog` is an `Animal`).
- **Interface**: Total abstraction (usually). Can only have constants and abstract methods (prior to Java 8). Use when unrelated classes share a capability (e.g., `Dog` and `Airplane` both implement `Movable`).

```java
abstract class Animal {
    String name;                        // shared state
    abstract void speak();              // subclass must implement
    void breathe() { /* concrete */ }   // shared behaviour
}

interface Movable {
    void move();  // contract — any class can implement this
}
```

---

### Q2: What is "Polymorphism" in one sentence?

**Answer**: Polymorphism is the ability of a single interface to support entities of multiple types (e.g., treating a `Circle` and `Square` both as `Shape`).

```java
Shape s1 = new Circle(5);
Shape s2 = new Rectangle(4, 6);
s1.area();  // calls Circle's area()
s2.area();  // calls Rectangle's area()
```

---

### Q3: Why is Encapsulation important?

**Answer**: It protects the internal state of an object. By hiding fields (making them `private`), you force external code to use methods (getters/setters), allowing you to validate data or change internal logic without breaking the rest of the app.

```java
class BankAccount {
    private double balance;  // hidden — can't be set directly
    public void deposit(double amount) {
        if (amount > 0) balance += amount;  // validation enforced here
    }
    public double getBalance() { return balance; }
}
```

---

### Q4: What is the difference between method overloading and method overriding?

**Answer**:

| | Overloading | Overriding |
|---|---|---|
| Where | Same class | Subclass vs parent class |
| Resolved at | Compile time | Runtime |
| Signature | Different parameters | Same signature |
| Keyword | None needed | `@Override` |

```java
// Overloading — same name, different params (compile-time)
int add(int a, int b) { return a + b; }
double add(double a, double b) { return a + b; }

// Overriding — same signature, different class (runtime)
class Dog extends Animal {
    @Override
    void speak() { System.out.println("Woof"); }
}
```

---

### Q5: When would you use `extends` vs `implements`?

**Answer**: Use `extends` when a class inherits from another class (single inheritance — one parent only). Use `implements` when a class fulfils an interface contract (a class can implement multiple interfaces).

```java
class Manager extends Employee { ... }          // is-a Employee
class Robot implements Movable, Chargeable { }  // can do both
```

A key rule: Java does not allow multiple class inheritance (`extends` only one class), but a class can `implement` as many interfaces as needed.

---

### Q6: What does `super` do, and when do you need it?

**Answer**: `super` refers to the parent class. You use it to call the parent constructor (`super(args)`) or a parent method that the child has overridden (`super.methodName()`).

```java
class Employee {
    String name;
    Employee(String name) { this.name = name; }
    String getRole() { return "Employee"; }
}

class Manager extends Employee {
    int teamSize;
    Manager(String name, int teamSize) {
        super(name);          // calls Employee(String)
        this.teamSize = teamSize;
    }
    @Override
    String getRole() {
        return super.getRole() + " / Manager";  // reuses parent logic
    }
}
```

---

## 📋 Cheat Sheet

```java
// Class declaration
public class Animal { }

// Constructor
public Animal(String name) { this.name = name; }

// Inheritance
public class Dog extends Animal {
    Dog(String name) { super(name); }
}

// Interface
public interface Movable { void move(); }

// Implements
public class Car implements Movable {
    @Override
    public void move() { System.out.println("Driving"); }
}

// Abstract class
public abstract class Shape {
    abstract double area();          // must be implemented by subclass
    void describe() { System.out.println("I am a shape"); }
}

// @Override
public class Circle extends Shape {
    double radius;
    Circle(double r) { this.radius = r; }
    @Override
    double area() { return Math.PI * radius * radius; }
}
```
