# 09-Design-Patterns: The Gang of Four

Design Patterns are reusable solutions to common software problems.
They are not code, but **templates** for how to solve a problem.

---

## ⚡ Quick Reference

- Design patterns are **proven solutions** to recurring design problems — not copy-paste code.
- The three categories are **Creational** (how objects are made), **Structural** (how objects are composed), and **Behavioral** (how objects communicate).
- **Singleton** ensures one instance; **Factory** hides creation logic; **Builder** assembles complex objects step by step.
- **Adapter** bridges incompatible interfaces; **Observer** broadcasts state changes to many listeners.
- **Strategy** swaps algorithms at runtime — prefer it over large `if/else` chains.

---

## 🎓 Concepts & Analogies

### 1. Creational Patterns — *How objects are born*

**Focus**: Object creation mechanisms that increase flexibility and reuse.

#### Singleton Pattern
**Analogy**: The President of a country — there is exactly one at any given time. Everyone who needs to talk to "the President" gets the same person, not a copy.

In Java, a private constructor + a static `getInstance()` method guarantees only one instance ever exists.

- **Use when**: You need exactly one shared resource (config, logger, connection pool).
- **Trade-off**: Hard to unit-test because it introduces global state.

#### Factory Pattern
**Analogy**: A vending machine — you press "Cola" and get a Cola. You don't care how the machine makes it or which supplier it uses; you just get the right product.

A Factory method takes a parameter and returns the correct subtype, hiding the `new` keyword from the caller.

- **Use when**: The exact class to instantiate is determined at runtime.
- **Trade-off**: Adding a new type requires modifying the factory (violates Open/Closed if not designed carefully).

#### Builder Pattern
**Analogy**: Ordering a custom burger — you specify each topping one step at a time (`addCheese().addBacon().noOnions()`). The kitchen assembles the final burger only when you say "done".

A static inner `Builder` class mirrors the product's fields. Each setter returns `this`, enabling a fluent chain that ends with `.build()`.

- **Use when**: A class has many optional constructor parameters (avoids telescoping constructors).
- **Trade-off**: More boilerplate than a plain constructor; worth it when ≥4 optional fields exist.

---

### 2. Structural Patterns — *How objects are assembled*

**Focus**: Class and object composition to form larger structures.

#### Adapter Pattern
**Analogy**: A USB-C to USB-A dongle — your new laptop only has USB-C ports, but your old mouse has a USB-A plug. The dongle (adapter) makes them work together without modifying either device.

An Adapter class implements the new interface and internally delegates to the old class.

- **Use when**: You need to integrate a legacy or third-party class whose interface doesn't match what your code expects.
- **Trade-off**: Adds an extra layer of indirection; can obscure the original API.

---

### 3. Behavioral Patterns — *How objects talk to each other*

**Focus**: Communication and responsibility between objects.

#### Strategy Pattern
**Analogy**: A GPS navigation app — you choose "Fastest Route", "Avoid Tolls", or "Walking". The app swaps the routing algorithm at runtime without changing the rest of the app.

A Strategy interface defines the algorithm contract. Concrete strategies implement it. The context (e.g., `ShoppingCart`) holds a reference to whichever strategy is active.

- **Use when**: You have multiple algorithms for the same task and want to switch between them at runtime.
- **Trade-off**: Clients must be aware of the different strategies to choose one.

#### Observer Pattern
**Analogy**: A YouTube channel subscription — when the creator uploads a new video, all subscribers are notified automatically. The creator doesn't need to know who is subscribed; it just broadcasts.

A `Subject` maintains a list of `Observer` objects. When its state changes, it calls `notifyObservers()` and each observer reacts independently.

- **Use when**: A change in one object must trigger updates in an unknown number of other objects (event systems, UI data binding, pub/sub).
- **Trade-off**: Observers are notified in an unpredictable order; memory leaks can occur if observers are never unregistered.

---

## 📂 Code Walkthrough

| File | Pattern | Description |
|------|---------|-------------|
| [SingletonConfig.java](./01-Creational/SingletonConfig.java) | **Singleton** | Ensures only one `Configuration` object exists using lazy initialization. |
| [PrototypeDemo.java](./01-Creational/PrototypeDemo.java) | **Prototype** | Clone a `ServerConfig` prototype to create environment-specific configs cheaply. |
| [AbstractFactoryDemo.java](./01-Creational/AbstractFactoryDemo.java) | **Abstract Factory** | Light/Dark UI theme factories each produce a consistent family of `Button` and `Checkbox`. |
| [NotificationFactory.java](./02-Creational/NotificationFactory.java) | **Factory** | Creates `SMS`, `Email`, or `Push` notification objects from a string input. |
| [FactoryMethodDemo.java](./02-Creational/FactoryMethodDemo.java) | **Factory Method** | Abstract `Logistics` creator; `RoadLogistics`, `SeaLogistics`, `AirLogistics` override `createTransport()`. |
| [PaymentStrategy.java](./03-Behavioral/PaymentStrategy.java) | **Strategy** | Swaps between `CreditCard` and `PayPal` payment logic at runtime. |
| [CommandDemo.java](./03-Behavioral/CommandDemo.java) | **Command** | Text editor with `InsertCommand` and `DeleteCommand` supporting undo via a history stack. |
| [TemplateMethodDemo.java](./03-Behavioral/TemplateMethodDemo.java) | **Template Method** | `DataProcessor` defines the algorithm skeleton; `UpperCaseProcessor` and `WordCountProcessor` fill in the steps. |
| [LegacyAdapter.java](./04-Structural/LegacyAdapter.java) | **Adapter** | Wraps an `OldPrinter` to satisfy a `ModernPrinter` interface. |
| [DecoratorDemo.java](./04-Structural/DecoratorDemo.java) | **Decorator** | Coffee order system — stack `MilkDecorator`, `SugarDecorator`, `WhipDecorator` at runtime. |
| [ProxyDemo.java](./04-Structural/ProxyDemo.java) | **Proxy** | Caching proxy (lazy init + cache) and protection proxy (role-based access control). |
| [ObserverDemo.java](./05-Observer/ObserverDemo.java) | **Observer** | `StockMarket` subject notifies `MobileApp`, `EmailAlert`, and `AuditLogger` observers on price changes. |
| [EventBusDemo.java](./05-Observer/EventBusDemo.java) | **Event Bus** | Generic event bus decoupling publishers from subscribers using `Consumer<T>` handlers. |
| [BuilderDemo.java](./06-Builder/BuilderDemo.java) | **Builder** | Constructs a `Pizza` product with a fluent inner `Builder` class; demonstrates optional fields without telescoping constructors. |
| [FluentBuilderDemo.java](./06-Builder/FluentBuilderDemo.java) | **Fluent Builder** | Immutable `HttpRequest` with required/optional fields, validation in `build()`, and fluent setters. |

