// TypeCasting.java — 01-Basics/02-Variables
// Concept: Widening and narrowing type conversions
// Module: 01-Basics
//
// Java is statically typed — every variable has a fixed type.
// Sometimes you need to convert between types:
//   • Widening (implicit): smaller type → larger type, no data loss
//   • Narrowing (explicit): larger type → smaller type, possible data loss

public class TypeCasting {

    public static void main(String[] args) {

        // --- Widening conversion (automatic) ---
        // int fits inside a long, so Java promotes it automatically
        int intVal = 42;
        long longVal = intVal;       // widening: int → long (no cast needed)
        double doubleVal = intVal;   // widening: int → double
        System.out.println("int    : " + intVal);
        System.out.println("→ long : " + longVal);
        System.out.println("→ double: " + doubleVal);

        // --- Narrowing conversion (explicit cast required) ---
        // double → int truncates the decimal part (does NOT round)
        double price = 9.99;
        int truncated = (int) price;  // explicit cast: (int) tells Java to truncate
        System.out.println("\ndouble : " + price);
        System.out.println("→ int  : " + truncated);  // prints 9, not 10

        // --- char ↔ int ---
        // A char is stored as a Unicode code point (an integer internally)
        char letter = 'A';
        int code = letter;            // widening: char → int (Unicode value)
        char back = (char)(code + 1); // narrowing: int → char (next letter)
        System.out.println("\nchar 'A' as int : " + code);   // 65
        System.out.println("code + 1 as char: " + back);    // 'B'

        // --- String conversion ---
        // Integer.parseInt converts a String to an int
        String numStr = "123";
        int parsed = Integer.parseInt(numStr);  // throws NumberFormatException if not a number
        System.out.println("\nParsed \"" + numStr + "\" → " + parsed);

        // Integer.toString (or String.valueOf) converts int back to String
        String result = String.valueOf(parsed * 2);
        System.out.println("Back to String  : \"" + result + "\"");
    }
}
