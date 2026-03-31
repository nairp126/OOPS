// HelloWorld.java — 01-Basics/01-HelloWorld
// Concept: The minimal Java program structure
// Module: 01-Basics
//
// Every Java program needs at least:
//   1. A public class whose name matches the filename
//   2. A main method — the entry point the JVM calls first
//   3. A statement to do something useful

public class HelloWorld {

    // main is the entry point — the JVM calls this method to start the program.
    // 'String[] args' holds any command-line arguments passed at runtime.
    public static void main(String[] args) {

        // System.out.println prints a line of text to the console
        System.out.println("Hello, World!");

        // You can print variables too — Java converts them to String automatically
        String language = "Java";
        int year = 1995;  // the year Java was first released
        System.out.println(language + " was created in " + year);

        // Printing without a newline — cursor stays on the same line
        System.out.print("One ");
        System.out.print("Two ");
        System.out.println("Three");  // this one adds the newline at the end
    }
}
