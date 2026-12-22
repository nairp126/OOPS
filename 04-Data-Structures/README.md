# 04-Data-Structures: Storing Data Efficiently

> **Related:** [12-Collections-Framework](../12-Collections-Framework/README.md) goes further into Java's built-in lists, maps and queues.

## ⚡ Quick Reference

- **Array** — fixed-size, O(1) random access; use when size is known upfront.
- **ArrayList** — resizable array, O(1) access, O(n) insert/delete in the middle.
- **LinkedList** — doubly-linked nodes, O(1) head/tail ops, O(n) random access; also a Deque.
- **Stack / Queue** — LIFO (Stack) and FIFO (Queue); use `ArrayDeque` for both in modern Java.
- **HashMap** — key-value store, O(1) average put/get/remove; keys must be unique and non-null.

---

## 🎓 Concepts & Analogies

### 1. Arrays vs ArrayLists

**Concept**: Two ways to store ordered lists of items.

**Analogy**:
- **Array**: An **Egg Carton**. It has a fixed size (e.g., 12 slots). Once you buy it, you can't add a 13th egg. Efficient, but rigid.
- **ArrayList**: A **Shopping List**. You can start with 1 item and keep writing more lines at the bottom. It grows as you need it. Flexible, but slightly heavier to manage.

### 2. Time Complexity (Big O)

**Concept**: Measuring how "fast" code scales with input size.

**Analogy**:
- **O(1)**: Checking the first page of a book — same time regardless of book size.
- **O(n)**: Reading every page of a book — the bigger the book, the longer it takes.
- **O(log n)**: Binary search in a phone book — each step halves the remaining pages.

### 3. Strings vs StringBuilder

**Concept**: String manipulation efficiency.

**Analogy**:
- **String**: Writing in **Pen**. If you make a mistake, you rewrite the whole page on a new sheet (new object in memory).
- **StringBuilder**: Writing in **Pencil** (or on a Whiteboard). You can erase and change letters without needing new paper.

### 4. LinkedList

**Concept**: A chain of nodes where each node holds a value and a pointer to the next (and previous) node.

**Analogy**: A **Train**. Each carriage (node) is connected to the one in front and behind. Adding or removing a carriage at either end is easy — you just reattach the coupling. But to find carriage #47, you must walk through all the carriages before it.

### 5. Stack

**Concept**: A LIFO (Last-In, First-Out) collection — you can only add or remove from the top.

**Analogy**: A **Stack of Plates** in a cafeteria. You always place a clean plate on top and always take the top plate first. The plate placed last is the first one used.

### 6. Queue

**Concept**: A FIFO (First-In, First-Out) collection — items enter at the tail and leave from the head.

**Analogy**: A **Line at a Coffee Shop**. The first person to join the line is the first person served. New customers join at the back; the barista serves from the front.

### 7. HashMap

**Concept**: A key-value store that uses hashing to achieve O(1) average-case lookup.

**Analogy**: A **Dictionary**. You look up a word (key) and instantly get its definition (value). You don't read every page — you jump straight to the right section using the alphabetical index (the hash function).

---

## 📊 Visual Aid

Comparison of common data structures by use-case, time complexity, and mutability:

| Structure   | Best Use-Case                        | Access  | Insert (head/tail) | Insert (middle) | Delete  | Mutable? |
|-------------|--------------------------------------|---------|--------------------|-----------------|---------|----------|
| Array       | Fixed-size, fast indexed reads       | O(1)    | O(n)               | O(n)            | O(n)    | Values only (size fixed) |
| ArrayList   | Dynamic list, frequent random access | O(1)    | O(n) / O(1)*       | O(n)            | O(n)    | Yes |
| LinkedList  | Frequent head/tail insert or delete  | O(n)    | O(1)               | O(n)            | O(1)**  | Yes |
| HashMap     | Key-value lookup, word counts        | O(1)†   | O(1)†              | N/A             | O(1)†   | Yes |
| Stack       | Undo history, bracket matching, DFS  | O(1)    | O(1) (top only)    | N/A             | O(1)    | Yes |

\* ArrayList add-to-tail is amortized O(1); add-to-head is O(n).
\*\* LinkedList delete is O(1) once you have the node reference; finding the node is O(n).
† HashMap operations are O(1) average; O(n) worst case due to hash collisions.

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [ArrayRotation.java](./01-Arrays/ArrayRotation.java) | **Algorithms** | Rotates an array to the right using the Reversal Algorithm — O(n) time, O(1) space. |
| [DedupArray.java](./01-Arrays/DedupArray.java) | **HashSet** | Removes duplicates by dumping the array into a Set. |
| [Palindrome.java](./01-Arrays/Palindrome.java) | **String Ops** | Reverses a string using `StringBuilder` to check for palindromes. |
| [ArrayListPrime.java](./02-Lists/ArrayListPrime.java) | **ArrayList** | Dynamic list that stores numbers and checks for primes using Autoboxing. |
| [LinkedListDemo.java](./02-Lists/LinkedListDemo.java) | **LinkedList** | Demonstrates addFirst/addLast/add, removeFirst/removeLast/remove, iteration, and Deque usage. |
| [ArrayListVsLinkedList.java](./02-Lists/ArrayListVsLinkedList.java) | **List Performance** | Benchmarks ArrayList vs LinkedList for end-add, random-access, and front-insert operations. |
| [StackDemo.java](./03-Stacks/StackDemo.java) | **Stack** | Demonstrates push/pop/peek and a practical bracket-matching algorithm. |
| [BalancedParentheses.java](./03-Stacks/BalancedParentheses.java) | **Stack Application** | Classic bracket-matching using a stack. Handles `()`, `[]`, `{}` with a Map of pairs. |
| [ReverseString.java](./03-Stacks/ReverseString.java) | **Stack Reversal** | Reverses strings and checks palindromes using a stack's LIFO property. |
| [QueueDemo.java](./04-Queues/QueueDemo.java) | **Queue** | Demonstrates offer/poll/peek using LinkedList and a round-robin task scheduler. |
| [PrinterQueue.java](./04-Queues/PrinterQueue.java) | **Queue Application** | A print-job queue simulating FIFO processing with a `Printer` class. |
| [PriorityQueueDemo.java](./04-Queues/PriorityQueueDemo.java) | **PriorityQueue** | Min-heap, max-heap, and custom-priority task scheduling with `PriorityQueue`. |
| [HashMapDemo.java](./05-Maps/HashMapDemo.java) | **HashMap** | Demonstrates put/get/entrySet/remove and a word-frequency counter. |
| [TreeMapDemo.java](./05-Maps/TreeMapDemo.java) | **TreeMap** | Sorted Map with navigation methods: `firstKey`, `floorKey`, `subMap`, `headMap`. |
| [LinkedHashMapDemo.java](./05-Maps/LinkedHashMapDemo.java) | **LinkedHashMap** | Insertion-order Map and an LRU cache implemented with access-order `LinkedHashMap`. |

