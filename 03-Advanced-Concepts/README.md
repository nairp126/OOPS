# 03-Advanced-Concepts: Building Real Systems

Welcome to the **Advanced Concepts** module! Now that you know Objects, how do you organize them, save them, and make them interactive?

---

## ⚡ Quick Reference

- **Packages** group related classes into namespaces — use `package com.myapp;` at the top of a file and `import` to use classes from other packages
- **File I/O** reads and writes data to disk — always use `try-with-resources` so streams close automatically even if an exception occurs
- **Serialization** converts a live Java object into bytes for storage or transmission — implement `Serializable` and use `ObjectOutputStream`/`ObjectInputStream`
- **Swing GUI** builds desktop windows from components (`JFrame`, `JButton`, `JTextArea`) wired together with event listeners (`ActionListener`)
- Access modifiers (`public`, `private`, `protected`, `package-private`) control visibility across packages — the narrower the scope, the safer the design

---

## 🎓 Concepts & Analogies

### 1. Packages & Access Modifiers

**Concept**: Grouping related classes into namespaces (packages) and controlling who can see what (access modifiers).

**Analogy**:
- **Package**: Think of a package like a department in a company. The `com.bank.accounts` package is the Accounts Department — all account-related classes live there. The `com.bank.security` package is the Security Department. Staff in one department don't wander into another without permission.
- **`public`**: A public park — anyone can enter.
- **`private`**: Your personal diary — only the class that owns it can read it.
- **`protected`**: A family home — the class and its subclasses (family members) have access.
- **package-private** (no modifier): The office break room — only colleagues in the same package can use it.

```java
package com.bank.accounts;          // declares this class's "department"

public class Account {              // visible everywhere
    private double balance;         // only Account can touch this
    protected String owner;         // Account and subclasses can access
    int branchCode;                 // only classes in com.bank.accounts
}
```

---

### 2. File I/O & Exception Handling

**Concept**: Reading from and writing to files on disk, and handling errors (like "File Not Found") gracefully.

**Analogy**:
- **Try-Catch**: Like wearing a seatbelt. You drive (try), but if you crash (exception), the seatbelt (catch) saves you from flying through the windscreen.
- **Try-With-Resources**: An automatic door closer. You walk in (open the file), do your work, and the door closes itself (stream is closed) when you leave — even if you trip on the way out (exception thrown).
- **FileWriter vs BufferedWriter**: Writing one letter at a time vs filling a whole envelope before posting. `BufferedWriter` batches writes for efficiency.

```java
// Try-with-resources — stream closes automatically
try (BufferedWriter writer = new BufferedWriter(new FileWriter("log.txt"))) {
    writer.write("Hello, file!");
} catch (IOException e) {
    System.err.println("Could not write: " + e.getMessage());
}
```

---

### 3. Serialization

**Concept**: Converting a live Java object into a stream of bytes so it can be saved to disk or sent over a network, then reconstructed later.

**Analogy**: **Freeze-Drying**.
- **Serialize**: You take a fresh strawberry (Object in memory), freeze-dry it into a compact packet (byte stream) to ship it or store it on a shelf.
- **Deserialize**: You add water (read the byte stream) and get the original strawberry back (Object in memory).
- The `serialVersionUID` field is like a version number on the packet — if the recipe changes (class changes), old packets may no longer be compatible.

```java
// Serialize
try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("person.ser"))) {
    oos.writeObject(new Person("Alice", 30));
}

// Deserialize
try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("person.ser"))) {
    Person p = (Person) ois.readObject();
}
```

---

### 4. Swing GUI (Graphical User Interface)

**Concept**: Building desktop windows from reusable components wired together with event listeners.

**Analogy**: Building a **cockpit dashboard**. You place gauges (`JLabel`), buttons (`JButton`), and dials (`JTextField`) on a panel (`JPanel`). When the pilot presses a button (`ActionEvent`), the co-pilot (your `ActionListener`) responds. The layout manager (`BorderLayout`, `GridLayout`) is the blueprint that decides where each instrument sits.

