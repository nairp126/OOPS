# Challenge: Advanced Concepts

**Topic**: Packages, File I/O, Serialization, Swing GUI

---

## 🟢 Beginner — The Secret Diary App

**Problem Statement**

Build a desktop diary application using Swing. The user types their thoughts into a text area and clicks a "Save" button to write the content to a file called `diary.txt`.

**Requirements**:
1. Create a `JFrame` with a `JTextArea` (for typing) and a `JButton` labelled "Save Entry".
2. When the button is clicked, write the text area's content to `diary.txt` using `FileWriter` inside a `try-with-resources` block.
3. Show a `JOptionPane` message: `"Entry Saved!"` on success, or `"Error: <message>"` on failure.

**Acceptance Criteria**:
- After clicking Save, opening `diary.txt` in a text editor shows exactly what was typed.
- The app does not crash if the file cannot be written — it shows an error dialog instead.
- The app does not crash if the text area is empty — show a `"Diary entry cannot be empty!"` dialog and do nothing.

---

## 🟡 Intermediate — The Contact Book

**Problem Statement**

Build a serializable contact book. A `Contact` class (with `name`, `phone`, and `email` fields) must be serializable. The app should let the user add contacts to a list, save the entire list to `contacts.ser`, and reload it when the app restarts.

**Requirements**:
1. Create a `Contact` class that implements `Serializable` with a `serialVersionUID`.
2. Maintain an `ArrayList<Contact>` in memory.
3. Provide a `saveContacts(List<Contact>, String filename)` method that serializes the list to a file.
4. Provide a `loadContacts(String filename)` method that deserializes the list from the file (return an empty list if the file does not exist).
5. Write a `main` method that loads existing contacts, adds one new contact, saves the list, then prints all contacts.

**Acceptance Criteria**:
- Running the program twice results in the contact list growing by one entry each run (contacts persist between runs).
- If `contacts.ser` does not exist on the first run, the program starts with an empty list without throwing an exception.
- The `serialVersionUID` is explicitly declared (not auto-generated).

<details><summary>Hint</summary>

- Use `ObjectOutputStream` wrapped around a `FileOutputStream` to serialize, and `ObjectInputStream` wrapped around a `FileInputStream` to deserialize.
- Wrap the load logic in a `try-catch (FileNotFoundException)` to handle the missing-file case gracefully — return `new ArrayList<>()` from the catch block.
- `ArrayList` itself implements `Serializable`, so you can write the whole list in one `writeObject()` call.

</details>

---

## 🔴 Advanced — The Logged File Manager

**Problem Statement**

Build a Swing file manager that combines packages, file I/O, serialization, and GUI. The app lets the user browse for a text file, view its contents in a `JTextArea`, edit the text, and save it back. Every save action is recorded in a serializable `AuditLog` that persists between sessions.

**Requirements**:
1. Organise your code into at least two packages: `ui` (Swing components) and `io` (file and serialization logic).
2. The `ui` package contains the `FileManagerApp` class with the Swing window.
3. The `io` package contains:
   - `FileService` — static methods `readFile(Path)` and `writeFile(Path, String)` using `BufferedReader`/`BufferedWriter`.
   - `AuditLog` — a `Serializable` class holding a `List<String>` of log entries (each entry: `"[timestamp] Saved: <filename>"`).
   - `AuditService` — static methods `loadLog(Path)` and `saveLog(AuditLog, Path)`.
4. The Swing window has: a "Open File" button (uses `JFileChooser`), a `JTextArea` for content, a "Save" button, and a "View Audit Log" button that shows all log entries in a `JOptionPane`.
5. On each save, append a new entry to the `AuditLog` and persist it to `audit.ser`.

**Acceptance Criteria**:
- Opening a `.txt` file displays its content in the text area.
- Editing and saving writes the changes back to the original file.
- Clicking "View Audit Log" shows all previous save events, including those from prior sessions.
- The `ui` and `io` packages are in separate sub-folders with correct `package` declarations and `import` statements.
- All file operations use `try-with-resources`; no streams are left open on exception.

<details><summary>Hint</summary>

- Use `JFileChooser` with `showOpenDialog(frame)` to let the user pick a file; it returns `JFileChooser.APPROVE_OPTION` if the user confirmed.
- `Path` and `Files` from `java.nio.file` pair well with `BufferedReader`/`BufferedWriter`: `Files.newBufferedReader(path)` and `Files.newBufferedWriter(path)`.
- For the timestamp, `java.time.LocalDateTime.now()` formatted with `DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")` gives a readable string.
- The `AuditLog` class needs `serialVersionUID` and its inner `List<String>` must also be serializable (`ArrayList` is).
- Remember: classes in different packages need explicit `import` statements — `import io.FileService;` etc.

</details>
