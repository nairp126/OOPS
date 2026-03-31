// ExceptionTest.java — 07-Testing-And-Quality/01-JUnit5
// Concept: Testing exceptions, timeouts, and assumptions in JUnit 5
// Module: 07-Testing-And-Quality
//
// JUnit 5 provides:
//   assertThrows    — verify an exception is thrown
//   assertTimeout   — verify code completes within a time limit
//   assumeTrue      — skip a test if a condition is not met

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

class ExceptionTest {

    // Simple class under test
    static class BankAccount {
        private double balance;

        BankAccount(double initialBalance) {
            if (initialBalance < 0) throw new IllegalArgumentException("Balance cannot be negative");
            this.balance = initialBalance;
        }

        void withdraw(double amount) {
            if (amount <= 0)          throw new IllegalArgumentException("Amount must be positive");
            if (amount > balance)     throw new IllegalStateException("Insufficient funds");
            balance -= amount;
        }

        double getBalance() { return balance; }
    }

    // --- assertThrows: verify the right exception is thrown ---
    @Test
    void withdrawMoreThanBalance_throwsIllegalStateException() {
        BankAccount account = new BankAccount(100.0);

        // assertThrows returns the exception so you can inspect its message
        IllegalStateException ex = assertThrows(
            IllegalStateException.class,
            () -> account.withdraw(200.0)  // should throw
        );
        assertTrue(ex.getMessage().contains("Insufficient"));
    }

    @Test
    void negativeWithdrawal_throwsIllegalArgumentException() {
        BankAccount account = new BankAccount(100.0);
        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-50.0));
    }

    @Test
    void negativeInitialBalance_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> new BankAccount(-1.0));
    }

    // --- assertDoesNotThrow: verify no exception is thrown ---
    @Test
    void validWithdrawal_doesNotThrow() {
        BankAccount account = new BankAccount(100.0);
        assertDoesNotThrow(() -> account.withdraw(50.0));
        assertEquals(50.0, account.getBalance());
    }

    // --- assertTimeout: verify code completes within a time limit ---
    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)  // test fails if it takes > 1 second
    void fastOperation_completesWithinTimeout() {
        // Simulate a fast operation
        long sum = 0;
        for (int i = 0; i < 1_000_000; i++) sum += i;
        assertTrue(sum > 0);
    }

    // --- assumeTrue: skip test if condition is not met ---
    @Test
    void onlyRunOnLinux() {
        assumeTrue(System.getProperty("os.name").toLowerCase().contains("linux"),
                   "Skipping: this test only runs on Linux");
        // If we reach here, we're on Linux
        assertTrue(true);
    }
}
