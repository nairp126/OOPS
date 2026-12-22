# 12-Collections-Framework: Pick the Right Container

> **Start here first:** [04-Data-Structures](../04-Data-Structures/README.md) covers how these structures work.

The Java Collections Framework gives you a toolkit of ready-made data structures. Knowing which one to reach for — and why — is one of the most practical skills you can have as a Java developer.

---

## ⚡ Quick Reference

- The Collections hierarchy roots at `Collection` (for single elements) and `Map` (for key-value pairs) — they are separate trees.
- `ArrayList` gives O(1) random access; `LinkedList` gives O(1) head/tail insertion — choose based on your dominant operation.
- `HashSet` is fastest for membership tests; `TreeSet` keeps elements sorted; `LinkedHashSet` preserves insertion order.
- `HashMap` is the default map; `TreeMap` sorts by key; `LinkedHashMap` preserves insertion order.
- `ArrayDeque` is the preferred `Queue`/`Deque` implementation — faster than `LinkedList` for most queue operations.

---

## 🎓 Concepts & Analogies

### 1. The Collections Hierarchy

**Analogy:** Think of the Collections Framework as a **hardware store's storage aisle**. At the top is a generic "container" concept. As you walk down the aisle you find more specific containers: shelves (Lists — ordered, indexed), bins (Sets — no duplicates), and labelled drawers (Maps — key-value). Each shelf style (ArrayList vs LinkedList) is a different physical design optimised for a different job.

```mermaid
graph TD
    Iterable["«interface»\nIterable&lt;E&gt;"]
    Collection["«interface»\nCollection&lt;E&gt;"]
    List["«interface»\nList&lt;E&gt;"]
    Set["«interface»\nSet&lt;E&gt;"]
    Queue["«interface»\nQueue&lt;E&gt;"]
    Deque["«interface»\nDeque&lt;E&gt;"]
    SortedSet["«interface»\nSortedSet&lt;E&gt;"]
    Map["«interface»\nMap&lt;K,V&gt;"]
    SortedMap["«interface»\nSortedMap&lt;K,V&gt;"]

    ArrayList["ArrayList"]
    LinkedList["LinkedList"]
    HashSet["HashSet"]
    LinkedHashSet["LinkedHashSet"]
    TreeSet["TreeSet"]
    ArrayDeque["ArrayDeque"]
    HashMap["HashMap"]
    LinkedHashMap["LinkedHashMap"]
    TreeMap["TreeMap"]

    Iterable --> Collection
    Collection --> List
    Collection --> Set
    Collection --> Queue
    Queue --> Deque
    Set --> SortedSet

    List --> ArrayList
    List --> LinkedList
    Deque --> LinkedList
    Deque --> ArrayDeque
    Set --> HashSet
    HashSet --> LinkedHashSet
    SortedSet --> TreeSet

    Map --> SortedMap
    Map --> HashMap
    HashMap --> LinkedHashMap
    SortedMap --> TreeMap
```

---

### 2. List Implementations — ArrayList vs LinkedList

**Analogy:** An `ArrayList` is like a **numbered row of lockers** — you can jump straight to locker 42 in one step, but inserting a new locker in the middle means renumbering everything after it. A `LinkedList` is like a **chain of paper clips** — inserting or removing a clip anywhere is easy (just re-link neighbours), but finding clip 42 means counting from the start.

| Operation | ArrayList | LinkedList |
|---|---|---|
| Random access `get(i)` | O(1) | O(n) |
| Add at end | O(1) amortised | O(1) |
| Add/remove at middle | O(n) | O(1) with iterator |
| Memory overhead | Low | Higher (node pointers) |

Use `ArrayList` by default. Reach for `LinkedList` only when you frequently insert/remove at both ends (queue/deque behaviour).

---

### 3. Set Implementations — HashSet, TreeSet, LinkedHashSet

