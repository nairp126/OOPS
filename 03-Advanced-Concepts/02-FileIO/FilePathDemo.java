// FilePathDemo.java — 03-Advanced-Concepts/02-FileIO
// Concept: java.nio.file.Path and Files utility methods
// Module: 03-Advanced-Concepts
//
// The modern java.nio.file API (Java 7+) is preferred over the old java.io.File.
// Path represents a file system path; Files provides static utility methods.

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FilePathDemo {

    public static void main(String[] args) throws IOException {

        // --- Building paths ---
        Path home = Path.of(System.getProperty("user.home"));  // user's home directory
        Path docs = home.resolve("Documents");                  // append a segment
        Path file = docs.resolve("notes.txt");                  // append another segment

        System.out.println("Home    : " + home);
        System.out.println("Docs    : " + docs);
        System.out.println("File    : " + file);
        System.out.println("Parent  : " + file.getParent());
        System.out.println("Filename: " + file.getFileName());
        System.out.println("Absolute: " + file.isAbsolute());

        // --- Relative paths ---
        Path relative = Path.of("data", "input.csv");  // data/input.csv
        System.out.println("\nRelative: " + relative);
        System.out.println("Absolute: " + relative.toAbsolutePath());

        // --- Checking existence and type ---
        Path currentDir = Path.of(".");
        System.out.println("\nCurrent dir exists : " + Files.exists(currentDir));
        System.out.println("Is directory       : " + Files.isDirectory(currentDir));
        System.out.println("Is readable        : " + Files.isReadable(currentDir));

        // --- Creating a temp file and writing to it ---
        Path temp = Files.createTempFile("demo-", ".txt");  // OS temp directory
        Files.writeString(temp, "Temporary content\nLine 2\n");
        System.out.println("\nTemp file created : " + temp);
        System.out.println("Size (bytes)      : " + Files.size(temp));

        // Read it back
        String content = Files.readString(temp);
        System.out.println("Content:\n" + content);

        // Clean up — delete the temp file
        Files.delete(temp);
        System.out.println("Temp file deleted : " + !Files.exists(temp));
    }
}