---

## 🙋 Interview Bank

### Q1: When is the Singleton pattern a bad choice?

**Answer**: Singletons introduce hidden global state, making unit testing difficult — you can't easily inject a mock. They also create tight coupling between classes and the single instance. In multi-threaded code, naive implementations (without `synchronized` or `volatile`) can create multiple instances. Prefer dependency injection over Singleton when testability matters.

```java
// Testability problem: hard to replace with a mock
SingletonConfig cfg = SingletonConfig.getInstance(); // tightly coupled
```

---

### Q2: What is the difference between Factory Method and Builder?

**Answer**: **Factory Method** creates an object in one step — you call the factory and get back a fully formed object. **Builder** constructs an object incrementally across multiple steps, which is useful when the object has many optional parameters.

| | Factory Method | Builder |
|---|---|---|
| Steps | One call | Multiple chained calls + `.build()` |
| Best for | Choosing *which* subtype to create | Configuring *how* a complex object is assembled |
| Example | `factory.createNotification("SMS")` | `new Pizza.Builder("L","Thin").cheese(true).build()` |

---

### Q3: Why use Strategy instead of inheritance?

**Answer**: Inheritance is static — the behavior is fixed at compile time by the parent class. Strategy is dynamic — you can swap the algorithm at runtime by passing a different object. This follows the "favor composition over inheritance" principle and avoids deep, brittle class hierarchies.

```java
// Strategy: swap behavior at runtime
cart.checkout(100, new CreditCardStrategy("Alice"));
cart.checkout(100, new PayPalStrategy("alice@example.com")); // same cart, different algorithm
```

---

### Q4: When should you use the Observer pattern, and what are its trade-offs?

**Answer**: Use Observer when a change in one object must automatically trigger updates in an unknown or variable number of other objects — for example, UI components reacting to model changes, event buses, or pub/sub systems.

**Trade-offs**:
- Observers are notified in an unpredictable order.
- If observers are never removed (`removeObserver()`), they stay in memory even when no longer needed — a common source of memory leaks.
- Debugging is harder because the notification chain is implicit.

```java
market.addObserver(mobileApp);
market.setPrice("AAPL", 182.50); // implicitly notifies all observers
```

---

### Q5: What is the difference between the Adapter and Decorator structural patterns?

**Answer**: Both wrap an existing object, but for different purposes.

- **Adapter** changes the *interface* — it makes an incompatible class look like a different interface without adding new behavior.
- **Decorator** keeps the *same interface* but adds new behavior (wraps the original call with extra logic before/after).

```java
// Adapter: OldPrinter → ModernPrinter (interface conversion)
ModernPrinter p = new PrinterAdapter(new OldPrinter());

// Decorator (conceptual): same interface, extra behavior
InputStream buffered = new BufferedInputStream(new FileInputStream("file.txt"));
```

---

### Q6: When would you choose Builder over a constructor with many parameters?

**Answer**: When a class has more than three or four optional parameters, a constructor becomes unreadable — `new Pizza("L", "Thin", true, false, true, false, null)` is error-prone because argument order is easy to mix up. Builder makes each parameter self-documenting via method names and allows any combination of optional fields without needing multiple constructor overloads.

```java
// Hard to read — what does 'true, false, true' mean?
new Pizza("Large", "Thin", true, false, true, false, null);

// Builder — self-documenting, order-independent
new Pizza.Builder("Large", "Thin").cheese(true).mushrooms(true).build();
```

---

## 📋 Cheat Sheet

```java
// Singleton — one instance, private constructor
private static Singleton instance;
private Singleton() {}
public static Singleton getInstance() {
    if (instance == null) instance = new Singleton(); return instance;
}

// Factory — hide 'new' behind a method
public Shape create(String type) {
    return switch (type) { case "circle" -> new Circle(); default -> null; };
}

// Builder — fluent construction of complex objects
new Car.Builder().color("red").doors(4).build();
// Builder.build() calls: new Car(this)  (private constructor)

// Strategy — swap algorithm at runtime
cart.checkout(100, new CreditCardStrategy("Alice"));
cart.checkout(100, new PayPalStrategy("alice@example.com"));

// Observer — broadcast state changes
subject.addObserver(obs);      // subscribe
subject.removeObserver(obs);   // unsubscribe (prevent memory leaks)
subject.notifyObservers(event);// push to all observers

// Adapter — bridge incompatible interfaces
class Adapter implements NewInterface {
    private OldClass old;
    public Adapter(OldClass o) { old = o; }
    public void newMethod() { old.oldMethod(); }
}
```
