// FatJarDemo.java — 10-Build-And-Deploy/03-Jar
// Concept: Fat JARs (uber JARs) — self-contained executable archives
// Module: 10-Build-And-Deploy
//
// A fat JAR (also called uber JAR or shaded JAR) bundles your application
// AND all its dependencies into a single JAR file.
// This makes deployment simple: copy one file, run with java -jar.
//
// Tools that create fat JARs:
//   maven-shade-plugin    — Maven
//   maven-assembly-plugin — Maven (alternative)
//   shadow plugin         — Gradle
//   spring-boot-maven-plugin — Spring Boot (creates a layered fat JAR)

public class FatJarDemo {

    public static void main(String[] args) {
        System.out.println("Fat JAR (Uber JAR) Reference");
        System.out.println("============================");

        System.out.println("\nRegular JAR vs Fat JAR:");
        System.out.println("  Regular JAR: contains only your compiled classes");
        System.out.println("    → requires all dependencies on the classpath at runtime");
        System.out.println("    → java -cp app.jar:lib/gson.jar:lib/slf4j.jar com.example.Main");
        System.out.println();
        System.out.println("  Fat JAR: contains your classes + all dependency classes");
        System.out.println("    → self-contained, no external classpath needed");
        System.out.println("    → java -jar app-fat.jar");

        System.out.println("\nmaven-shade-plugin configuration:");
        System.out.println("""
            <plugin>
              <groupId>org.apache.maven.plugins</groupId>
              <artifactId>maven-shade-plugin</artifactId>
              <version>3.5.0</version>
              <executions>
                <execution>
                  <phase>package</phase>
                  <goals><goal>shade</goal></goals>
                  <configuration>
                    <createDependencyReducedPom>false</createDependencyReducedPom>
                    <transformers>
                      <transformer implementation=
                        "org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                        <mainClass>com.example.Main</mainClass>
                      </transformer>
                      <!-- Merge service files (needed for SLF4J, JDBC drivers, etc.) -->
                      <transformer implementation=
                        "org.apache.maven.plugins.shade.resource.ServicesResourceTransformer"/>
                    </transformers>
                  </configuration>
                </execution>
              </executions>
            </plugin>
            """);

        System.out.println("After mvn package, two JARs are created:");
        System.out.println("  target/my-app-1.0.0.jar         — original (thin)");
        System.out.println("  target/my-app-1.0.0-shaded.jar  — fat JAR");
        System.out.println("\nRun the fat JAR:");
        System.out.println("  java -jar target/my-app-1.0.0-shaded.jar");
    }
}