```java
JFrame frame = new JFrame("My App");
JButton btn = new JButton("Click Me");
btn.addActionListener(e -> System.out.println("Button clicked!"));
frame.add(btn);
frame.setSize(300, 200);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.setVisible(true);
```

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [PackageDemo.java](./01-Packages/PackageDemo.java) | **Access Modifiers** | Attempts to access `public` vs `private` methods from another package, demonstrating compile-time visibility rules. |
| [PackageStructureDemo.java](./01-Packages/PackageStructureDemo.java) | **Access Levels** | Demonstrates all four access levels (`public`, `protected`, package-private, `private`) in one class. |
| [ImportDemo.java](./01-Packages/ImportDemo.java) | **Import Statements** | Specific imports, wildcard imports, and static imports (`import static java.lang.Math.PI`). |
| [p/A.java](./01-Packages/p/A.java) | **Package Declaration** | Declares a class inside package `p` with a mix of access modifiers to illustrate cross-package visibility. |
| [FileReadTypes.java](./02-FileIO/FileReadTypes.java) | **Try-With-Resources** | Safe reading of files using the `try(Scanner...)` syntax — the scanner closes automatically on exit or exception. |
| [FileWriteTypes.java](./02-FileIO/FileWriteTypes.java) | **File Writing** | Four ways to write files: `FileWriter`, `BufferedWriter`, `Files.writeString`, and `Files.write` with a list. |
| [FilePathDemo.java](./02-FileIO/FilePathDemo.java) | **java.nio.file.Path** | `Path`, `Files.exists`, `Files.createTempFile`, `Files.readString` — the modern NIO.2 file API. |
| [PersonSave.java](./03-Serialization/PersonSave.java) | **Serialization** | Implements `Serializable` to save a `Person` object to `person.ser` and read it back, demonstrating the full serialize/deserialize cycle. |
| [SerializationDemo.java](./03-Serialization/SerializationDemo.java) | **Object Serialization** | Serializes a `List<Student>` to a `.ser` file. Shows `transient` fields and `serialVersionUID`. |
| [JsonLikeDemo.java](./03-Serialization/JsonLikeDemo.java) | **CSV Serialization** | Manual CSV-based serialization as an alternative to Java's binary format. |
| [CalculatorApp.java](./04-GUI-Swing/CalculatorApp.java) | **Swing Layouts** | A full calculator using `GridLayout` and an inner `ButtonClickListener` class for event handling. |
| [SimpleLogin.java](./04-GUI-Swing/SimpleLogin.java) | **Swing Security** | A login form showing why `JPasswordField` returns a `char[]` instead of a `String` — prevents passwords lingering in the String Pool. |
| [TextEditorApp.java](./04-GUI-Swing/TextEditorApp.java) | **Swing Components** | A minimal text editor with `JTextArea`, `JScrollPane`, `JMenuBar`, and a live character-count status bar. |

---

## 🙋 Interview Bank

### Q1: What is the difference between `final`, `finally`, and `finalize`?

**Answer**:

| Keyword | Category | Purpose |
|---|---|---|
| `final` | Modifier | Variable = constant; method = cannot override; class = cannot extend |
| `finally` | Block | Runs after try/catch regardless of outcome — used for cleanup |
| `finalize` | Method | Called by GC before object is collected (deprecated since Java 9) |

```java
final int MAX = 100;                    // constant — cannot reassign

try {
    riskyOperation();
} catch (Exception e) {
    handle(e);
} finally {
    closeResources();                   // always runs
}
```

---

### Q2: What is the difference between `Serializable` and `Externalizable`?

**Answer**: Both interfaces allow object serialization, but they differ in control:

| | `Serializable` | `Externalizable` |
|---|---|---|
| Control | JVM handles everything automatically | Developer controls exactly what is written/read |
| Methods to implement | None (marker interface) | `writeExternal()` and `readExternal()` |
| Performance | Slower (reflects all fields) | Faster (only writes what you specify) |
| Use case | Simple POJOs | Large objects where you need to exclude fields or compress data |

```java
// Serializable — zero methods, JVM does the work
class Person implements Serializable {
    private static final long serialVersionUID = 1L;
    String name; int age;
}
```

