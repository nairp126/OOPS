// DockerConceptsDemo.java — 10-Build-And-Deploy/02-Docker
// Concept: Docker concepts — images, containers, Dockerfile, and multi-stage builds
// Module: 10-Build-And-Deploy
//
// Docker packages your application and all its dependencies into a container —
// a lightweight, portable, self-sufficient unit that runs the same everywhere.
//
// Key concepts:
//   Image     — read-only template (like a class)
//   Container — running instance of an image (like an object)
//   Dockerfile — instructions to build an image
//   Registry  — storage for images (Docker Hub, ECR, GCR)

public class DockerConceptsDemo {

    public static void main(String[] args) {
        System.out.println("Docker Concepts for Java Applications");
        System.out.println("======================================");

        System.out.println("\nBasic Dockerfile for a Java app:");
        System.out.println("""
            # Use the official OpenJDK 17 image as the base
            FROM eclipse-temurin:17-jre-alpine

            # Set the working directory inside the container
            WORKDIR /app

            # Copy the JAR built by Maven into the container
            COPY target/my-app-1.0.0.jar app.jar

            # Expose the port the app listens on
            EXPOSE 8080

            # Command to run when the container starts
            ENTRYPOINT ["java", "-jar", "app.jar"]
            """);

        System.out.println("Multi-stage build (smaller final image):");
        System.out.println("""
            # Stage 1: Build
            FROM maven:3.9-eclipse-temurin-17 AS builder
            WORKDIR /build
            COPY pom.xml .
            RUN mvn dependency:go-offline          # cache dependencies
            COPY src ./src
            RUN mvn package -DskipTests

            # Stage 2: Runtime (only the JRE, not the full JDK + Maven)
            FROM eclipse-temurin:17-jre-alpine
            WORKDIR /app
            COPY --from=builder /build/target/my-app-1.0.0.jar app.jar
            EXPOSE 8080
            ENTRYPOINT ["java", "-jar", "app.jar"]
            """);

        System.out.println("Common Docker commands:");
        String[][] commands = {
            {"docker build -t my-app:1.0 .",        "build image from Dockerfile in current dir"},
            {"docker run -p 8080:8080 my-app:1.0",  "run container, map host:container port"},
            {"docker run -d my-app:1.0",             "run in detached (background) mode"},
            {"docker ps",                            "list running containers"},
            {"docker logs <container-id>",           "view container stdout/stderr"},
            {"docker stop <container-id>",           "gracefully stop a container"},
            {"docker push my-app:1.0",               "push image to registry"},
        };
        for (String[] cmd : commands) {
            System.out.printf("  %-45s — %s%n", cmd[0], cmd[1]);
        }
    }
}
