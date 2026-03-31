# Challenge: Exception Handling

**Topic**: Try-Catch-Finally, Custom Exceptions, Checked vs Unchecked, Multi-Catch

---

## 🟢 Beginner — The Party Bouncer

**Problem Statement**

You are coding the digital bouncer for an exclusive club. The system asks for the user's **Age**.

**Requirements**:
1. Create a custom exception class `UnderAgeException` that extends `Exception`.
2. Write a `checkAge(int age)` method that throws `UnderAgeException` if age is under 18, otherwise prints `"Welcome to the Club! 💃🕺"`.
3. In `main`, read the age from the console inside a `try` block.
4. Catch `NumberFormatException` if the input is not a valid integer and print `"Error: Please enter a valid number."`.
5. Catch `UnderAgeException` and print `"Access Denied: "` followed by the exception message.
6. Use a `finally` block to close the `Scanner`.

**Acceptance Criteria**:
- Entering `"Old"` does not crash the app — it prints the number format error message.
- Entering `"15"` triggers `UnderAgeException` and prints the access denied message.
- Entering `"21"` prints the welcome message.
- The `Scanner` is always closed, even when an exception is thrown.

---

## 🟡 Intermediate — The Safe File Reader

**Problem Statement**

Build a utility that reads a text file line by line and prints each line with its line number. The program must handle all failure modes gracefully without crashing.

**Requirements**:
1. Accept a filename as a command-line argument (`args[0]`). If no argument is provided, throw an `IllegalArgumentException` with the message `"Usage: java SafeFileReader <filename>"`.
2. Use `try-with-resources` to open a `BufferedReader` — this ensures the file is closed automatically.
3. Catch `FileNotFoundException` separately from other `IOExceptions` and print a user-friendly message for each: `"File not found: <filename>"` vs `"Read error: <message>"`.
4. Print each line as `"[1] First line content"`, `"[2] Second line content"`, etc.
5. After reading, print `"Total lines read: <count>"` in a `finally` block.

**Acceptance Criteria**:
- Running with a valid file prints all lines with correct numbering.
- Running with a non-existent filename prints the "File not found" message (not a stack trace).
- Running with no arguments prints the usage message.
- The `finally` block always prints the total line count (even if it is 0 after an error).

<details><summary>Hint</summary>

- `try-with-resources` syntax: `try (BufferedReader br = new BufferedReader(new FileReader(filename))) { ... }` — the `BufferedReader` is closed automatically when the block exits, even on exception.
- `FileNotFoundException` is a subclass of `IOException`, so put the more specific catch first: `catch (FileNotFoundException e)` before `catch (IOException e)`.
- Declare `int lineCount = 0;` before the `try` block so the `finally` block can access it.
- Use `br.readLine()` in a `while` loop: `String line; while ((line = br.readLine()) != null) { ... }`.

</details>

---

## 🔴 Advanced — The Resilient Data Processor

**Problem Statement**

Build a CSV data processor that reads a file of student records, parses each row, and produces a summary report. The processor must be resilient — a bad row should be logged and skipped, not crash the whole run. This challenge combines exception handling from this module with file I/O from module 03.

**Requirements**:
1. Create a custom checked exception `InvalidRecordException` that stores the line number and raw line content alongside the message.
2. Each CSV row has the format `name,score` (e.g., `"Alice,85"`). Write a `parseRecord(String line, int lineNum)` method that:
   - Throws `InvalidRecordException` if the row does not contain exactly one comma.
   - Throws `InvalidRecordException` if the score is not a valid integer.
   - Throws `InvalidRecordException` if the score is outside the range 0–100.
3. In `main`, read the CSV file line by line. For each line:
   - Call `parseRecord` inside a `try` block.
   - On `InvalidRecordException`, log the error to `errors.log` (append mode) and continue to the next line.
4. After processing all lines, print a summary: total records, valid records, skipped records, and the average score of valid records.
5. All file operations must use `try-with-resources`.

**Acceptance Criteria**:
- Valid rows are included in the average score calculation.
- Invalid rows (wrong format, non-numeric score, out-of-range score) are written to `errors.log` with their line number and skipped.
- The program processes all rows even if the first row is invalid.
- The final summary is always printed, even if every row is invalid.
- `errors.log` is created only if there are errors; if all rows are valid, the file is not created.

<details><summary>Hint</summary>

- Give `InvalidRecordException` two extra fields: `int lineNumber` and `String rawLine`. Pass them through the constructor and expose them via getters so the catch block can format a useful log entry.
- `String.split(",", -1)` splits on commas and keeps trailing empty strings — check `parts.length == 2` to validate the format.
- Use `Integer.parseInt(parts[1].trim())` inside a nested `try-catch (NumberFormatException)` and rethrow as `InvalidRecordException`.
- For append-mode writing: `new FileWriter("errors.log", true)` — the second argument `true` enables append mode.
- Declare `int valid = 0, skipped = 0; double total = 0;` before the outer `try` so the summary block can access them.

</details>
