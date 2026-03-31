// SwitchExpressionDemo.java — 06-Modern-Java-Features/02-Switch
// Concept: Switch expressions with arrow syntax and yield (Java 14+)
// Module: 06-Modern-Java-Features
//
// Traditional switch statements have fall-through and require break.
// Switch expressions (Java 14+) fix this:
//   • Arrow syntax (→) — no fall-through, no break needed
//   • yield — returns a value from a multi-statement case block
//   • Exhaustiveness — compiler checks all cases are covered

public class SwitchExpressionDemo {

    enum Season { SPRING, SUMMER, AUTUMN, WINTER }

    public static void main(String[] args) {

        // --- Arrow switch expression (Java 14+) ---
        // Each case is a single expression — no fall-through, no break
        for (Season s : Season.values()) {
            String activity = switch (s) {
                case SPRING -> "Go hiking";
                case SUMMER -> "Go swimming";
                case AUTUMN -> "Collect leaves";
                case WINTER -> "Build a snowman";
                // No default needed — all enum values are covered (exhaustive)
            };
            System.out.println(s + ": " + activity);
        }

        // --- yield: return a value from a multi-statement block ---
        int month = 7;
        String quarter = switch (month) {
            case 1, 2, 3   -> "Q1";   // multiple labels in one case
            case 4, 5, 6   -> "Q2";
            case 7, 8, 9   -> {
                // Multi-statement block — use yield to return the value
                String q = "Q3";
                System.out.println("  (July–September is " + q + ")");
                yield q;  // yield replaces return inside a switch expression
            }
            case 10, 11, 12 -> "Q4";
            default -> throw new IllegalArgumentException("Invalid month: " + month);
        };
        System.out.println("Month " + month + " is in " + quarter);

        // --- Switch expression as a method argument ---
        int day = 3;
        System.out.println("Day " + day + " is a " + switch (day) {
            case 1, 7 -> "weekend";
            case 2, 3, 4, 5, 6 -> "weekday";
            default -> "invalid";
        });
    }
}
