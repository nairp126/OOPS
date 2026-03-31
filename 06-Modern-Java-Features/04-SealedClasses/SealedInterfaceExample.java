// SealedInterfaceExample.java — 06-Modern-Java-Features/04-SealedClasses
// Concept: Sealed interfaces for domain modelling (payment methods example)
// Module: 06-Modern-Java-Features
//
// Sealed interfaces are ideal for modelling a fixed set of domain variants —
// similar to algebraic data types in functional languages.
// The compiler enforces that all variants are handled in switch expressions.

public class SealedInterfaceExample {

    // A payment method can only be one of these three types
    sealed interface PaymentMethod permits CreditCard, BankTransfer, Crypto {}

    record CreditCard(String last4, String network) implements PaymentMethod {}
    record BankTransfer(String iban, String bankName) implements PaymentMethod {}
    record Crypto(String walletAddress, String coin) implements PaymentMethod {}

    // Calculate processing fee — each method has a different fee structure
    static double fee(PaymentMethod method, double amount) {
        return switch (method) {
            case CreditCard cc   -> amount * 0.029 + 0.30;  // 2.9% + $0.30
            case BankTransfer bt -> 0.25;                    // flat $0.25
            case Crypto c        -> amount * 0.01;           // 1% network fee
        };
    }

    static String summary(PaymentMethod method) {
        return switch (method) {
            case CreditCard cc   -> cc.network() + " card ending in " + cc.last4();
            case BankTransfer bt -> "Bank transfer via " + bt.bankName();
            case Crypto c        -> c.coin() + " wallet " + c.walletAddress().substring(0, 8) + "...";
        };
    }

    public static void main(String[] args) {
        PaymentMethod[] methods = {
            new CreditCard("4242", "Visa"),
            new BankTransfer("DE89370400440532013000", "Deutsche Bank"),
            new Crypto("0x742d35Cc6634C0532925a3b844Bc454e4438f44e", "ETH"),
        };

        double orderAmount = 150.00;
        System.out.printf("Order amount: $%.2f%n%n", orderAmount);

        for (PaymentMethod m : methods) {
            System.out.printf("%-45s fee: $%.2f%n", summary(m), fee(m, orderAmount));
        }
    }
}
