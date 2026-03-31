// PackageStructureDemo.java — 03-Advanced-Concepts/01-Packages
// Concept: Access modifiers and how packages control visibility
// Module: 03-Advanced-Concepts
//
// Java has four access levels:
//   public    — visible everywhere
//   protected — visible in same package + subclasses
//   (default) — visible only within the same package (no keyword)
//   private   — visible only within the same class

public class PackageStructureDemo {

    // public — accessible from any class in any package
    public static String publicField = "I am public";

    // package-private (no modifier) — accessible only within this package
    static String packageField = "I am package-private";

    // private — accessible only within this class
    private static String privateField = "I am private";

    // Demonstrates static imports and fully-qualified class names
    public static void main(String[] args) {

        // Accessing fields within the same class — all levels are visible
        System.out.println(publicField);
        System.out.println(packageField);
        System.out.println(privateField);

        // Fully-qualified class name — useful when two packages have the same class name
        // e.g., java.util.Date vs java.sql.Date
        java.util.Date utilDate = new java.util.Date();
        System.out.println("\njava.util.Date: " + utilDate);

        // Static import example (Math constants are commonly used this way)
        double circumference = 2 * Math.PI * 5;  // Math.PI is a public static field
        System.out.printf("Circumference of r=5: %.4f%n", circumference);

        // Package naming convention: reverse domain name
        // e.g., com.company.project.module
        System.out.println("\nPackage naming convention: com.company.project.module");
        System.out.println("This class is in the default package (no package declaration)");
    }
}
