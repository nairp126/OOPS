# 05-Exception-Handling: Handling Errors Gracefully

Welcome to the **Exception Handling** module! In the real world, things go wrong. Files go missing, servers go down, and users input text when you asked for numbers. Exception handling is how we prevent our application from crashing when these things happen.

---

## ⚡ Quick Reference

- Wrap risky code in a `try` block; handle failures in `catch`; clean up in `finally`
- **Checked exceptions** (e.g., `IOException`) must be handled at compile time — Java won't let you ignore them
- **Unchecked exceptions** (e.g., `NullPointerException`) are runtime bugs — you can catch them but shouldn't need to if your logic is correct
- Create custom exceptions by extending `Exception` (checked) or `RuntimeException` (unchecked)
- Never swallow exceptions with an empty `catch` block — always log or rethrow

---

## 🎓 Concepts & Analogies

### 1. What is an Exception?

**Concept**: An event that disrupts the normal flow of the program. When Java encounters an error it cannot handle inline, it creates an `Exception` object and "throws" it up the call stack until something catches it.

**Analogy**: Think of driving to work as your program's normal flow. An exception is a **flat tire** — an unexpected event that interrupts the journey.
- If you **ignore it** (no `catch` block), the car crashes — the program terminates with a stack trace.
- If you **handle it** (change the tire), you recover gracefully and continue the journey.
- The **`finally` block** is putting the jack and tools back in the trunk — cleanup that happens whether you had a flat or not.

---

### 2. Try – Catch – Finally

**Concept**: The three keywords that form Java's exception-handling structure.

**Analogy**: Imagine a surgeon performing an operation:
- **`try`** — the surgeon attempts the procedure (the risky code).
- **`catch`** — if something goes wrong mid-surgery, the team has a contingency plan (the recovery code).
- **`finally`** — regardless of outcome, the operating room is cleaned and instruments are sterilised (the cleanup code).

```java
try {
    int result = 10 / denominator;   // risky: might throw ArithmeticException
    System.out.println("Result: " + result);
} catch (ArithmeticException e) {
    System.out.println("Cannot divide by zero: " + e.getMessage());
} finally {
    System.out.println("Operation complete.");  // always runs
}
```

**Visual Aid — Exception Flow:**

```
  [try block]
       |
  Exception?
  /         \
Yes           No
 |             |
[catch block]  |
       \       /
     [finally block]
           |
     [program continues]
```

---

### 3. Checked vs Unchecked Exceptions

**Concept**: Java divides exceptions into two categories based on when they are detected.

**Analogy**:
- **Checked** exceptions are like a **car's check-engine light** — the car (compiler) refuses to start until you acknowledge the problem. You must either handle it (`try-catch`) or declare it (`throws`).
- **Unchecked** exceptions are like a **deer suddenly crossing the road** — you can't predict them at compile time; they happen at runtime due to logic bugs.

| | Checked | Unchecked |
|---|---|---|
| Detected at | Compile time | Runtime |
| Must handle? | Yes (`try-catch` or `throws`) | No (optional) |
| Extends | `Exception` | `RuntimeException` |
| Examples | `IOException`, `SQLException` | `NullPointerException`, `ArithmeticException` |

---

### 4. Custom Exceptions

**Concept**: You can create your own exception classes to represent domain-specific errors, making your code more readable and your error messages more meaningful.

**Analogy**: A bank's ATM doesn't just say "Error" — it says "Insufficient Funds" or "Daily Limit Exceeded". Custom exceptions are your application's **domain-specific error vocabulary**.

```java
// Checked custom exception — caller must handle it
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);  // pass message to Exception's constructor
    }
}

// Usage: throw it when the rule is violated
public void withdraw(double amount) throws InsufficientFundsException {
    if (amount > balance) {
        throw new InsufficientFundsException("Balance: $" + balance + ", Requested: $" + amount);
    }
    balance -= amount;
}
```

---

### 5. Multi-Catch and Exception Pitfalls

**Concept**: Java 7+ allows catching multiple exception types in a single `catch` block using `|`. A common pitfall is "swallowing" exceptions — catching them and doing nothing.

**Analogy**: Multi-catch is like a **first-aid kit** that handles both cuts and burns with the same bandage. Exception swallowing is like a **smoke detector with dead batteries** — the alarm never sounds, so you never know there's a fire.

```java
// Multi-catch — handle two exception types the same way
try {
    int[] arr = new int[5];
    arr[10] = Integer.parseInt("abc");
} catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
    System.out.println("Input error: " + e.getMessage());
}

// ❌ BAD — swallowing the exception hides bugs
catch (Exception e) { }

// ✅ GOOD — always log or rethrow
catch (Exception e) { System.err.println("Unexpected error: " + e.getMessage()); }
```

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [BasicExample.java](./BasicExample.java) | **Try-Catch-Finally** | Handles `ArithmeticException` (divide by zero) and `NumberFormatException` (bad input) in a division calculator. Demonstrates multi-catch and the `finally` cleanup block. |
| [RealWorldExample.java](./RealWorldExample.java) | **Custom Exceptions & `throws`** | A banking demo that defines `InsufficientFundsException extends Exception`. Shows how to `throw` a checked exception and how callers must `catch` it. |
| [Pitfall.java](./Pitfall.java) | **Exception Swallowing** | Demonstrates the "silent killer" anti-pattern — an empty `catch` block that hides a `NullPointerException`, leaving the program in an invalid state. |