---

### Q3: Why is `String` immutable in Java?

**Answer**: Security and performance. String literals are cached in the **String Pool** — multiple variables can point to the same object. If Strings were mutable, changing one reference would silently corrupt all others sharing that object (e.g., changing `"admin"` to `"hacker"` in a security check).

```java
String a = "hello";
String b = "hello";   // same object in String Pool
// If Strings were mutable: a.setChar(0, 'H') would also change b
```

---

### Q4: What is a "Marker Interface"?

**Answer**: An interface with **no methods** — it acts as a tag that tells the JVM or a framework to treat the class specially. `Serializable` is the classic example: no methods to implement, but its presence enables Java's serialization mechanism.

```java
class Person implements Serializable { }  // tagged — JVM can now serialize it
class Config { }                          // not tagged — ObjectOutputStream will throw
```

---

### Q5: What is the difference between `BufferedReader` and `Scanner` for reading files?

**Answer**:

| | `BufferedReader` | `Scanner` |
|---|---|---|
| Speed | Faster — reads large chunks into a buffer | Slower — parses token by token |
| Parsing | Raw lines only (`readLine()`) | Parses primitives (`nextInt()`, `nextDouble()`) |
| Best for | Large files, line-by-line processing | Small files, mixed-type input |

```java
// BufferedReader — fast line reading
try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
    String line;
    while ((line = br.readLine()) != null) { process(line); }
}

// Scanner — convenient for mixed types
try (Scanner sc = new Scanner(new File("data.txt"))) {
    while (sc.hasNextLine()) { System.out.println(sc.nextLine()); }
}
```

---

### Q6: How does `try-with-resources` work, and what interface must a resource implement?

**Answer**: `try-with-resources` (introduced in Java 7) automatically calls `close()` on any resource declared in the `try(...)` parentheses when the block exits — whether normally or via exception. The resource must implement `java.lang.AutoCloseable` (or its subinterface `Closeable`).

```java
// Without try-with-resources — easy to forget close()
FileWriter fw = new FileWriter("out.txt");
try { fw.write("data"); } finally { fw.close(); }

// With try-with-resources — close() is guaranteed
try (FileWriter fw = new FileWriter("out.txt")) {
    fw.write("data");
}  // fw.close() called here automatically
```

---

### Q7: What is the Event Dispatch Thread (EDT) in Swing, and why does it matter?

**Answer**: Swing is **not thread-safe** — all GUI updates must happen on the EDT, a dedicated thread that processes UI events. If you update a component from a background thread, you risk race conditions and visual glitches. Use `SwingUtilities.invokeLater()` to schedule GUI work on the EDT.

```java
// Wrong — updating GUI from a background thread
new Thread(() -> label.setText("Done")).start();

// Correct — schedule on the EDT
SwingUtilities.invokeLater(() -> label.setText("Done"));
```

---

## 📋 Cheat Sheet

```java
// Package declaration (top of file)
package com.myapp.utils;
import java.io.BufferedWriter;       // import a specific class
import java.io.*;                    // import all classes in java.io

// File I/O — write with try-with-resources
try (BufferedWriter bw = new BufferedWriter(new FileWriter("out.txt"))) {
    bw.write("Hello, file!");
} catch (IOException e) { e.printStackTrace(); }

// File I/O — read line by line
try (BufferedReader br = new BufferedReader(new FileReader("out.txt"))) {
    String line;
    while ((line = br.readLine()) != null) { System.out.println(line); }
} catch (IOException e) { e.printStackTrace(); }

// Serialization — save object
try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("obj.ser"))) {
    oos.writeObject(myObject);
} catch (IOException e) { e.printStackTrace(); }

// Serialization — load object
try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("obj.ser"))) {
    MyClass obj = (MyClass) ois.readObject();
} catch (IOException | ClassNotFoundException e) { e.printStackTrace(); }

// Swing — minimal window
JFrame frame = new JFrame("Title");
frame.setSize(400, 300);
frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
frame.add(new JButton("Click"), BorderLayout.SOUTH);
frame.setVisible(true);
```