**Analogy:** A `HashSet` is a **bouncer with a guest list** — checking membership is instant (hash lookup), but the list has no particular order. A `TreeSet` is a **sorted filing cabinet** — everything is alphabetised, so range queries are easy but each insert costs a comparison. A `LinkedHashSet` is a **bouncer who also keeps a sign-in log** — no duplicates, but you can replay who arrived in what order.

| Implementation | Order | `contains` | `add` | Use when |
|---|---|---|---|---|
| `HashSet` | None | O(1) avg | O(1) avg | Fast membership test |
| `TreeSet` | Sorted (natural/Comparator) | O(log n) | O(log n) | Sorted iteration, range views |
| `LinkedHashSet` | Insertion order | O(1) avg | O(1) avg | Dedup while preserving order |

---

### 4. Map Implementations — HashMap, TreeMap, LinkedHashMap

**Analogy:** A `HashMap` is a **dictionary** — look up any word instantly by its hash, but the words are in no particular order. A `TreeMap` is an **encyclopaedia** — entries are alphabetised so you can ask "give me all entries between 'cat' and 'dog'". A `LinkedHashMap` is a **recently-used list** — it remembers the order you added (or accessed) entries, making it perfect for LRU caches.

| Implementation | Key Order | `get`/`put` | Use when |
|---|---|---|---|
| `HashMap` | None | O(1) avg | General-purpose key-value store |
| `TreeMap` | Sorted by key | O(log n) | Sorted keys, `subMap`/`headMap`/`tailMap` |
| `LinkedHashMap` | Insertion (or access) order | O(1) avg | Predictable iteration, LRU cache |

---

### 5. Queue and Deque Implementations

**Analogy:** A `Queue` is a **checkout line** — first in, first out. A `Deque` (double-ended queue) is a **deck of cards** — you can add or remove from either end. `ArrayDeque` is backed by a resizable array and is the go-to choice; `LinkedList` also implements `Deque` but carries extra memory overhead per node.

```java
Deque<String> deque = new ArrayDeque<>();
deque.addFirst("front");   // push to front
deque.addLast("back");     // enqueue at back
deque.peekFirst();         // inspect front without removing
deque.pollLast();          // remove from back
```

Key `Queue` methods: `offer()` (add), `poll()` (remove head), `peek()` (inspect head).  
Key `Deque` extras: `offerFirst()`, `offerLast()`, `pollFirst()`, `pollLast()`.

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [ListComparison.java](./01-Lists/ListComparison.java) | **ArrayList vs LinkedList** | Demonstrates creation, indexed access, mid-list insertion, and iteration for both List implementations, with timing comparisons. |
| [ListOperations.java](./01-Lists/ListOperations.java) | **List Operations** | `add`, `remove`, `sort`, `binarySearch`, `subList`, and immutable `List.of()`. |
| [CopyOnWriteDemo.java](./01-Lists/CopyOnWriteDemo.java) | **Thread-Safe List** | `CopyOnWriteArrayList` — safe iteration while another thread modifies the list. |
| [SetComparison.java](./02-Sets/SetComparison.java) | **HashSet / TreeSet / LinkedHashSet** | Shows duplicate rejection, ordering behaviour, and membership testing across all three Set implementations. |
| [SetOperations.java](./02-Sets/SetOperations.java) | **Set Math Operations** | Union (`addAll`), intersection (`retainAll`), difference (`removeAll`), and symmetric difference. |
| [EnumSetDemo.java](./02-Sets/EnumSetDemo.java) | **EnumSet** | Bit-vector backed Set for enums — `range`, `allOf`, `complementOf`, and permission flags. |
| [MapOperations.java](./03-Maps/MapOperations.java) | **HashMap / TreeMap / LinkedHashMap** | Covers the four core Map operations — insertion (`put`), lookup (`get`), iteration (`entrySet`), and removal (`remove`) — across all three Map implementations. |
| [ConcurrentMapDemo.java](./03-Maps/ConcurrentMapDemo.java) | **ConcurrentHashMap** | Thread-safe Map with `computeIfAbsent`, `merge`, `compute`, and atomic operations. |
| [QueueDequeDemo.java](./04-Queues/QueueDequeDemo.java) | **Queue and Deque** | Demonstrates FIFO queue behaviour with `ArrayDeque`, stack (LIFO) behaviour using Deque methods, and priority ordering with `PriorityQueue`. |
| [BlockingQueueDemo.java](./04-Queues/BlockingQueueDemo.java) | **BlockingQueue** | Producer-consumer pattern with `ArrayBlockingQueue` — `put()` blocks when full, `take()` blocks when empty. |
| [DequeStackDemo.java](./04-Queues/DequeStackDemo.java) | **Deque as Stack/Queue** | `ArrayDeque` used as both a LIFO stack and FIFO queue; palindrome check using double-ended operations. |