---

## 🙋 Interview Bank

### Q1: When should I use an Array over an ArrayList?

**Answer**: Use an Array when:
1. You know the exact size in advance (e.g., days of the week = 7).
2. You need maximum performance — no object overhead or autoboxing.
3. You work heavily with primitives (`int[]` is more memory-efficient than `ArrayList<Integer>`).

### Q2: What is the difference between ArrayList and LinkedList?

**Answer**: Both implement `List<E>`, but their internal structures differ:

| | ArrayList | LinkedList |
|---|---|---|
| Backed by | Resizable array | Doubly-linked nodes |
| Random access | O(1) | O(n) |
| Insert/delete at head | O(n) | O(1) |
| Memory | Less (no node pointers) | More (each node stores 2 pointers) |

```java
// ArrayList — fast get, slow insert at front
List<String> al = new ArrayList<>();
al.add(0, "first"); // O(n) — shifts all elements right

// LinkedList — slow get, fast insert at front
List<String> ll = new LinkedList<>();
((LinkedList<String>) ll).addFirst("first"); // O(1)
```

Use **ArrayList** for most cases. Use **LinkedList** when you frequently add/remove at the head or need a Deque.

### Q3: How does an ArrayList grow dynamically?

**Answer**: Internally it starts with capacity 10. When full, it allocates a new array ~1.5× larger and copies all elements over. This resize is O(n), but it happens rarely enough that the amortized cost of `add()` is still O(1). You can avoid resizes by passing an initial capacity: `new ArrayList<>(100)`.

### Q4: What is the difference between Stack and Queue?

**Answer**:
- **Stack** is LIFO — the last item added is the first removed. Think of a stack of plates.
- **Queue** is FIFO — the first item added is the first removed. Think of a line at a checkout.

```java
// Stack (LIFO)
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); stack.push(2); stack.push(3);
stack.pop(); // returns 3

// Queue (FIFO)
Queue<Integer> queue = new LinkedList<>();
queue.offer(1); queue.offer(2); queue.offer(3);
queue.poll(); // returns 1
```

### Q5: When would you use a HashMap instead of a List?

**Answer**: Use a HashMap when you need to look up values by a meaningful key rather than by position. For example, storing student grades by name (`grades.get("Alice")`) is O(1) with a HashMap but O(n) with a List (you'd have to scan every element). Use a List when order matters or when you need indexed access.

### Q6: What happens when two keys hash to the same bucket in a HashMap?

**Answer**: This is called a **hash collision**. Java's HashMap handles it with **separate chaining** — each bucket holds a linked list (or a balanced tree for large buckets, since Java 8). On collision, the new entry is appended to that bucket's chain. Lookup then compares keys with `equals()` to find the right entry. A good `hashCode()` implementation minimises collisions and keeps operations near O(1).

---

## 📋 Cheat Sheet

```java
// Array — fixed size
int[] a = new int[5];  int[] b = {1, 2, 3};  int len = b.length;
// ArrayList — dynamic
List<String> list = new ArrayList<>();
list.add("x"); list.add(0, "y"); list.remove("x"); list.remove(0);
String s = list.get(1); int size = list.size();
// LinkedList — doubly-linked
LinkedList<String> ll = new LinkedList<>();
ll.addFirst("h"); ll.addLast("t"); ll.removeFirst(); ll.removeLast();
String first = ll.getFirst(); String last = ll.getLast();
// Stack (LIFO) — prefer ArrayDeque over Stack class
Deque<Integer> stack = new ArrayDeque<>();
stack.push(1); int top = stack.peek(); int val = stack.pop();
// Queue (FIFO) — offer/poll return null on empty (safe)
Queue<String> q = new LinkedList<>();
q.offer("job"); String head = q.peek(); String next = q.poll();
// HashMap — O(1) avg put/get/remove
Map<String, Integer> map = new HashMap<>();
map.put("k", 1); int v = map.get("k"); map.remove("k");
int d = map.getOrDefault("x", 0); boolean has = map.containsKey("k");
for (Map.Entry<String, Integer> e : map.entrySet())
    System.out.println(e.getKey() + "=" + e.getValue());
```
