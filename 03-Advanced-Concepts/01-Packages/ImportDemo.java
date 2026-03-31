// ImportDemo.java — 03-Advanced-Concepts/01-Packages
// Concept: import statements, wildcard imports, and static imports
// Module: 03-Advanced-Concepts
//
// import statements tell the compiler where to find classes by their short name.
// Without imports you'd have to write java.util.ArrayList every time.

import java.util.ArrayList;       // specific import — preferred style
import java.util.Collections;     // specific import
import java.util.List;
import static java.lang.Math.PI;  // static import — lets you write PI instead of Math.PI
import static java.lang.Math.sqrt;

public class ImportDemo {

    public static void main(String[] args) {

        // Using ArrayList via specific import (no need for java.util.ArrayList)
        List<String> fruits = new ArrayList<>();
        fruits.add("Banana");
        fruits.add("Apple");
        fruits.add("Cherry");

        // Collections utility class — also imported specifically
        Collections.sort(fruits);  // sorts in natural (alphabetical) order
        System.out.println("Sorted fruits: " + fruits);

        // Using static imports — PI and sqrt are available without Math. prefix
        double radius = 7.0;
        double area = PI * radius * radius;  // PI from static import
        System.out.printf("Circle area (r=%.1f): %.4f%n", radius, area);

        double hypotenuse = sqrt(3 * 3 + 4 * 4);  // sqrt from static import
        System.out.println("Hypotenuse of 3-4-5 triangle: " + hypotenuse);

        // Wildcard import (import java.util.*) imports ALL classes in java.util
        // It's convenient but can cause ambiguity — specific imports are preferred
        System.out.println("\nNote: wildcard imports (java.util.*) are discouraged");
        System.out.println("because they can cause name conflicts and reduce clarity.");
    }
}
