// FluentBuilderDemo.java — 09-Design-Patterns/06-Builder
// Concept: Builder pattern with method chaining and validation
// Module: 09-Design-Patterns
//
// The Builder pattern is especially useful when:
//   • A class has many optional parameters (avoids telescoping constructors)
//   • Object construction requires validation
//   • You want immutable objects with a readable construction syntax

public class FluentBuilderDemo {

    // Immutable HTTP request — all fields set via the builder
    static final class HttpRequest {
        private final String method;
        private final String url;
        private final String body;
        private final int timeoutMs;
        private final boolean followRedirects;

        // Private constructor — only the Builder can create instances
        private HttpRequest(Builder b) {
            this.method          = b.method;
            this.url             = b.url;
            this.body            = b.body;
            this.timeoutMs       = b.timeoutMs;
            this.followRedirects = b.followRedirects;
        }

        @Override
        public String toString() {
            return String.format("HttpRequest{%s %s, body=%s, timeout=%dms, redirects=%b}",
                method, url, body == null ? "none" : "\"" + body + "\"",
                timeoutMs, followRedirects);
        }

        // Static nested Builder class
        static class Builder {
            // Required fields
            private final String method;
            private final String url;

            // Optional fields with defaults
            private String body            = null;
            private int    timeoutMs       = 5000;
            private boolean followRedirects = true;

            // Constructor takes only required fields
            Builder(String method, String url) {
                if (method == null || method.isBlank()) throw new IllegalArgumentException("method required");
                if (url    == null || url.isBlank())    throw new IllegalArgumentException("url required");
                this.method = method.toUpperCase();
                this.url    = url;
            }

            // Fluent setters — each returns 'this' to enable chaining
            public Builder body(String body)                   { this.body = body; return this; }
            public Builder timeoutMs(int ms)                   { this.timeoutMs = ms; return this; }
            public Builder followRedirects(boolean follow)     { this.followRedirects = follow; return this; }

            // build() validates and constructs the final object
            public HttpRequest build() {
                if ("POST".equals(method) || "PUT".equals(method)) {
                    if (body == null) throw new IllegalStateException(method + " request requires a body");
                }
                return new HttpRequest(this);
            }
        }
    }

    public static void main(String[] args) {
        // Fluent builder syntax — reads like natural language
        HttpRequest get = new HttpRequest.Builder("GET", "https://api.example.com/users")
            .timeoutMs(3000)
            .followRedirects(false)
            .build();
        System.out.println(get);

        HttpRequest post = new HttpRequest.Builder("POST", "https://api.example.com/users")
            .body("{\"name\": \"Alice\"}")
            .timeoutMs(10000)
            .build();
        System.out.println(post);

        // Validation in action
        try {
            new HttpRequest.Builder("POST", "https://api.example.com/data").build();
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
