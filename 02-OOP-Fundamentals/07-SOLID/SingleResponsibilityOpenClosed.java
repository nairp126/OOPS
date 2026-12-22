import java.util.List;

// SOLID, part 1: Single Responsibility and Open/Closed.
public class SingleResponsibilityOpenClosed {

    // S: each class has one reason to change.
    record Order(String item, double amount) {}

    // O: new discounts are added as new classes; Checkout never changes.
    interface Discount {
        double apply(double amount);
    }

    static class NoDiscount implements Discount {
        public double apply(double amount) { return amount; }
    }

    static class StudentDiscount implements Discount {
        public double apply(double amount) { return amount * 0.90; }
    }

    // Only calculates totals.
    static class Checkout {
        double total(List<Order> orders, Discount discount) {
            double sum = orders.stream().mapToDouble(Order::amount).sum();
            return discount.apply(sum);
        }
    }

    // Only formats output, so a layout change never touches the maths.
    static class ReceiptPrinter {
        void print(double total) {
            System.out.printf("Total: %.2f%n", total);
        }
    }

    public static void main(String[] args) {
        List<Order> orders = List.of(new Order("Book", 400), new Order("Pen", 100));
        Checkout checkout = new Checkout();
        ReceiptPrinter printer = new ReceiptPrinter();

        printer.print(checkout.total(orders, new NoDiscount()));
        printer.print(checkout.total(orders, new StudentDiscount()));
    }
}