---

## 🙋 Interview Bank

### Q1: What is the difference between ArrayList and LinkedList?

**Answer:** Both implement `List`, but their internal structures differ. `ArrayList` uses a dynamic array — random access is O(1) but mid-list insertion/deletion is O(n) because elements must shift. `LinkedList` uses a doubly-linked list — insertion/deletion at a known position is O(1) but random access is O(n) because you must traverse from the head.

```java
List<Integer> arrayList  = new ArrayList<>();   // fast get(i)
List<Integer> linkedList = new LinkedList<>();   // fast add/remove at ends

arrayList.add(10);
arrayList.get(0);   // O(1)

linkedList.addFirst(10);  // O(1) — unique to LinkedList/Deque
linkedList.get(0);        // O(n) — must traverse
```

Choose `ArrayList` by default; use `LinkedList` only when you need frequent head/tail operations.

---

### Q2: What is the difference between HashSet, TreeSet, and LinkedHashSet?

**Answer:** All three implement `Set` (no duplicates), but they differ in ordering and performance. `HashSet` stores elements in hash-table buckets — O(1) average for add/contains but no guaranteed order. `TreeSet` stores elements in a red-black tree — O(log n) operations but elements are always sorted. `LinkedHashSet` extends `HashSet` with a linked list — O(1) average operations and insertion order is preserved.

```java
Set<String> hash   = new HashSet<>(List.of("banana", "apple", "cherry"));
Set<String> tree   = new TreeSet<>(hash);         // prints: apple, banana, cherry
Set<String> linked = new LinkedHashSet<>(List.of("banana", "apple", "cherry")); // insertion order
```

---

### Q3: When would you use a TreeMap over a HashMap?

**Answer:** Use `TreeMap` when you need keys in sorted order or need range-query methods like `subMap()`, `headMap()`, or `tailMap()`. Use `HashMap` when you only need fast key lookup and don't care about order — it's O(1) average vs `TreeMap`'s O(log n).

```java
TreeMap<String, Integer> scores = new TreeMap<>();
scores.put("Alice", 90);
scores.put("Charlie", 85);
scores.put("Bob", 92);

// Keys are sorted: Alice, Bob, Charlie
scores.headMap("C").forEach((k, v) -> System.out.println(k + ": " + v));
// prints Alice: 90, Bob: 92
```

---

### Q4: What is the difference between `HashMap` and `Hashtable`?

**Answer:** Both are hash-based key-value stores, but `Hashtable` is a legacy class (Java 1.0) that is synchronised on every method — making it thread-safe but slow. `HashMap` is unsynchronised and allows one `null` key and multiple `null` values; `Hashtable` allows neither. For thread-safe maps today, prefer `ConcurrentHashMap` over `Hashtable`.

```java
Map<String, String> map = new HashMap<>();
map.put(null, "value");   // allowed in HashMap
map.put("key", null);     // allowed in HashMap

// Thread-safe modern alternative:
Map<String, String> concurrent = new ConcurrentHashMap<>();
```

