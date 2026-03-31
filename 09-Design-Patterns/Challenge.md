# Challenge: Design Patterns

---

## 🟢 Beginner — The Coffee Factory

**Topic**: Factory Pattern

### Problem Statement

You are building the ordering system for a café that serves three types of coffee: **Espresso**, **Latte**, and **Cappuccino**. Scattering `new Latte()` and `new Espresso()` calls throughout the codebase is messy and hard to maintain.

Implement a `CoffeeFactory` class that accepts a `String` type and returns the correct `Coffee` object.

### Acceptance Criteria

1. Define a `Coffee` interface with a `void brew()` method.
2. Implement `Espresso`, `Latte`, and `Cappuccino` as concrete classes that implement `Coffee`.
3. Implement `CoffeeFactory` with a `Coffee makeCoffee(String type)` method.
4. The `main` method must **not** use `new Latte()` or `new Espresso()` directly — only the factory creates objects.
5. If an unknown type is requested (e.g., `"Tea"`), the factory must handle it gracefully (throw an `IllegalArgumentException` or return `null`).

---

## 🟡 Intermediate — The Notification Observer

**Topic**: Observer Pattern

### Problem Statement

Build a simple event notification system. A `NewsAgency` publishes breaking news headlines. Multiple subscribers — a `MobileApp` and a `WebDashboard` — must be notified automatically whenever a new headline is published.

### Acceptance Criteria

1. Define an `Observer` interface with an `void onHeadline(String headline)` method.
2. Define a `Subject` interface with `addObserver`, `removeObserver`, and `notifyObservers` methods.
3. Implement `NewsAgency` as the concrete `Subject`; it stores a list of observers and calls `notifyObservers` when `publishHeadline(String)` is called.
4. Implement `MobileApp` and `WebDashboard` as two concrete `Observer` classes that print the headline in different formats.
5. Demonstrate subscribing both observers, publishing two headlines, then unsubscribing one observer and publishing a third headline (only the remaining observer should receive it).

<details>
<summary>Hint</summary>

Keep the observer list as an `ArrayList<Observer>` inside `NewsAgency`. The `publishHeadline` method should update an internal `latestHeadline` field and then call `notifyObservers`. Each observer's `onHeadline` method receives the headline string directly — no need for the observer to query the subject.

</details>

---

## 🔴 Advanced — The Configurable HTTP Request Builder

**Topic**: Builder Pattern + concepts from 02-OOP-Fundamentals (interfaces) and 05-Exception-Handling (validation)

### Problem Statement

Design a `HttpRequest` class that models an outgoing HTTP request. It has two **required** fields (`url` and `method`) and several **optional** fields (`headers`, `body`, `timeoutMs`, `followRedirects`). Using a constructor for all combinations is unworkable.

Implement a `HttpRequest.Builder` with a fluent API and add validation in the `build()` method.

### Acceptance Criteria

1. `HttpRequest` must be **immutable** — all fields are `final` and there are no setters; the only way to create one is via `HttpRequest.Builder`.
2. `Builder` constructor accepts the two required fields (`String url`, `String method`).
3. `Builder` provides fluent setters for each optional field, each returning `this`.
4. `build()` must validate that `url` is non-null and non-empty and that `method` is one of `GET`, `POST`, `PUT`, `DELETE`; throw an `IllegalArgumentException` with a descriptive message if validation fails.
5. Demonstrate building at least two different `HttpRequest` objects — one minimal (required fields only) and one fully configured — and print their `toString()` representations.
6. Demonstrate that passing an invalid `method` triggers the exception.

<details>
<summary>Hint</summary>

Make `HttpRequest`'s constructor `private` and accept a `Builder` parameter: `private HttpRequest(Builder b)`. Inside the constructor, copy all fields from the builder. For validation, call a private `validate()` method at the start of `build()` before calling `new HttpRequest(this)`. Use `List.of("GET","POST","PUT","DELETE").contains(method.toUpperCase())` to check the method. For `toString()`, use a formatted string that only includes optional fields when they are non-null.

</details>