---

## 🙋 Interview Bank

### Q1: What is the difference between `Checked` and `Unchecked` exceptions?

**Answer**: Checked exceptions (e.g., `IOException`) are verified at **compile time** — the compiler forces you to handle them with `try-catch` or declare them with `throws`. They represent recoverable external conditions (file missing, network down). Unchecked exceptions (e.g., `NullPointerException`, `RuntimeException`) occur at **runtime** and usually indicate programming bugs. You are not required to catch them.

```java
// Checked — compiler error if you don't handle it
public void readFile(String path) throws IOException {
    BufferedReader br = new BufferedReader(new FileReader(path));
}

// Unchecked — no compile-time requirement
String s = null;
s.length();  // throws NullPointerException at runtime
```

---

### Q2: What is the difference between `throw` and `throws`?

**Answer**: `throw` is a statement that **creates and fires** an exception instance at a specific point in code. `throws` is a method signature keyword that **declares** which checked exceptions a method may propagate to its caller.

```java
// 'throws' in the signature — warns callers to handle it
public void withdraw(double amount) throws InsufficientFundsException {
    if (amount > balance) {
        throw new InsufficientFundsException("Not enough funds");  // 'throw' fires it
    }
}
```

Think of `throws` as the warning label on a product, and `throw` as actually triggering the alarm.

---

### Q3: What happens if a `return` statement is inside the `try` block — does `finally` still run?

**Answer**: Yes. The `finally` block **always executes**, even if the `try` block contains a `return` statement. Java executes `finally` right before the method actually returns.

```java
public static String test() {
    try {
        return "from try";
    } finally {
        System.out.println("finally runs!");  // this prints before the method returns
    }
}
// Output: "finally runs!"  then returns "from try"
```

The only exception is `System.exit()` — that terminates the JVM immediately, bypassing `finally`.

---

### Q4: Can we catch `Error`? Should we?

**Answer**: Technically yes, but you **should not**. `Error` (e.g., `OutOfMemoryError`, `StackOverflowError`) represents a serious JVM-level failure that the application cannot meaningfully recover from. Catching it may mask the root cause and leave the application in an undefined state. The correct response is usually to let the JVM terminate and fix the underlying cause.

```java
// ❌ Don't do this
try { recursiveMethod(); }
catch (StackOverflowError e) { System.out.println("Caught it!"); }  // bad idea

// ✅ Fix the root cause instead (e.g., add a base case to the recursion)
```

---

### Q5: What is multi-catch syntax and when should you use it?

**Answer**: Introduced in Java 7, multi-catch lets you handle multiple exception types in a single `catch` block using the `|` operator. Use it when two or more exception types require identical handling logic — it avoids duplicating the catch body.

```java
try {
    process(input);
} catch (IOException | SQLException e) {
    // same recovery for both — log and return a default
    logger.error("Data error: " + e.getMessage());
    return Collections.emptyList();
}
```

Note: the exception variable `e` is implicitly `final` in a multi-catch block — you cannot reassign it.

---

### Q6: What is the difference between `Exception` and `RuntimeException`? Which should a custom exception extend?

**Answer**: `RuntimeException` is a subclass of `Exception`. Extending `Exception` creates a **checked** exception (callers must handle it). Extending `RuntimeException` creates an **unchecked** exception (callers can ignore it).

| | `extends Exception` | `extends RuntimeException` |
|---|---|---|
| Type | Checked | Unchecked |
| Caller must handle? | Yes | No |
| Best for | Expected, recoverable errors (e.g., `InsufficientFundsException`) | Programming contract violations (e.g., `IllegalArgumentException`) |

Choose checked when the caller can realistically recover; choose unchecked when the error indicates a bug that should be fixed, not caught.

---

## 📋 Cheat Sheet

```java
// Try-Catch-Finally
try {
    int result = 10 / divisor;
} catch (ArithmeticException e) {
    System.out.println("Error: " + e.getMessage());
} finally {
    System.out.println("Always runs");
}

// Multi-catch (Java 7+)
catch (IOException | SQLException e) { log(e); }

// Custom checked exception
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String msg) { super(msg); }
}

// Declare with throws, fire with throw
public void withdraw(double amt) throws InsufficientFundsException {
    if (amt > balance) throw new InsufficientFundsException("Low balance");
}

// Try-with-resources (auto-closes)
try (BufferedReader br = new BufferedReader(new FileReader("f.txt"))) {
    String line = br.readLine();
}
```
