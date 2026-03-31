# Challenge: Build & Deploy

**Topic**: Maven, JAR files, Docker, and the full build-to-ship pipeline.

---

## 🟢 Beginner — Fix the Broken JAR

### Problem Statement

You built your Java app with `mvn package`. It produced `myapp.jar` in the `target/` folder.
You run it: `java -jar myapp.jar`

**ERROR**: `no main manifest attribute, in myapp.jar`

Your task is to fix the `pom.xml` so the JAR is executable.

### Starter Code

```xml
<build>
    <plugins>
        <plugin>
            <groupId>org.apache.maven.plugins</groupId>
            <artifactId>maven-compiler-plugin</artifactId>
            <version>3.8.1</version>
            <configuration>
                <source>17</source>
                <target>17</target>
            </configuration>
        </plugin>
        <!-- TODO: add a plugin that sets Main-Class in the manifest -->
    </plugins>
</build>
```

### Acceptance Criteria

1. You can explain why the error occurs (missing `Main-Class` in `MANIFEST.MF`).
2. You add the `maven-jar-plugin` (or `maven-shade-plugin`) configuration that sets `Main-Class` to your entry-point class.
3. After running `mvn clean package`, the command `java -jar target/myapp.jar` starts the application without error.
4. You can describe what `META-INF/MANIFEST.MF` is and where it lives inside the JAR.

---

## 🟡 Intermediate — Build an Uber-JAR with Dependencies

### Problem Statement

Your app depends on the `gson` library for JSON parsing. When you run the plain JAR on another machine, it crashes with `ClassNotFoundException: com.google.gson.Gson` because the dependency isn't bundled.

Your task is to configure the **Maven Shade Plugin** to produce an uber-JAR that includes all dependencies, then verify it runs standalone.

### Acceptance Criteria

1. Add the `gson` dependency to `pom.xml` with `compile` scope.
2. Configure the `maven-shade-plugin` to run during the `package` phase and set the correct `Main-Class`.
3. Running `java -jar target/myapp-shaded.jar` on a machine with only the JRE (no Maven, no local `.m2`) works correctly.
4. Use `jar tf target/myapp-shaded.jar | grep gson` to confirm Gson classes are bundled inside.
5. Write a brief comment in `pom.xml` explaining the trade-off: uber-JAR convenience vs. larger file size.

<details>
<summary>Hint</summary>

The Maven Shade Plugin needs an `<execution>` block bound to the `package` phase with the `shade` goal. Inside `<configuration>`, use a `ManifestResourceTransformer` to inject `Main-Class`. The resulting JAR will be in `target/` with a `-shaded` suffix (or you can rename it via `<finalName>`).

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-shade-plugin</artifactId>
    <version>3.5.0</version>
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
```

</details>

---

## 🔴 Advanced — Containerize with a Multi-Stage Docker Build

### Problem Statement

Your team wants to ship the app as a Docker image. The requirements are strict:

1. The final image must be **under 250 MB** (use a JRE base, not a JDK).
2. The build must happen **inside Docker** — no pre-built JARs committed to the repo.
3. The container must expose port `8080` and accept a `--port` argument to override it.
4. The image must be tagged `myapp:1.0`.

This challenge combines Maven (from this module) with your knowledge of interfaces and method design from earlier modules (02-OOP-Fundamentals) to structure the app cleanly before containerizing it.

### Acceptance Criteria

1. Write a `Dockerfile` with two stages: Stage 1 uses `eclipse-temurin:17-jdk` to run `mvn clean package`; Stage 2 uses `eclipse-temurin:17-jre` and copies only the JAR.
2. `docker build -t myapp:1.0 .` completes without error.
3. `docker run -p 8080:8080 myapp:1.0` starts the app and prints a startup message.
4. `docker run myapp:1.0 --port 9090` overrides the default port (use `CMD` for the default, `ENTRYPOINT` for the fixed executable).
5. `docker images myapp` shows the image size is under 250 MB.
6. Add a `.dockerignore` file that excludes `target/`, `.git/`, and `*.md` to keep the build context small.
7. In a comment at the top of the `Dockerfile`, explain why the two-stage approach is used instead of a single `FROM eclipse-temurin:17-jdk` stage.

<details>
<summary>Hint</summary>

Structure your `Dockerfile` like this:

```dockerfile
# Stage 1: compile — uses the full JDK (~400 MB)
FROM eclipse-temurin:17-jdk AS builder
WORKDIR /app
COPY pom.xml .
# Download dependencies first (layer caching — only re-runs if pom.xml changes)
RUN mvn dependency:go-offline -q
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: run — uses only the JRE (~200 MB)
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/myapp-shaded.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
CMD ["--port", "8080"]
```

For `.dockerignore`:
```
target/
.git/
*.md
*.class
```

The key insight: `ENTRYPOINT` is the fixed command; `CMD` provides default arguments that `docker run` can override. Running `docker run myapp:1.0 --port 9090` replaces `CMD` but keeps `ENTRYPOINT`.

</details>
