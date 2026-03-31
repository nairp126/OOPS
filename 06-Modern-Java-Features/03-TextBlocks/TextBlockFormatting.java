// TextBlockFormatting.java — 06-Modern-Java-Features/03-TextBlocks
// Concept: Text block indentation rules, escape sequences, and line endings
// Module: 06-Modern-Java-Features
//
// Text block indentation is controlled by the position of the closing """.
// Moving the closing """ left adds more leading whitespace to each line.
// Moving it right (or to the end of the last line) removes more.

public class TextBlockFormatting {

    public static void main(String[] args) {

        // --- Indentation stripping ---
        // The closing """ is at column 8 — 8 spaces are stripped from each line
        String indented = """
                Line A
                Line B
                Line C
                """;
        System.out.println("Stripped indentation:");
        System.out.println(indented);

        // --- Trailing newline control ---
        // Closing """ on its own line → trailing newline included
        // Closing """ at end of last line → no trailing newline
        String withNewline    = """
                hello
                """;
        String withoutNewline = """
                hello""";
        System.out.println("With newline    length: " + withNewline.length());    // 6
        System.out.println("Without newline length: " + withoutNewline.length()); // 5

        // --- Escape sequences inside text blocks ---
        String escapes = """
                Tab:\there
                Quote: "no escaping needed"
                Backslash: \\
                Unicode: \u00A9
                """;
        System.out.println("Escape sequences:");
        System.out.println(escapes);

        // --- \s: explicit space (prevents trailing whitespace stripping) ---
        // Without \s, trailing spaces on a line are stripped
        String aligned = """
                left  \s
                center\s
                right \s
                """;
        System.out.println("Aligned (trailing spaces preserved with \\s):");
        for (String line : aligned.lines().toList()) {
            System.out.println("|" + line + "|");
        }

        // --- \<line-terminator>: line continuation (no newline in output) ---
        String oneLiner = """
                This is a very long string that \
                continues on the next source line \
                but is one line in the output.
                """;
        System.out.println("Line continuation:");
        System.out.println(oneLiner);
    }
}
