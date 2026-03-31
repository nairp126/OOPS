# Challenge: Concurrency & Performance

---

## 🟢 Beginner — The Thread Race

**Topic**: Basic Threads, `Runnable`, `join()`

### Problem Statement

Simulate a car race with 3 cars. Each car is a `Thread` that runs from 0 to 100 metres, printing its position every 10 metres and sleeping for a random duration between steps to simulate varying speed.

### Acceptance Criteria

1. Create a `Car` class that implements `Runnable`
2. Each car prints `"[CarName] is at [distance] metres"` at every 10-metre interval
3. Use `Thread.sleep()` with a random delay (50–200 ms) between each step
4. The main thread must print `"🏁 Race Over!"` only after ALL cars have finished — use `join()`
5. Output should be interleaved (not one car completing fully before the next starts)

---

## 🟡 Intermediate — Thread-Safe Counter

**Topic**: Race conditions, `synchronized`, `AtomicInteger`

### Problem Statement

You have a shared counter that 10 threads each increment 1,000 times. Without synchronization the final count is almost never 10,000. Fix it two ways: once using `synchronized`, once using `AtomicInteger`, and compare the results.

### Acceptance Criteria

1. Implement `UnsafeCounter` with a plain `int` field — demonstrate the race condition by printing the incorrect final value
2. Implement `SynchronizedCounter` using a `synchronized` method — final value must always be exactly 10,000
3. Implement `AtomicCounter` using `AtomicInteger.incrementAndGet()` — final value must always be exactly 10,000
4. Use `ExecutorService` with a fixed thread pool of 10 threads to run all three versions
5. Print the final count for each version and a one-line comment in code explaining why each result is correct or incorrect

<details>
<summary>Hint</summary>

- `count++` is NOT atomic — it compiles to read, increment, write (three steps). Two threads can interleave these steps.
- Wrap the increment in `synchronized(this) { count++; }` or declare the method `synchronized`.
- `AtomicInteger` uses CPU-level compare-and-swap (CAS) instructions — no lock needed, but still thread-safe.
- Use `executor.awaitTermination(10, TimeUnit.SECONDS)` after `shutdown()` to wait for all tasks to finish before reading the counter.

</details>

---

## 🔴 Advanced — Async Order Processing Pipeline

**Topic**: `CompletableFuture`, chaining, exception handling (builds on module 05 — Exception Handling)

### Problem Statement

Build an asynchronous order processing pipeline that simulates an e-commerce checkout flow. The pipeline must run each stage on a separate thread without blocking the main thread, handle failures gracefully, and print a summary when all orders are done.

### Acceptance Criteria

1. Define three async stages as methods returning `CompletableFuture<String>`:
   - `validateOrder(String orderId)` — simulates 100 ms validation; throws `IllegalArgumentException` for order IDs starting with `"BAD"`
   - `chargePayment(String orderId)` — simulates 200 ms payment processing
   - `sendConfirmation(String orderId)` — simulates 50 ms email dispatch
2. Chain the three stages using `thenCompose` or `thenApply`
3. Handle failures with `exceptionally()` — a failed order should print `"Order [id] failed: [reason]"` instead of crashing the pipeline
4. Process a list of 5 orders concurrently using `CompletableFuture.allOf()`
5. The main thread must print `"All orders processed."` only after all 5 futures complete
6. At least one order ID in your test list must start with `"BAD"` to exercise the error path

<details>
<summary>Hint</summary>

- Use `CompletableFuture.supplyAsync(() -> ..., executor)` to run each stage on a thread pool thread.
- Chain stages: `validateOrder(id).thenCompose(result -> chargePayment(result)).thenCompose(result -> sendConfirmation(result))`.
- `.exceptionally(ex -> "Order " + id + " failed: " + ex.getMessage())` catches any exception in the chain and returns a fallback value instead of propagating.
- `CompletableFuture.allOf(futures).join()` blocks the main thread until every future in the array is done — this is the only blocking call you need.
- Simulate delays with `Thread.sleep()` inside the `supplyAsync` lambda (remember to handle `InterruptedException`).

</details>
