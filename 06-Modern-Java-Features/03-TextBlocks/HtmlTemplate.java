// HtmlTemplate.java — 06-Modern-Java-Features/03-TextBlocks
// Concept: Text blocks for multi-line strings (Java 15+)
// Module: 06-Modern-Java-Features
//
// Before text blocks, embedding HTML/JSON/SQL required ugly escape sequences:
//   String html = "<html>\n    <body>\n        <p>Hello</p>\n    </body>\n</html>";
// Text blocks (triple-quote """) preserve formatting naturally.

public class HtmlTemplate {

    public static void main(String[] args) {

        // --- HTML text block ---
        String name = "Alice";
        int score = 95;

        // The opening """ must be followed by a newline
        // Indentation is stripped up to the column of the closing """
        String html = """
                <!DOCTYPE html>
                <html>
                  <head><title>Score Report</title></head>
                  <body>
                    <h1>Score Report</h1>
                    <p>Student: %s</p>
                    <p>Score: %d</p>
                  </body>
                </html>
                """.formatted(name, score);  // String.formatted() works like String.format()

        System.out.println("HTML output:");
        System.out.println(html);

        // --- SQL text block ---
        String sql = """
                SELECT u.name, u.email, COUNT(o.id) AS order_count
                FROM users u
                LEFT JOIN orders o ON u.id = o.user_id
                WHERE u.active = true
                GROUP BY u.id
                ORDER BY order_count DESC
                LIMIT 10;
                """;

        System.out.println("SQL query:");
        System.out.println(sql);

        // --- JSON text block ---
        String json = """
                {
                  "student": "%s",
                  "score": %d,
                  "grade": "%s"
                }
                """.formatted(name, score, score >= 90 ? "A" : "B");

        System.out.println("JSON payload:");
        System.out.println(json);

        // --- stripIndent() and translateEscapes() ---
        // Text blocks automatically strip common leading whitespace
        // You can also call these methods explicitly on regular strings
        String raw = "  line one\n  line two\n  line three\n";
        System.out.println("After stripIndent():");
        System.out.println(raw.stripIndent());
    }
}
