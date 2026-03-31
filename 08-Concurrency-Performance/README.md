# 08-Concurrency-Performance

Welcome to the world of **Parallelism**.
Modern computers have multiple CPU cores (e.g., 8-cores, 16-threads). If you write single-threaded Java, you are ignoring 90% of your computer's power.

This module covers the evolution from basic Threads to the cutting-edge Virtual Threads in Java 21.

---

## ⚡ Quick Reference

- A **Thread** is an independent path of execution; Java gives you two ways to create one: extend `Thread` or implement `Runnable`
- **ExecutorService** manages a pool of reusable threads so you don't pay the cost of creating a new OS thread per task
- **`synchronized`** and **`volatile`** are the two primary tools for making shared state thread-safe
- **CompletableFuture** lets you chain async operations without blocking the calling thread
- **Virtual Threads** (Java 21) are JVM-managed, ultra-lightweight threads — you can create millions of them

---

## 🎓 Concepts & Analogies

### 1. Threads — The Old Way

**Concept**: A separate path of execution inside the same JVM process.

**Analogy**: Think of a restaurant kitchen. The head chef (main thread) can assign prep work to sous-chefs (worker threads). Each sous-chef chops vegetables independently while the head chef plates the main dish. They share the same kitchen (heap memory) but work in parallel.

**Limitation**: Each OS thread consumes ~1 MB of stack memory. Spawning 10,000 threads would exhaust RAM.

**Thread Lifecycle**:

```mermaid
sequenceDiagram
    participant M as Main Thread
    participant T as Worker Thread
    M->>T: new Thread() [NEW]
    M->>T: thread.start() [RUNNABLE]
    T->>T: Running on CPU
    T->>T: Thread.sleep() / wait() [BLOCKED/WAITING]
    T->>T: Lock released / timeout [RUNNABLE]
    T->>M: run() returns [TERMINATED]
```

---

### 2. Executors — The Professional Way

**Concept**: Reuse a fixed pool of threads instead of creating new ones per task.

**Analogy**: A call centre with 10 agents (thread pool). When 100 calls come in, callers queue up. As soon as an agent finishes one call, they immediately take the next. You never hire 100 agents — you reuse 10 efficiently.

**Benefit**: Prevents system crash from too many threads; controls resource usage.

---

### 3. Thread Safety — `synchronized` and `volatile`

**Concept**: When multiple threads read and write shared data, results become unpredictable without coordination.

**Analogy**: Two bank tellers (threads) updating the same account balance (shared variable) at the same time. Without a lock (`synchronized`), both could read `$100`, each add `$50`, and both write `$150` — losing one deposit. A `synchronized` block is like a single-entry vault door: only one teller enters at a time.

**`volatile`**: Guarantees that a variable's value is always read from main memory, not a CPU cache. Use it for simple flags (e.g., `volatile boolean running = true`) where you need visibility but not atomicity.

---

### 4. CompletableFuture — The Async Way

**Concept**: Define a chain of actions to run when a result is ready, without blocking.

**Analogy**: Ordering food online. You place the order (start async task), then go about your day. When the food arrives (future completes), the doorbell rings (callback fires). You never stood at the door waiting.

**Example flow**: User clicks "Order" → (async) charge card → (async) send email → (async) update UI. Main thread never freezes.

---

### 5. Virtual Threads — The Future (Java 21)

**Concept**: Threads managed by the JVM scheduler, not the OS kernel.

**Analogy**: Traditional OS threads are like renting a dedicated taxi for every passenger — expensive and limited. Virtual threads are like a ride-share fleet: the JVM dispatches thousands of lightweight "rides" over a small pool of real OS threads, multiplexing them automatically.

**Benefit**: You can spin up 1,000,000 virtual threads on a standard laptop. Writing high-scale servers (like Netflix/Amazon) becomes as simple as writing single-threaded code.

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [ThreadLifecycle.java](./01-Threads/ThreadLifecycle.java) | **Basic Threads** | Extending `Thread` vs implementing `Runnable`; `start()` vs `run()` |
| [SynchronizedDemo.java](./01-Threads/SynchronizedDemo.java) | **Thread Safety** | Race condition demo, `synchronized` method fix, and `volatile` flag for stopping a thread. |
| [RunnableVsCallable.java](./01-Threads/RunnableVsCallable.java) | **Runnable vs Callable** | `Runnable` (no return), `Callable` (returns `Future`), `isDone()`, and `cancel()`. |
| [ThreadPoolDemo.java](./02-Executors/ThreadPoolDemo.java) | **Executors** | `FixedThreadPool` managing 5 tasks across 2 reusable threads |
| [ScheduledExecutorDemo.java](./02-Executors/ScheduledExecutorDemo.java) | **Scheduled Tasks** | `schedule()` for one-shot delay, `scheduleAtFixedRate()` and `scheduleWithFixedDelay()`. |
| [ForkJoinDemo.java](./02-Executors/ForkJoinDemo.java) | **ForkJoinPool** | Divide-and-conquer parallel sum using `RecursiveTask` and work-stealing. |
| [CompletableFutureDemo.java](./03-Async/CompletableFutureDemo.java) | **Async / CompletableFuture** | Chaining `thenApply` / `thenAccept` without blocking the main thread |
| [ReactiveDemo.java](./03-Async/ReactiveDemo.java) | **CF Composition** | `thenCompose`, `thenCombine`, `exceptionally`, and `allOf` for parallel async tasks. |
| [AsyncPipelineDemo.java](./03-Async/AsyncPipelineDemo.java) | **Async Pipeline** | Multi-stage async pipeline: fetch → validate → discount → log using `thenApply`. |
| [HighScaleServer.java](./04-VirtualThreads/HighScaleServer.java) | **Virtual Threads** | Launching 10,000 virtual threads with `Thread.ofVirtual()` |
| [VirtualThreadDemo.java](./04-VirtualThreads/VirtualThreadDemo.java) | **Virtual vs Platform** | Benchmarks platform thread pool vs virtual-thread-per-task executor for I/O-bound tasks. |
| [StructuredConcurrencyDemo.java](./04-VirtualThreads/StructuredConcurrencyDemo.java) | **Structured Concurrency** | `ShutdownOnFailure` and `ShutdownOnSuccess` scopes for safe multi-task coordination. |

