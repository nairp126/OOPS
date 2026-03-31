// ClasspathDemo.java — 10-Build-And-Deploy/03-Jar
// Concept: Classpath, module path, and class loading
// Module: 10-Build-And-Deploy
//
// The classpath tells the JVM where to find .class files and JARs.
// Java 9+ introduced the module path (--module-path) as a more structured alternative.

public class ClasspathDemo {

    public static void main(String[] args) {
        System.out.println("Classpath and Class Loading Reference");
        System.out.println("=====================================");

        // --- Print the current classpath ---
        String classpath = System.getProperty("java.class.path");
        System.out.println("\nCurrent classpath:");
        for (String entry : classpath.split(System.getProperty("path.separator"))) {
            System.out.println("  " + entry);
        }

        // --- Class loading hierarchy ---
        System.out.println("\nClass loader hierarchy:");
        ClassLoader cl = JarManifestDemo.class.getClassLoader();
        while (cl != null) {
            System.out.println("  " + cl.getClass().getName());
            cl = cl.getParent();
        }
        System.out.println("  (Bootstrap ClassLoader — loads java.lang, java.util, etc.)");

        // --- Classpath vs Module path ---
        System.out.println("\nClasspath vs Module Path:");
        System.out.println("  Classpath  (legacy): java -cp lib/*.jar:. com.example.Main");
        System.out.println("  Module path (Java 9+): java --module-path mods -m com.example/com.example.Main");

        System.out.println("\nCommon classpath issues:");
        System.out.println("  ClassNotFoundException  — class not on classpath");
        System.out.println("  NoClassDefFoundError    — class was on classpath at compile time but not runtime");
        System.out.println("  ClassCastException      — same class loaded by two different ClassLoaders");

        System.out.println("\nJava system properties:");
        String[] props = {"java.version", "java.vendor", "java.home", "os.name", "user.dir"};
        for (String prop : props) {
            System.out.printf("  %-20s = %s%n", prop, System.getProperty(prop));
        }
    }
}
