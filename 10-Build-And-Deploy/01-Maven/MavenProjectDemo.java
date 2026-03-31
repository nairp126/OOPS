// MavenProjectDemo.java — 10-Build-And-Deploy/01-Maven
// Concept: Maven project structure, lifecycle phases, and dependency management
// Module: 10-Build-And-Deploy
//
// Maven is a build automation tool that manages:
//   • Project structure (standard directory layout)
//   • Dependencies (downloaded from Maven Central)
//   • Build lifecycle (compile → test → package → install → deploy)
//
// Standard Maven directory layout:
//   my-project/
//     pom.xml              ← Project Object Model (build config)
//     src/
//       main/
//         java/            ← production source code
//         resources/       ← config files, properties
//       test/
//         java/            ← test source code
//     target/              ← compiled classes and JAR (generated)

public class MavenProjectDemo {

    // Simulates a class that would be in src/main/java in a real Maven project
    public static class AppVersion {
        // In a real project, this would come from pom.xml via resource filtering
        private static final String VERSION = "1.0.0";
        private static final String ARTIFACT_ID = "my-app";
        private static final String GROUP_ID = "com.example";

        public static String getFullId() {
            return GROUP_ID + ":" + ARTIFACT_ID + ":" + VERSION;
        }
    }

    public static void main(String[] args) {
        System.out.println("Maven Project Demo");
        System.out.println("==================");
        System.out.println("Artifact: " + AppVersion.getFullId());

        System.out.println("\nMaven Build Lifecycle Phases:");
        String[] phases = {
            "validate   — check project is correct and all info is available",
            "compile    — compile source code (src/main/java → target/classes)",
            "test       — run unit tests (src/test/java)",
            "package    — package compiled code into JAR/WAR (target/*.jar)",
            "verify     — run integration tests",
            "install    — install package into local repository (~/.m2)",
            "deploy     — copy package to remote repository",
        };
        for (String phase : phases) System.out.println("  " + phase);

        System.out.println("\nCommon Maven Commands:");
        System.out.println("  mvn compile          — compile only");
        System.out.println("  mvn test             — compile + run tests");
        System.out.println("  mvn package          — compile + test + create JAR");
        System.out.println("  mvn package -DskipTests — package without running tests");
        System.out.println("  mvn clean package    — delete target/ then package");
        System.out.println("  mvn dependency:tree  — show dependency tree");

        System.out.println("\nExample pom.xml dependency:");
        System.out.println("""
            <dependency>
                <groupId>org.junit.jupiter</groupId>
                <artifactId>junit-jupiter</artifactId>
                <version>5.10.0</version>
                <scope>test</scope>
            </dependency>
            """);
    }
}