---

## 🙋 Interview Bank

### Q1: What is a race condition and how do you prevent it?

**Answer**: A race condition occurs when two or more threads access shared mutable state concurrently and the final result depends on the order of execution. Prevent it by:
- Using `synchronized` blocks/methods to allow only one thread at a time
- Using `java.util.concurrent.atomic` classes (e.g., `AtomicInteger`) for lock-free atomicity
- Using higher-level constructs like `ReentrantLock` or `ConcurrentHashMap`

```java
private int count = 0;
public synchronized void increment() { count++; } // only one thread at a time
```

---

### Q2: What is the difference between `Runnable` and `Callable`?

**Answer**: This is a comparison of two functional interfaces used to define tasks for threads/executors.

| | `Runnable` | `Callable<V>` |
|---|---|---|
| Return type | `void` | Generic `V` |
| Checked exceptions | Cannot throw | Can throw |
| Used with | `Thread`, `ExecutorService` | `ExecutorService.submit()` → `Future<V>` |

```java
Callable<Integer> task = () -> { return 42; };
Future<Integer> result = executor.submit(task);
System.out.println(result.get()); // blocks until done
```

---

### Q3: What does `volatile` do and when should you use it?

**Answer**: `volatile` tells the JVM to always read/write a variable directly from/to main memory, bypassing CPU cache. Use it when:
- One thread writes a flag and other threads read it
- You need visibility but NOT atomicity (e.g., `count++` is NOT safe with just `volatile`)

```java
private volatile boolean running = true;
// Thread A sets running = false; Thread B sees the change immediately
```

---

### Q4: What is a deadlock and how do you avoid it?

**Answer**: A deadlock occurs when Thread A holds Lock 1 and waits for Lock 2, while Thread B holds Lock 2 and waits for Lock 1 — neither can proceed.

Avoidance strategies:
- Always acquire locks in the same order across all threads
- Use `tryLock()` with a timeout instead of blocking indefinitely
- Prefer higher-level concurrency utilities (`ConcurrentHashMap`, `BlockingQueue`) over manual locking

---

### Q5: What is the difference between `synchronized` and `ReentrantLock`?

**Answer**: Both provide mutual exclusion, but `ReentrantLock` offers more control.

| Feature | `synchronized` | `ReentrantLock` |
|---|---|---|
| Syntax | Built-in keyword | Explicit `lock()` / `unlock()` |
| Try-lock | Not supported | `tryLock(timeout)` supported |
| Fairness | Not guaranteed | Can set fair ordering |
| Interruptible | No | `lockInterruptibly()` |

Use `synchronized` for simple cases; `ReentrantLock` when you need timeout, fairness, or interruptibility.

---

### Q6: What are Virtual Threads and how do they differ from platform threads?

**Answer**: Virtual threads (Java 21, Project Loom) are lightweight threads managed by the JVM rather than the OS.

- **Platform threads**: 1-to-1 mapping with OS threads; ~1 MB stack; limited to thousands
- **Virtual threads**: Many-to-few mapping onto carrier threads; ~few KB; can create millions

```java
// Virtual thread — as simple as platform thread creation
Thread vt = Thread.ofVirtual().start(() -> System.out.println("Virtual!"));
```

Virtual threads shine for I/O-bound workloads (web servers, DB calls) where threads spend most time waiting.

---

## 📋 Cheat Sheet

```java
// --- Thread creation ---
Thread t1 = new Thread(() -> System.out.println("Lambda Runnable"));
t1.start();                          // start() spawns new thread; run() does NOT

// --- Thread coordination ---
t1.join();                           // main waits for t1 to finish
Thread.sleep(500);                   // pause current thread (throws InterruptedException)

// --- Synchronized ---
synchronized (lockObject) { /* critical section */ }
public synchronized void method() { /* only one thread at a time */ }

// --- Volatile ---
private volatile boolean flag = true; // visible across threads immediately

// --- ExecutorService ---
ExecutorService pool = Executors.newFixedThreadPool(4);
pool.submit(() -> doWork());
pool.shutdown();                     // stop accepting new tasks

// --- Callable + Future ---
Future<Integer> f = pool.submit(() -> 42);
int result = f.get();                // blocks until result ready

// --- Virtual Threads (Java 21) ---
Thread.ofVirtual().start(() -> handleRequest());
ExecutorService vPool = Executors.newVirtualThreadPerTaskExecutor();
```
