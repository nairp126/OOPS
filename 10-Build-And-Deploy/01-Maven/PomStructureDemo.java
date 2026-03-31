// PomStructureDemo.java — 10-Build-And-Deploy/01-Maven
// Concept: pom.xml sections — properties, dependencies, plugins, profiles
// Module: 10-Build-And-Deploy
//
// The pom.xml (Project Object Model) is the heart of a Maven project.
// It declares everything Maven needs to build, test, and package your project.

public class PomStructureDemo {

    public static void main(String[] args) {
        System.out.println("pom.xml Structure Reference");
        System.out.println("===========================");

        // Demonstrate the key sections of a pom.xml with explanations
        String[] sections = {
            "<modelVersion>    — always 4.0.0 for Maven 2/3",
            "<groupId>         — your organization (e.g., com.company.project)",
            "<artifactId>      — project name (e.g., my-service)",
            "<version>         — project version (e.g., 1.0.0-SNAPSHOT)",
            "<packaging>       — jar (default), war, pom",
            "<properties>      — reusable values (e.g., java.version, dependency versions)",
            "<dependencies>    — external libraries your code needs",
            "<build><plugins>  — Maven plugins (compiler, surefire, shade, etc.)",
            "<profiles>        — environment-specific config (dev, staging, prod)",
            "<parent>          — inherit config from a parent POM (e.g., Spring Boot)",
        };

        for (String s : sections) System.out.println("  " + s);

        System.out.println("\nDependency Scopes:");
        String[][] scopes = {
            {"compile",  "default — available everywhere (compile, test, runtime)"},
            {"test",     "only for test compilation and execution (e.g., JUnit)"},
            {"provided", "available at compile time but NOT packaged (e.g., Servlet API)"},
            {"runtime",  "not needed for compile, but needed at runtime (e.g., JDBC driver)"},
            {"import",   "used in <dependencyManagement> to import a BOM"},
        };
        for (String[] scope : scopes) {
            System.out.printf("  %-12s — %s%n", scope[0], scope[1]);
        }

        System.out.println("\nVersion Conventions:");
        System.out.println("  1.0.0-SNAPSHOT — in development (changes frequently)");
        System.out.println("  1.0.0          — release (immutable in Maven Central)");
        System.out.println("  1.0.0-RC1      — release candidate");
        System.out.println("  [1.0,2.0)      — version range (1.0 inclusive to 2.0 exclusive)");
    }
}
