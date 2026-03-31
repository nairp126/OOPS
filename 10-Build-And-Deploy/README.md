# 10-Build-And-Deploy: Ship It

Writing code is only half the battle. Delivering it to users is the other half.
This module covers how to **Package** your code (Maven, JAR) and **Ship** it (Docker).

---

## ⚡ Quick Reference

- **Maven** automates dependency management and builds via `pom.xml` — no more manual `.jar` downloads.
- A **JAR** is a ZIP of your compiled `.class` files; the `MANIFEST.MF` tells Java which class is the entry point.
- **Docker** packages your app + its runtime into a portable container — eliminating "works on my machine" forever.
- **Multi-stage Docker builds** use a heavy JDK image to compile and a tiny JRE image to run, keeping the final image small.
- **`mvn package`** builds the JAR; **`mvn install`** also copies it to your local `~/.m2` repo for other projects to use.

---

## 🎓 Concepts & Analogies

### 1. Maven — *The Project Manager*

**Analogy**: Maven is like a **restaurant supply chain manager**. You write a menu (`pom.xml`) listing the ingredients you need (dependencies like JUnit, Mockito). Maven goes to the warehouse (`Maven Central`) and fetches exactly the right items in the right quantities — you never have to shop manually.

**Key concepts**:
- `pom.xml` — the project manifest: declares dependencies, plugins, and build lifecycle.
- **Dependency scope**: `compile` (always on classpath), `test` (only during tests), `provided` (supplied by the server at runtime).
- **Build lifecycle phases**: `validate` → `compile` → `test` → `package` → `install` → `deploy`.
- `mvn clean package` — deletes old build artifacts and produces a fresh JAR in `target/`.

```xml
<!-- Declare a dependency in pom.xml -->
<dependency>
    <groupId>org.junit.jupiter</groupId>
    <artifactId>junit-jupiter</artifactId>
    <version>5.10.0</version>
    <scope>test</scope>
</dependency>
```

---

### 2. JAR Files — *The Shipping Container*

**Analogy**: A JAR is like a **sealed shipping container**. All your compiled goods (`.class` files) are packed inside. The `MANIFEST.MF` is the **packing slip** taped to the outside — it tells the receiving dock (the JVM) which item is the main product (the entry-point class).

**Key concepts**:
- A plain JAR contains only your code; an **uber-JAR (fat JAR)** bundles your code *and* all dependencies into one file.
- The Maven Shade Plugin or Assembly Plugin creates uber-JARs for easy single-file deployment.
- Without `Main-Class` in the manifest, `java -jar myapp.jar` throws `no main manifest attribute`.

```
# MANIFEST.MF
Manifest-Version: 1.0
Main-Class: com.example.Main
```

---

### 3. Docker — *The Universal Shipping Box*

**Analogy**: Docker is like a **self-contained IKEA flat-pack** — everything needed to assemble and run your app (the JRE, the JAR, the config) is in one box. Anyone with Docker installed can open the box and run it identically, whether they're on a MacBook, a Linux server, or a cloud VM.

**Key concepts**:
- **Image**: A read-only blueprint (built from a `Dockerfile`).
- **Container**: A running instance of an image — like a process spawned from the blueprint.
- **Multi-stage build**: Stage 1 uses a full JDK to compile; Stage 2 copies only the JAR into a minimal JRE image. Result: a production image that's hundreds of MB smaller.
- `ENTRYPOINT ["java", "-jar", "app.jar"]` — the command Docker runs when the container starts.

```dockerfile
# Stage 1: build
FROM eclipse-temurin:17-jdk AS builder
WORKDIR /app
COPY . .
RUN ./mvnw clean package -DskipTests

# Stage 2: run
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=builder /app/target/app.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
```

---

## 📂 Code Walkthrough

| File | Concept | Description |
|------|---------|-------------|
| [pom.xml](./01-Maven/pom.xml) | **Maven Config** | Declares dependencies (JUnit, Mockito) and the Maven Shade Plugin to produce an uber-JAR with a correct manifest. |
| [MavenProjectDemo.java](./01-Maven/MavenProjectDemo.java) | **Maven Lifecycle** | Documents the 7 build lifecycle phases and common `mvn` commands. |
| [PomStructureDemo.java](./01-Maven/PomStructureDemo.java) | **pom.xml Sections** | Explains `<groupId>`, `<dependencies>`, `<plugins>`, dependency scopes, and version conventions. |
| [MavenPluginsDemo.java](./01-Maven/MavenPluginsDemo.java) | **Maven Plugins** | `maven-compiler-plugin`, `maven-surefire-plugin`, and `maven-shade-plugin` configurations. |
| [Dockerfile](./02-Docker/Dockerfile) | **Multi-Stage Container** | Stage 1 compiles with JDK 17; Stage 2 runs with a minimal JRE image, keeping the final image lean. |
| [DockerConceptsDemo.java](./02-Docker/DockerConceptsDemo.java) | **Docker Concepts** | Images, containers, Dockerfile syntax, and common `docker` commands. |
| [DockerComposeDemo.java](./02-Docker/DockerComposeDemo.java) | **Docker Compose** | Multi-container setup with a Java app + PostgreSQL, health checks, and named volumes. |
| [DockerBestPractices.java](./02-Docker/DockerBestPractices.java) | **Docker Best Practices** | Specific image tags, JRE vs JDK, JVM memory flags, layer caching, and non-root user. |
| [AppManifest.txt](./03-Jar/AppManifest.txt) | **JAR Manifest** | Shows the `Main-Class` attribute that tells `java -jar` where execution begins. |
| [JarManifestDemo.java](./03-Jar/JarManifestDemo.java) | **JAR & Manifest** | Reads `MANIFEST.MF` at runtime and documents `jar` CLI commands. |
| [ClasspathDemo.java](./03-Jar/ClasspathDemo.java) | **Classpath** | Prints the current classpath, class loader hierarchy, and common classpath errors. |
| [FatJarDemo.java](./03-Jar/FatJarDemo.java) | **Fat JAR** | Regular JAR vs fat JAR, `maven-shade-plugin` configuration, and `ServicesResourceTransformer`. |

