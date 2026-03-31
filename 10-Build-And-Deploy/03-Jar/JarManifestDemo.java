// JarManifestDemo.java — 10-Build-And-Deploy/03-Jar
// Concept: JAR files, MANIFEST.MF, and executable JARs
// Module: 10-Build-And-Deploy
//
// A JAR (Java ARchive) is a ZIP file containing:
//   • Compiled .class files
//   • META-INF/MANIFEST.MF — metadata about the JAR
//   • Resources (images, config files, etc.)
//
// The MANIFEST.MF file controls how the JAR behaves:
//   Main-Class: specifies the entry point for executable JARs
//   Class-Path: additional JARs to include on the classpath

import java.io.IOException;
import java.io.InputStream;
import java.util.jar.Attributes;
import java.util.jar.Manifest;

public class JarManifestDemo {

    public static void main(String[] args) {
        System.out.println("JAR and Manifest Reference");
        System.out.println("==========================");

        // --- Read the manifest of the currently running JAR (if running from a JAR) ---
        try {
            InputStream manifestStream = JarManifestDemo.class
                .getResourceAsStream("/META-INF/MANIFEST.MF");

            if (manifestStream != null) {
                Manifest manifest = new Manifest(manifestStream);
                Attributes attrs = manifest.getMainAttributes();
                System.out.println("Running from JAR. Manifest attributes:");
                attrs.forEach((k, v) -> System.out.println("  " + k + ": " + v));
            } else {
                System.out.println("Not running from a JAR (no MANIFEST.MF found).");
            }
        } catch (IOException e) {
            System.out.println("Could not read manifest: " + e.getMessage());
        }

        System.out.println("\nExample MANIFEST.MF for an executable JAR:");
        System.out.println("""
            Manifest-Version: 1.0
            Main-Class: com.example.Main
            Class-Path: lib/gson-2.10.jar lib/slf4j-api-2.0.jar
            Implementation-Title: My Application
            Implementation-Version: 1.0.0
            Built-By: Maven
            """);

        System.out.println("JAR commands:");
        String[][] commands = {
            {"jar cf app.jar -C target/classes .",    "create JAR from compiled classes"},
            {"jar tf app.jar",                        "list contents of a JAR"},
            {"jar xf app.jar",                        "extract contents of a JAR"},
            {"java -jar app.jar",                     "run an executable JAR"},
            {"java -cp app.jar com.example.Main",     "run a specific class from a JAR"},
            {"jdeps app.jar",                         "analyze JAR dependencies"},
        };
        for (String[] cmd : commands) {
            System.out.printf("  %-45s — %s%n", cmd[0], cmd[1]);
        }
    }
}
