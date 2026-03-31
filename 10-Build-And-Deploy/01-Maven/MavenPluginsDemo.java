// MavenPluginsDemo.java — 10-Build-And-Deploy/01-Maven
// Concept: Key Maven plugins — compiler, surefire, shade, and spring-boot
// Module: 10-Build-And-Deploy
//
// Maven plugins extend the build lifecycle.  Each plugin has goals (tasks)
// that bind to lifecycle phases.  The most important plugins are:
//   maven-compiler-plugin  — controls Java version for compilation
//   maven-surefire-plugin  — runs unit tests
//   maven-shade-plugin     — creates a fat JAR (all dependencies bundled)
//   spring-boot-maven-plugin — creates an executable Spring Boot JAR

public class MavenPluginsDemo {

    public static void main(String[] args) {
        System.out.println("Key Maven Plugins Reference");
        System.out.println("===========================");

        System.out.println("\n1. maven-compiler-plugin");
        System.out.println("   Sets the Java source/target version:");
        System.out.println("""
               <plugin>
                 <groupId>org.apache.maven.plugins</groupId>
                 <artifactId>maven-compiler-plugin</artifactId>
                 <configuration>
                   <release>17</release>
                 </configuration>
               </plugin>
            """);

        System.out.println("2. maven-surefire-plugin");
        System.out.println("   Runs JUnit 5 tests during the 'test' phase:");
        System.out.println("""
               <plugin>
                 <artifactId>maven-surefire-plugin</artifactId>
                 <version>3.1.2</version>
               </plugin>
            """);

        System.out.println("3. maven-shade-plugin");
        System.out.println("   Creates a fat JAR with all dependencies bundled:");
        System.out.println("""
               <plugin>
                 <artifactId>maven-shade-plugin</artifactId>
                 <executions>
                   <execution>
                     <phase>package</phase>
                     <goals><goal>shade</goal></goals>
                     <configuration>
                       <transformers>
                         <transformer implementation=
                           "org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                           <mainClass>com.example.Main</mainClass>
                         </transformer>
                       </transformers>
                     </configuration>
                   </execution>
                 </executions>
               </plugin>
            """);

        System.out.println("Run the fat JAR:");
        System.out.println("  java -jar target/my-app-1.0.0-shaded.jar");
    }
}
