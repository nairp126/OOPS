// PaymentSystem.java — 02-OOP-Fundamentals/05-Interfaces
// Concept: Interfaces as contracts, multiple interface implementation
// Module: 02-OOP-Fundamentals
//
// An interface defines a contract — a set of methods any implementing
// class must provide.  Unlike abstract classes, a class can implement
// multiple interfaces, enabling a form of multiple inheritance.

public class PaymentSystem {

    // Interface 1: any payment method must be able to pay
    interface Payable {
        boolean pay(double amount);  // returns true if payment succeeded
        double getBalance();
    }

    // Interface 2: some payment methods support refunds
    interface Refundable {
        boolean refund(double amount);
    }

    // Interface 3: Java 8+ allows default methods in interfaces
    interface Loggable {
        // Default method — implementing classes inherit this for free
        default void log(String action, double amount) {
            System.out.printf("[LOG] %s: %.2f%n", action, amount);
        }
    }

    // CreditCard implements two interfaces — multiple interface implementation
    static class CreditCard implements Payable, Refundable, Loggable {
        private String cardNumber;
        private double limit;
        private double spent;

        CreditCard(String cardNumber, double limit) {
            this.cardNumber = cardNumber;
            this.limit = limit;
            this.spent = 0;
        }

        @Override
        public boolean pay(double amount) {
            if (spent + amount > limit) {
                System.out.println("Card " + cardNumber + ": limit exceeded");
                return false;
            }
            spent += amount;
            log("CHARGE", amount);  // inherited default method from Loggable
            return true;
        }

        @Override
        public double getBalance() {
            return limit - spent;  // remaining credit
        }

        @Override
        public boolean refund(double amount) {
            spent = Math.max(0, spent - amount);  // can't go below zero
            log("REFUND", amount);
            return true;
        }
    }

    // DigitalWallet only implements Payable (no refunds)
    static class DigitalWallet implements Payable, Loggable {
        private double balance;

        DigitalWallet(double initialBalance) {
            this.balance = initialBalance;
        }

        @Override
        public boolean pay(double amount) {
            if (amount > balance) {
                System.out.println("Wallet: insufficient funds");
                return false;
            }
            balance -= amount;
            log("PAYMENT", amount);
            return true;
        }

        @Override
        public double getBalance() { return balance; }
    }

    public static void main(String[] args) {
        // Use the interface type — we only care that it can pay
        Payable[] methods = {
            new CreditCard("4111-XXXX", 1000.0),
            new DigitalWallet(250.0),
        };

        for (Payable p : methods) {
            System.out.println(p.getClass().getSimpleName() + " balance: " + p.getBalance());
            p.pay(100.0);
            System.out.println("After payment: " + p.getBalance());

            // instanceof check before using the Refundable interface
            if (p instanceof Refundable r) {
                r.refund(50.0);
                System.out.println("After refund : " + p.getBalance());
            }
            System.out.println();
        }
    }
}