---

### Q5: What is the difference between `Queue` and `Deque`, and when would you use each?

**Answer:** `Queue` is a single-ended FIFO structure — elements enter at the tail and leave at the head. `Deque` (double-ended queue) extends `Queue` and allows insertion and removal at both ends, making it usable as both a queue and a stack. Use `Queue` for simple task scheduling; use `Deque` when you need stack behaviour or sliding-window algorithms.

```java
Queue<String> queue = new ArrayDeque<>();
queue.offer("first");
queue.offer("second");
queue.poll();   // returns "first" — FIFO

Deque<String> stack = new ArrayDeque<>();
stack.push("first");
stack.push("second");
stack.pop();    // returns "second" — LIFO
```

---

### Q6: How does `PriorityQueue` differ from a regular `Queue`?

**Answer:** A regular `Queue` (like `ArrayDeque`) is FIFO — elements are processed in arrival order. `PriorityQueue` orders elements by their natural ordering (or a supplied `Comparator`) — `poll()` always returns the smallest (or highest-priority) element regardless of insertion order.

```java
PriorityQueue<Integer> pq = new PriorityQueue<>();
pq.offer(30);
pq.offer(10);
pq.offer(20);

pq.poll(); // 10 — smallest first, not insertion order
pq.poll(); // 20
pq.poll(); // 30
```

---

### Q7: Compare `Iterator` and the enhanced for-loop — when does the difference matter?

**Answer:** The enhanced for-loop is syntactic sugar over `Iterator` — they compile to the same bytecode. The difference matters when you need to **remove elements during iteration**: the enhanced for-loop will throw `ConcurrentModificationException` if you call `list.remove()` inside it, but `Iterator.remove()` is safe because it removes through the iterator itself.

```java
List<String> names = new ArrayList<>(List.of("Alice", "Bob", "Charlie"));

// Safe removal during iteration:
Iterator<String> it = names.iterator();
while (it.hasNext()) {
    if (it.next().startsWith("B")) {
        it.remove();   // safe — removes via iterator
    }
}
```

---

## 📋 Cheat Sheet

```java
// ── List ──────────────────────────────────────────────────────────────
List<String> al = new ArrayList<>();          // fast random access O(1)
List<String> ll = new LinkedList<>();         // fast head/tail insert O(1)
al.add("x"); al.get(0); al.remove(0);        // add / get / remove by index
Collections.sort(al);                         // sort in-place

// ── Set ───────────────────────────────────────────────────────────────
Set<String> hs = new HashSet<>();             // O(1) avg, no order
Set<String> ts = new TreeSet<>();             // O(log n), sorted
Set<String> ls = new LinkedHashSet<>();       // O(1) avg, insertion order
hs.add("a"); hs.contains("a"); hs.remove("a");

// ── Map ───────────────────────────────────────────────────────────────
Map<String, Integer> hm = new HashMap<>();    // O(1) avg, no order
Map<String, Integer> tm = new TreeMap<>();    // O(log n), sorted keys
Map<String, Integer> lm = new LinkedHashMap<>(); // O(1) avg, insertion order
hm.put("k", 1);                              // insert
hm.get("k");                                 // lookup → 1
hm.getOrDefault("missing", 0);              // safe lookup
hm.remove("k");                              // removal
hm.forEach((k, v) -> System.out.println(k + "=" + v)); // iterate

// ── Queue / Deque ─────────────────────────────────────────────────────
Queue<String>  q  = new ArrayDeque<>();       // FIFO
Deque<String>  dq = new ArrayDeque<>();       // double-ended
q.offer("x"); q.peek(); q.poll();            // enqueue / inspect / dequeue
dq.offerFirst("front"); dq.offerLast("back");
dq.pollFirst(); dq.pollLast();
PriorityQueue<Integer> pq = new PriorityQueue<>(); // min-heap by default
```
