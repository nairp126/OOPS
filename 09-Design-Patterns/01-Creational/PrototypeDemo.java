// PrototypeDemo.java — 09-Design-Patterns/01-Creational
// Concept: Prototype pattern — clone objects instead of constructing from scratch
// Module: 09-Design-Patterns
//
// The Prototype pattern creates new objects by copying (cloning) an existing
// prototype object.  Use it when:
//   • Object creation is expensive (DB lookup, complex initialization)
//   • You need many similar objects with slight variations
//   • The class to instantiate is specified at runtime

public class PrototypeDemo {

    // Prototype interface — any cloneable object implements this
    interface Prototype<T> {
        T copy();
    }

    // A complex configuration object — expensive to build from scratch
    static class ServerConfig implements Prototype<ServerConfig> {
        private String host;
        private int port;
        private int maxConnections;
        private String[] allowedIps;  // array — needs deep copy

        ServerConfig(String host, int port, int maxConnections, String[] allowedIps) {
            this.host = host;
            this.port = port;
            this.maxConnections = maxConnections;
            this.allowedIps = allowedIps.clone();  // defensive copy in constructor
        }

        // copy() performs a deep clone — changes to the copy don't affect the original
        @Override
        public ServerConfig copy() {
            return new ServerConfig(host, port, maxConnections, allowedIps.clone());
        }

        // Fluent setters — allow modifying the copy without affecting the original
        public ServerConfig withHost(String host)           { this.host = host; return this; }
        public ServerConfig withPort(int port)              { this.port = port; return this; }
        public ServerConfig withMaxConnections(int max)     { this.maxConnections = max; return this; }

        @Override
        public String toString() {
            return String.format("ServerConfig{host='%s', port=%d, maxConn=%d, ips=%d}",
                host, port, maxConnections, allowedIps.length);
        }
    }

    public static void main(String[] args) {
        // Create the base prototype (expensive operation — done once)
        ServerConfig base = new ServerConfig("prod-server", 8080, 100,
            new String[]{"10.0.0.1", "10.0.0.2"});

        System.out.println("Base config: " + base);

        // Clone and customize for different environments — cheap operation
        ServerConfig staging = base.copy().withHost("staging-server").withMaxConnections(20);
        ServerConfig dev     = base.copy().withHost("localhost").withPort(3000).withMaxConnections(5);

        System.out.println("Staging    : " + staging);
        System.out.println("Dev        : " + dev);
        System.out.println("Base (unchanged): " + base);  // original is unaffected
    }
}
