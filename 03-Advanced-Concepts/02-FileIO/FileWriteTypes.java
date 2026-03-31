// FileWriteTypes.java — 03-Advanced-Concepts/02-FileIO
// Concept: Writing files with FileWriter, BufferedWriter, and Files.writeString
// Module: 03-Advanced-Concepts
//
// Java provides several ways to write text to a file:
//   FileWriter          — character-by-character, unbuffered
//   BufferedWriter      — wraps FileWriter with an in-memory buffer (faster)
//   Files.writeString   — modern one-liner (Java 11+)

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FileWriteTypes {

    public static void main(String[] args) {

        // --- Method 1: FileWriter (basic, unbuffered) ---
        // Each write() call goes directly to the OS — slow for many small writes
        try (FileWriter fw = new FileWriter("output_basic.txt")) {
            // try-with-resources automatically closes fw even if an exception occurs
            fw.write("Line 1: written with FileWriter\n");
            fw.write("Line 2: each write goes straight to disk\n");
            System.out.println("Method 1 (FileWriter): written to output_basic.txt");
        } catch (IOException e) {
            System.err.println("FileWriter error: " + e.getMessage());
        }

        // --- Method 2: BufferedWriter (recommended for text files) ---
        // Collects writes in a buffer and flushes to disk in larger chunks
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("output_buffered.txt"))) {
            bw.write("Line 1: written with BufferedWriter");
            bw.newLine();  // platform-independent newline (\n on Unix, \r\n on Windows)
            bw.write("Line 2: buffered for efficiency");
            bw.newLine();
            // flush() is called automatically when the try-with-resources block closes
            System.out.println("Method 2 (BufferedWriter): written to output_buffered.txt");
        } catch (IOException e) {
            System.err.println("BufferedWriter error: " + e.getMessage());
        }

        // --- Method 3: Files.writeString (Java 11+, simplest for small files) ---
        Path path = Path.of("output_modern.txt");
        try {
            Files.writeString(path, "Hello from Files.writeString!\nSimple and clean.\n");
            System.out.println("Method 3 (Files.writeString): written to output_modern.txt");

            // Append to an existing file using StandardOpenOption.APPEND
            Files.writeString(path, "Appended line.\n", StandardOpenOption.APPEND);
            System.out.println("Appended a line to output_modern.txt");
        } catch (IOException e) {
            System.err.println("Files.writeString error: " + e.getMessage());
        }

        // --- Method 4: Files.write with a list of lines ---
        List<String> lines = List.of("Alpha", "Beta", "Gamma", "Delta");
        try {
            Files.write(Path.of("output_lines.txt"), lines);
            System.out.println("Method 4 (Files.write list): written to output_lines.txt");
        } catch (IOException e) {
            System.err.println("Files.write error: " + e.getMessage());
        }
    }
}
