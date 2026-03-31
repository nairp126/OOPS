# Challenge: Java Basics

**Topic**: Variables, Control Flow, Loops, Methods, Input

---

## 🟢 Beginner — Simple Grade Reporter

### Problem Statement

Write a console program that asks the user to enter three exam scores (integers 0–100).
Compute the average and print the corresponding letter grade using the scale below.

| Average | Grade |
|---------|-------|
| ≥ 90    | A     |
| ≥ 75    | B     |
| ≥ 60    | C     |
| ≥ 50    | D     |
| < 50    | F     |

### Acceptance Criteria

1. The program reads exactly three integer scores from `Scanner`.
2. The average is computed correctly (sum ÷ 3).
3. The correct letter grade is printed using `if-else-if` or `switch`.
4. The program handles boundary values (e.g., exactly 90 → A, exactly 75 → B).
5. No external libraries are used — only `java.util.Scanner`.

---

## 🟡 Intermediate — The Penny-Pincher ATM

### Problem Statement

Build a console-based ATM that runs in a loop until the user chooses to exit.
The user starts with a hardcoded balance of **$1000.00**.

The ATM must support:
1. **Check Balance** — print the current balance.
2. **Deposit** — add a positive amount to the balance.
3. **Withdraw** — subtract an amount only if sufficient funds exist.
4. **Exit** — terminate the program gracefully.

### Acceptance Criteria

1. The menu is displayed after every transaction until the user selects Exit.
2. Depositing a negative or zero amount prints an error and does **not** change the balance.
3. Withdrawing more than the current balance prints `"Insufficient funds."` and does **not** change the balance.
4. Selecting Exit prints a farewell message and ends the loop cleanly.
5. All monetary values are displayed with two decimal places (e.g., `$1000.00`).

<details><summary>Hint</summary>

Use a `boolean isRunning = true` flag to control the main `while` loop.  
Inside the loop, use a `switch` on the user's integer choice.  
For case 4, set `isRunning = false` — don't call `System.exit()`.  
Use `String.format("$%.2f", balance)` to format the balance output.

</details>

---

## 🔴 Advanced — Multi-User ATM with Transaction History

### Problem Statement

Extend the Intermediate ATM into a multi-user system. At startup, the program loads a fixed list of three users (hardcoded — no file I/O needed):

| Username | PIN  | Balance  |
|----------|------|----------|
| alice    | 1234 | 1500.00  |
| bob      | 5678 | 800.00   |
| carol    | 9999 | 250.00   |

The flow is:
1. Prompt for username and PIN. If either is wrong, allow up to **3 attempts** then lock the session.
2. Once authenticated, show the same ATM menu as the Intermediate tier.
3. Every transaction (deposit or withdrawal) is recorded in a per-user transaction log (an `ArrayList<String>`).
4. Add a **5. View History** menu option that prints all past transactions for the logged-in user.
5. After Exit, print a summary: total deposits, total withdrawals, and closing balance for the session.

This challenge combines **arrays/ArrayLists** (Module 04) with the control flow and loops from this module.

### Acceptance Criteria

1. Authentication fails gracefully after 3 wrong attempts with a "Session locked" message.
2. Each user's balance is independent — transactions for alice do not affect bob.
3. Transaction log entries follow the format: `"DEPOSIT $200.00 | Balance: $1700.00"`.
4. View History prints all entries in order, or `"No transactions yet."` if the log is empty.
5. The session summary is always printed on Exit, even if no transactions occurred.
6. All Intermediate acceptance criteria still apply (validation, formatting, loop control).

<details><summary>Hint</summary>

Model each user as a simple class (or use parallel arrays for username, PIN, balance, and `ArrayList<String>` log).  
For the login loop, use a `for (int attempts = 0; attempts < 3; attempts++)` structure.  
To track totals, declare `double totalDeposits = 0` and `double totalWithdrawals = 0` before the transaction loop and accumulate inside each case.  
`ArrayList<String>` from `java.util` (covered in Module 04) is the right tool for the transaction log — you can declare it here and revisit the internals later.

</details>