---

## 🙋 Interview Bank

### Q1: What is the difference between `mvn package` and `mvn install`?

**Answer**: Both compile and test the code and produce a JAR in `target/`. The difference is what happens next:

- `mvn package` — stops after creating the JAR in `target/`. Nothing is shared with other local projects.
- `mvn install` — additionally copies the JAR into your local Maven repository (`~/.m2/repository`), making it available as a dependency for other projects on the same machine.

Use `install` when you're developing a shared library that other local projects depend on.

---

### Q2: Why do we use multi-stage Docker builds?

**Answer**: To keep the final production image as small as possible. The JDK (needed to compile) is ~400 MB; the JRE (needed only to run) is ~200 MB. In a multi-stage build, Stage 1 uses the full JDK to compile and package the app. Stage 2 starts fresh from a minimal JRE image and copies only the compiled JAR. The final image contains no compiler, no source code, and no build tools — just what's needed to run.

```dockerfile
FROM eclipse-temurin:17-jdk AS builder   # ~400 MB — compile here
RUN ./mvnw clean package
FROM eclipse-temurin:17-jre              # ~200 MB — run here
COPY --from=builder /app/target/app.jar app.jar
```

---

### Q3: What is an uber-JAR (fat JAR) and when would you use one?

**Answer**: An uber-JAR bundles your compiled code *and* all its dependencies into a single `.jar` file. Normally, a JAR contains only your classes; at runtime, the JVM needs all dependency JARs on the classpath too. An uber-JAR eliminates that requirement — you can deploy and run it with just `java -jar app.jar` anywhere Java is installed.

Use it for: standalone CLI tools, microservices, or any scenario where you want a single deployable artifact. The downside is a larger file size and potential class-name conflicts between dependencies.

```xml
<!-- Maven Shade Plugin produces an uber-JAR -->
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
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
```

---

### Q4: What happens if a JAR has no `Main-Class` in its manifest?

**Answer**: Running `java -jar myapp.jar` throws the error `no main manifest attribute, in myapp.jar`. The JVM reads `META-INF/MANIFEST.MF` inside the JAR to find the entry point. If the `Main-Class` attribute is absent or points to a non-existent class, execution cannot start. Fix it by configuring the Maven Jar Plugin or Shade Plugin to inject the correct `Main-Class` during the build.

---

### Q5: What is the difference between a Docker image and a Docker container?

**Answer**: An **image** is a static, read-only blueprint — like a class definition in Java. A **container** is a running instance of that image — like an object instantiated from the class. You can run many containers from the same image simultaneously, each isolated from the others.

| | Image | Container |
|---|---|---|
| State | Immutable, read-only | Mutable, running process |
| Analogy | Java class | Java object (instance) |
| Created by | `docker build` | `docker run` |
| Stored | In a registry (Docker Hub) | On the host machine |

---

### Q6: What is the difference between `CMD` and `ENTRYPOINT` in a Dockerfile?

**Answer**: Both define what runs when a container starts, but they behave differently when you pass extra arguments to `docker run`:

- `CMD` — provides default arguments that can be **overridden** by passing arguments to `docker run`. If you specify a command at `docker run`, `CMD` is ignored entirely.
- `ENTRYPOINT` — defines the **fixed executable** that always runs. Arguments passed to `docker run` are appended to the `ENTRYPOINT` command rather than replacing it.

Best practice: use `ENTRYPOINT` for the main executable (`java -jar app.jar`) and `CMD` for default arguments that users might want to override.

```dockerfile
ENTRYPOINT ["java", "-jar", "app.jar"]   # always runs java -jar app.jar
CMD ["--port", "8080"]                   # default arg; overridable at docker run
```

---

## 📋 Cheat Sheet

```bash
# Maven lifecycle commands
mvn clean          # delete target/ folder
mvn compile        # compile src/main/java
mvn test           # compile + run tests
mvn package        # compile + test + build JAR in target/
mvn install        # package + copy JAR to ~/.m2 repo
mvn clean package -DskipTests  # fast build, skip tests
```

```xml
<!-- pom.xml: set Java version -->
<properties>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
</properties>
```

```bash
# JAR commands
java -jar target/app.jar          # run executable JAR
jar tf target/app.jar             # list JAR contents
jar xf target/app.jar META-INF/   # extract manifest
```

```bash
# Docker commands
docker build -t myapp:1.0 .       # build image from Dockerfile
docker run -p 8080:8080 myapp:1.0 # run container, map port
docker ps                         # list running containers
docker stop <id>                  # stop a container
docker images                     # list local images
```
