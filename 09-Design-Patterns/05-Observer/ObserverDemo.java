// Observer Pattern — 09-Design-Patterns/05-Observer
// Concept: Define a one-to-many dependency so that when one object (Subject)
// changes state, all its dependents (Observers) are notified automatically.

import java.util.ArrayList;
import java.util.List;

// ─── 1. Observer Interface ────────────────────────────────────────────────────
// Any class that wants to receive updates must implement this contract.
interface Observer {
    void update(String event); // called by the Subject when something changes
}

// ─── 2. Subject Interface ─────────────────────────────────────────────────────
// The Subject manages a list of Observers and broadcasts state changes.
interface Subject {
    void addObserver(Observer o);       // subscribe
    void removeObserver(Observer o);    // unsubscribe
    void notifyObservers(String event); // broadcast
}

// ─── 3. Concrete Subject: StockMarket ─────────────────────────────────────────
// Analogy: A news agency — it holds the story; subscribers get notified when
// a new headline is published.
class StockMarket implements Subject {

    // Internal list of all registered observers
    private List<Observer> observers = new ArrayList<>();

    // The piece of state that observers care about
    private String stockSymbol;
    private double price;

    @Override
    public void addObserver(Observer o) {
        observers.add(o); // register a new subscriber
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o); // unsubscribe
    }

    @Override
    public void notifyObservers(String event) {
        // Push the same event to every registered observer
        for (Observer o : observers) {
            o.update(event);
        }
    }

    // Called when the stock price changes — triggers notification
    public void setPrice(String symbol, double newPrice) {
        this.stockSymbol = symbol;
        this.price = newPrice;
        // Broadcast the change to all observers
        notifyObservers(symbol + " price changed to $" + newPrice);
    }
}

// ─── 4. Concrete Observer A: MobileApp ────────────────────────────────────────
// Simulates a mobile trading app that shows a push notification on price change.
class MobileApp implements Observer {

    private String appName;

    public MobileApp(String appName) {
        this.appName = appName;
    }

    @Override
    public void update(String event) {
        // React to the event — in a real app this would trigger a UI update
        System.out.println("[" + appName + " 📱] Push notification: " + event);
    }
}

// ─── 5. Concrete Observer B: EmailAlert ───────────────────────────────────────
// Simulates an email alert service that sends an email when prices move.
class EmailAlert implements Observer {

    private String emailAddress;

    public EmailAlert(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    @Override
    public void update(String event) {
        // React to the event — in a real app this would send an SMTP message
        System.out.println("[EmailAlert ✉️ → " + emailAddress + "] " + event);
    }
}

// ─── 6. Concrete Observer C: AuditLogger ──────────────────────────────────────
// Logs every price change to an audit trail (demonstrates a third observer).
class AuditLogger implements Observer {

    @Override
    public void update(String event) {
        System.out.println("[AuditLogger 📋] LOG: " + event);
    }
}

// ─── 7. Demo ──────────────────────────────────────────────────────────────────
public class ObserverDemo {
    public static void main(String[] args) {

        // Create the subject (the thing being watched)
        StockMarket market = new StockMarket();

        // Create observers (the things that want to be notified)
        Observer mobileApp   = new MobileApp("TradeNow");
        Observer emailAlert  = new EmailAlert("investor@example.com");
        Observer auditLogger = new AuditLogger();

        // Subscribe all three observers to the market
        market.addObserver(mobileApp);
        market.addObserver(emailAlert);
        market.addObserver(auditLogger);

        System.out.println("=== Price Update 1 ===");
        market.setPrice("AAPL", 182.50); // all three observers notified

        System.out.println("\n=== Unsubscribe EmailAlert ===");
        market.removeObserver(emailAlert); // email no longer wants updates

        System.out.println("\n=== Price Update 2 ===");
        market.setPrice("AAPL", 179.00); // only mobileApp + auditLogger notified
    }
}
