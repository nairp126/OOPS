# Challenge: Data Structures

---

## 🟢 Beginner — Playlist Manager

**Topic**: ArrayList

### Problem Statement

Build a simple playlist manager for a music app. Users should be able to add songs, remove songs, and view the current playlist. Prevent duplicate entries.

### Acceptance Criteria

1. Store song names in an `ArrayList<String>`.
2. Adding a song that already exists should print an error message and not add it again.
3. Removing a song that doesn't exist should print a "not found" message.
4. Printing the playlist should display each song on its own line with its position number (1-based).
5. The playlist must support at least 100 songs without crashing.

---

## 🟡 Intermediate — Undo/Redo System

**Topic**: Stack

### Problem Statement

Implement a simple text editor that supports undo and redo operations. Each "action" is a string representing a text change (e.g., `"typed: Hello"`, `"deleted: World"`). When the user undoes an action, it moves to the redo stack. When they redo, it moves back.

### Acceptance Criteria

1. `doAction(String action)` — adds the action to the undo stack and clears the redo stack.
2. `undo()` — moves the top of the undo stack to the redo stack; prints the undone action.
3. `redo()` — moves the top of the redo stack back to the undo stack; prints the redone action.
4. Calling `undo()` or `redo()` on an empty stack should print "Nothing to undo/redo."
5. After performing a new action, the redo stack must be cleared.

<details><summary>Hint</summary>

Use two `Deque<String>` instances (or `Stack<String>`) — one for undo history and one for redo history.

```
undoStack: [action1, action2, action3]  ← top is action3
redoStack: []

After undo():
undoStack: [action1, action2]
redoStack: [action3]

After doAction("action4"):
undoStack: [action1, action2, action4]
redoStack: []  ← cleared!
```

`Deque<String> undoStack = new ArrayDeque<>();` is the modern, preferred approach over `Stack`.

</details>

---

## 🔴 Advanced — Student Grade Book

**Topic**: HashMap + OOP (from Module 02) + Exception Handling (from Module 05)

### Problem Statement

Build a grade book application that stores student records. Each student has a name and a list of scores. The system must calculate averages, find the top student, and handle invalid input gracefully.

This challenge combines:
- **HashMap** (Module 04) for O(1) student lookup by name
- **OOP classes** (Module 02) — create a `Student` class with encapsulated fields
- **Exception handling** (Module 05) — throw a custom `StudentNotFoundException` when a student is not found

### Acceptance Criteria

1. Create a `Student` class with a `name` field and an `ArrayList<Integer>` of scores. Include a method `getAverage()` that returns the average score as a `double`.
2. Create a `GradeBook` class backed by a `HashMap<String, Student>`.
3. `addStudent(String name)` — adds a new student; throws `IllegalArgumentException` if the name already exists.
4. `addScore(String name, int score)` — adds a score to the student; throws a custom `StudentNotFoundException` if the student doesn't exist.
5. `getAverage(String name)` — returns the student's average score.
6. `getTopStudent()` — iterates the HashMap using `entrySet()` and returns the name of the student with the highest average.
7. All invalid operations (unknown student, negative score) must throw appropriate exceptions — do not use `System.exit()`.

<details><summary>Hint</summary>

**Structure your classes like this:**

```java
// Custom exception (Module 05 concept)
class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String name) {
        super("Student not found: " + name);
    }
}

// OOP class (Module 02 concept)
class Student {
    private String name;
    private ArrayList<Integer> scores = new ArrayList<>();

    public void addScore(int score) { scores.add(score); }

    public double getAverage() {
        if (scores.isEmpty()) return 0.0;
        int sum = 0;
        for (int s : scores) sum += s;
        return (double) sum / scores.size();
    }
}

// HashMap-backed grade book (Module 04 concept)
class GradeBook {
    private HashMap<String, Student> book = new HashMap<>();

    public void addScore(String name, int score) {
        if (!book.containsKey(name)) throw new StudentNotFoundException(name);
        book.get(name).addScore(score);
    }

    public String getTopStudent() {
        String top = null;
        double best = -1;
        for (Map.Entry<String, Student> entry : book.entrySet()) {
            if (entry.getValue().getAverage() > best) {
                best = entry.getValue().getAverage();
                top  = entry.getKey();
            }
        }
        return top;
    }
}
```

</details>
