# 07-Testing-And-Quality

**"If it isn't tested, it's broken."**  
This module moves beyond writing code that "just works" on your machine to writing code that is **verified**, **maintainable**, and **observable**.

> ⚠️ **Prerequisite**: These examples use libraries (**JUnit 5**, **Mockito**, **SLF4J**) that are not part of the standard JDK. You need a build tool like **Maven** (covered in Module 10) to run them. Treat these files as concepts for now.

---

## ⚡ Quick Reference

- **Unit tests** verify a single method or class in complete isolation — no databases, no network calls.
- **`@BeforeEach`** resets state before every test; **`@BeforeAll`** runs once for expensive setup (must be `static`).
- **Mocking** replaces real dependencies (DB, API) with controllable fakes so tests stay fast and deterministic.
- **`verify()`** asserts that a mock method was actually called — not just that the result was correct.
- **SLF4J** is the standard logging facade; always prefer it over `System.out.println` in production code.

---

## 🧠 Concepts & Analogies

### 1. Unit Testing (JUnit 5)

**What**: Testing small individual units of code (methods/classes) in isolation.  
**Why**: Ensures your logic is correct before you integrate it with the rest of the app.

**Analogy**: Think of a car factory. Before the whole car is assembled, each individual part — the engine, the brakes, the steering wheel — is tested on its own. A unit test is that per-part quality check. If the brake unit fails its test, you catch it before it causes a crash on the road.

**Key Annotations**:

- `@Test` — marks a method as a test case.
- `@BeforeEach` — setup code that runs before every test (e.g., create a fresh object).
- `@BeforeAll` — runs once before all tests in the class; must be `static` (e.g., start a test DB).
- `assertEquals(expected, actual)` — checks if the result matches what you expect.
- `assertThrows(ExceptionType.class, () -> ...)` — verifies that an exception is thrown.

```java
@BeforeEach
void setUp() {
    calculator = new Calculator(); // fresh instance for every test
}

@Test
void add_twoPositiveNumbers_returnsSum() {
    assertEquals(5, calculator.add(2, 3));
}
```

---

### 2. Mocking (Mockito)

**What**: Creating "fake" versions of complex dependencies (Databases, APIs, external services).  
**Why**: You want to test your Service logic, not your Database connection. Mocking lets you simulate a database without actually having one.

**Analogy**: Imagine you're a film director testing an actor's performance. You don't build a real burning building for every rehearsal — you use a cardboard prop. The actor (your service) behaves as if it's real; the prop (the mock) just needs to respond correctly on cue. Mockito is your prop department.

**Key Concepts**:

- **Types of test doubles**: Dummy, Fake, Stub, Spy, Mock — each with a different level of fidelity.
- `Mockito.mock(MyClass.class)` — creates a fake instance of any class or interface.
- `when(mock.method()).thenReturn(value)` — programs the mock to return a specific value.
- `verify(mock).method(args)` — asserts the mock was called with the expected arguments.

```java
UserRepository mockRepo = Mockito.mock(UserRepository.class);
when(mockRepo.findById(1)).thenReturn(new User(1, "Alice"));

UserService service = new UserService(mockRepo);
User result = service.getUser(1);

assertEquals("Alice", result.getName());
verify(mockRepo).findById(1); // confirm the repo was actually called
```

---

### 3. Logging (SLF4J)

**What**: Recording application events for debugging and monitoring.  
**Why `System.out` is bad**: It's slow, unconfigurable, and spams the console. Loggers let you filter messages by severity (e.g., show only `ERROR`s in production, full `DEBUG` in development).

**Analogy**: Think of a flight's black box recorder. It silently captures everything that happens during the flight. When something goes wrong, you replay the log to understand exactly what occurred and when. `System.out.println` is like shouting everything out loud — useful in the moment, useless after the fact.

**Log Levels** (lowest → highest severity):

```
DEBUG < INFO < WARN < ERROR
```

- `DEBUG` — fine-grained diagnostic info (only in dev).
- `INFO` — normal application events ("User logged in").
- `WARN` — something unexpected but recoverable ("Retry attempt 2/3").
- `ERROR` — a failure that needs attention ("Payment processing failed").

