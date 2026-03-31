# Challenge: Java Collections Framework

---

## 🟢 Beginner

**Problem:** Build a simple to-do list manager using an `ArrayList<String>`. Your program must:

1. Add at least five tasks to the list (e.g., "Buy groceries", "Read a book", etc.).
2. Print all tasks with their 1-based index (e.g., `1. Buy groceries`).
3. Mark a task as done by removing it from the list by index.
4. Print the updated list after the removal.
5. Check whether a specific task string is still in the list using `contains()`.

**Acceptance Criteria:**
- An `ArrayList<String>` is used to store the tasks.
- Tasks are added with `add()`, removed with `remove(int index)`, and checked with `contains()`.
- The list is printed before and after the removal so the change is visible.
- The program compiles and runs with `javac`/`java` (Java 17+).

---

## 🟡 Intermediate

**Problem:** You are given a log file simulation — a `List<String>` of usernames where some users appear multiple times (representing repeated login events). Your task is to deduplicate the list while preserving the original insertion order, then produce a second version that is sorted alphabetically.

1. Start with a `List<String>` containing at least 10 usernames with deliberate duplicates.
2. Use a `LinkedHashSet` to deduplicate while preserving insertion order.
3. Use a `TreeSet` to produce a sorted, deduplicated version.
4. Print both results and the count of duplicates removed.
5. Verify that `contains()` on the `LinkedHashSet` correctly identifies a known duplicate.

**Acceptance Criteria:**
- A `LinkedHashSet` is used for order-preserving deduplication.
- A `TreeSet` is used for sorted deduplication.
- The number of duplicates removed is calculated and printed (`original size - deduplicated size`).
- `contains()` is called on the `LinkedHashSet` to confirm membership.
- The program compiles and runs cleanly with Java 17+.

<details><summary>Hint</summary>

Pass your `List` directly to the `LinkedHashSet` constructor — it accepts any `Collection`:

```java
List<String> logins = List.of("alice", "bob", "alice", "carol", "bob", "dave");
Set<String> ordered = new LinkedHashSet<>(logins);   // preserves first-seen order
Set<String> sorted  = new TreeSet<>(logins);         // alphabetical, no duplicates
int duplicates = logins.size() - ordered.size();
```

The duplicate count is simply the difference in sizes between the original list and the deduplicated set.

</details>

---

## 🔴 Advanced

**Problem:** You are designing the storage layer for a simple in-memory cache system. You must choose the correct collection type for each of the following three scenarios, implement each one, and justify your choice with an inline comment in the code.

**Scenario A — Inventory lookup:** A product catalogue with 1 million entries where the dominant operation is looking up a product by its SKU (string key). Insertions happen rarely.

**Scenario B — Leaderboard:** A live game leaderboard where players are always displayed in descending score order. New scores are inserted frequently and the top-10 must be retrieved efficiently.

**Scenario C — Audit log:** A record of user actions where the order of events must be preserved exactly as they occurred, and duplicate event IDs must be silently rejected.

For each scenario:
1. Choose the most appropriate `java.util` collection type.
2. Implement a small demo (add 5+ entries, perform the dominant operation, print results).
3. Add an inline comment on the collection declaration line justifying your choice.

The Advanced tier requires combining knowledge from this module with the time-complexity analysis concepts introduced in module **04-Data-Structures**.

**Acceptance Criteria:**
- Three separate collection variables are declared, one per scenario.
- Each declaration has an inline comment explaining why that collection was chosen.
- Scenario A uses a `Map` implementation with O(1) average lookup.
- Scenario B uses a sorted collection that maintains order automatically.
- Scenario C uses a `Set` implementation that preserves insertion order.
- Each scenario performs its dominant operation and prints the result.
- The program compiles and runs cleanly with Java 17+.

<details><summary>Hint</summary>

Think about the dominant operation for each scenario:

- **Scenario A** — fast key lookup → `HashMap<String, Product>` gives O(1) average `get()`. A `TreeMap` would be O(log n) — unnecessary overhead when you don't need sorted keys.
- **Scenario B** — always-sorted, frequent inserts → `TreeMap<Integer, String>` (score → player) or a `TreeSet` with a custom `Comparator`. For descending order use `new TreeMap<>(Comparator.reverseOrder())`.
- **Scenario C** — insertion order + no duplicates → `LinkedHashSet<String>`. A `HashSet` would lose order; a `List` would allow duplicates.

```java
// Scenario A — O(1) avg lookup by SKU; order irrelevant
Map<String, String> catalogue = new HashMap<>();

// Scenario B — always sorted by score descending; frequent inserts
TreeMap<Integer, String> leaderboard = new TreeMap<>(Comparator.reverseOrder());

// Scenario C — insertion order preserved; duplicate event IDs rejected
Set<String> auditLog = new LinkedHashSet<>();
```

</details>
