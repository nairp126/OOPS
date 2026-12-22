import java.util.ArrayList;
import java.util.List;

// SOLID, part 3: Interface Segregation and Dependency Inversion.
public class InterfaceSegregationDependencyInversion {

    // I: small interfaces, so no class is forced to implement what it cannot do.
    interface Sender {
        void send(String to, String message);
    }

    interface DeliveryTracker {
        int deliveredCount();
    }

    // D: high-level code depends on the Sender interface, not on a concrete class.
    static class WelcomeService {
        private final Sender sender;

        WelcomeService(Sender sender) {
            this.sender = sender; // injected from outside
        }

        void welcome(String user) {
            sender.send(user, "Welcome aboard!");
        }
    }

    static class ConsoleSender implements Sender {
        public void send(String to, String message) {
            System.out.println("To " + to + ": " + message);
        }
    }

    // A stand-in for tests: records messages instead of sending them.
    static class RecordingSender implements Sender, DeliveryTracker {
        private final List<String> log = new ArrayList<>();

        public void send(String to, String message) {
            log.add(to);
        }

        public int deliveredCount() {
            return log.size();
        }
    }

    public static void main(String[] args) {
        new WelcomeService(new ConsoleSender()).welcome("Asha");

        RecordingSender fake = new RecordingSender();
        new WelcomeService(fake).welcome("Ravi");
        System.out.println("Recorded messages: " + fake.deliveredCount());
    }
}