```java
private static final Logger log = LoggerFactory.getLogger(MyService.class);

log.info("Processing order {}", orderId);
log.warn("Retry attempt {} for order {}", attempt, orderId);
log.error("Failed to process order {}", orderId, exception);
```

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [CalculatorTest.java](./01-JUnit5/CalculatorTest.java) | **Assertions** | Basic unit testing logic asserting math operations using `assertEquals` and `assertThrows`. |
| [StringUtilsTest.java](./01-JUnit5/StringUtilsTest.java) | **Parameterized Tests** | `@ParameterizedTest` with `@CsvSource` and `@NullAndEmptySource`. `assertAll` for grouped assertions. |
| [ExceptionTest.java](./01-JUnit5/ExceptionTest.java) | **Exception Testing** | `assertThrows`, `assertDoesNotThrow`, `@Timeout`, and `assumeTrue` for conditional test skipping. |
| [UserServiceTest.java](./02-Mockito/UserServiceTest.java) | **Mocking** | Testing a Service by mocking its Database dependency with Mockito; uses `when().thenReturn()` and `verify()`. |
| [EmailServiceTest.java](./02-Mockito/EmailServiceTest.java) | **ArgumentCaptor & Spy** | `verify()`, `ArgumentCaptor` to inspect call arguments, and `spy()` for partial mocking. |
| [AppLogger.java](./03-Logging/AppLogger.java) | **Logging** | Using a professional SLF4J logger instead of print statements; demonstrates all four log levels. |
| [LoggingConfig.java](./03-Logging/LoggingConfig.java) | **MDC & Best Practices** | MDC for request correlation, parameterized log messages, and conditional `isDebugEnabled()` checks. |

---

## 🙋 Interview Bank

### Q1: What is the difference between `@BeforeAll` and `@BeforeEach`?

**Answer**:

- `@BeforeEach` runs before **every single test method** — good for resetting mutable state (e.g., creating a fresh object instance).
- `@BeforeAll` runs **once** before all tests in the class — good for expensive one-time setup like starting an embedded database. It must be `static`.

```java
@BeforeAll
static void initDatabase() {
    db = EmbeddedDatabase.start(); // runs once
}

@BeforeEach
void resetState() {
    service = new UserService(db); // runs before each test
}
```

---

### Q2: What is the difference between a Mock and a Stub?

**Answer**: Both are test doubles, but they serve different purposes:

- A **Stub** provides canned answers to calls — it just returns pre-programmed data. You don't care whether it was called.
- A **Mock** goes further: it also **verifies behavior** — you assert that specific methods were called with specific arguments.

In Mockito, `when().thenReturn()` sets up stub behavior, and `verify()` turns it into a mock assertion.

```java
// Stub behavior — just return a value
when(repo.findById(1)).thenReturn(new User("Alice"));

// Mock assertion — verify the interaction happened
verify(repo, times(1)).findById(1);
```

---

### Q3: Why do we mock the Database in unit tests?

**Answer**: Unit tests must be **fast** and **isolated**. A real database is slow, requires setup, and might have different data every time. Mocking guarantees consistent, instant results and keeps the test focused on the service logic — not the infrastructure.

---

### Q4: What is the risk of excessive Mocking?

**Answer**: If you mock everything, you might be testing your *mocks* rather than your *code*. You still need **Integration Tests** to verify the real parts work together. Over-mocking can give you a false sense of confidence — all unit tests pass, but the app breaks when real components interact.

---

### Q5: What are the SLF4J log levels and when should you use each?

**Answer**:

| Level | When to use |
|-------|-------------|
| `DEBUG` | Detailed diagnostic info — only in development |
| `INFO` | Normal lifecycle events ("Server started on port 8080") |
| `WARN` | Unexpected but recoverable situations ("Config missing, using default") |
| `ERROR` | Failures that need immediate attention ("DB connection lost") |

```java
log.debug("Entering method with param: {}", param);
log.info("User {} logged in", username);
log.warn("Disk usage at {}%", usage);
log.error("Unhandled exception in payment service", ex);
```

---

### Q6: What is test isolation and why does it matter?

**Answer**: Test isolation means each test runs independently — it doesn't depend on the order of execution or the state left by another test. Without isolation, a passing test can cause a later test to fail, making bugs hard to track down. Use `@BeforeEach` to reset state and avoid shared mutable fields between tests.

---

## 📋 Cheat Sheet

```java
// ── JUnit 5 ──────────────────────────────────────────────
@Test void myTest() { /* test logic */ }

@BeforeEach void setUp() { obj = new MyClass(); }  // before every test

@BeforeAll static void init() { }  // once; must be static

assertEquals(expected, actual);
assertThrows(IllegalArgumentException.class, () -> obj.method(bad));
assertNotNull(result);

// ── Mockito ───────────────────────────────────────────────
MyRepo mock = Mockito.mock(MyRepo.class);
when(mock.find(1)).thenReturn(new Entity("data"));
when(mock.find(-1)).thenThrow(new RuntimeException("not found"));

verify(mock).find(1);                  // called exactly once
verify(mock, times(2)).find(anyInt()); // called twice
verify(mock, never()).delete(any());   // never called

// ── SLF4J Logging ─────────────────────────────────────────
private static final Logger log = LoggerFactory.getLogger(MyClass.class);

log.debug("Value: {}", value);
log.info("Started processing order {}", orderId);
log.warn("Retry {}/{}", attempt, maxRetries);
log.error("Failed to connect", exception);
```
