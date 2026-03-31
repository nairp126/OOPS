// DockerBestPractices.java — 10-Build-And-Deploy/02-Docker
// Concept: Docker best practices for Java applications
// Module: 10-Build-And-Deploy
//
// Common pitfalls and best practices when containerizing Java apps.

public class DockerBestPractices {

    public static void main(String[] args) {
        System.out.println("Docker Best Practices for Java");
        System.out.println("==============================");

        System.out.println("\n1. Use a specific base image tag (not 'latest')");
        System.out.println("   BAD:  FROM eclipse-temurin:latest");
        System.out.println("   GOOD: FROM eclipse-temurin:17.0.9_9-jre-alpine");
        System.out.println("   Why: 'latest' changes — your build becomes non-reproducible");

        System.out.println("\n2. Use JRE not JDK in production images");
        System.out.println("   BAD:  FROM eclipse-temurin:17-jdk-alpine  (~350MB)");
        System.out.println("   GOOD: FROM eclipse-temurin:17-jre-alpine  (~180MB)");
        System.out.println("   Why: JDK includes compiler tools not needed at runtime");

        System.out.println("\n3. Set JVM memory limits for containers");
        System.out.println("   ENTRYPOINT [\"java\",");
        System.out.println("     \"-XX:MaxRAMPercentage=75.0\",  # use 75% of container memory");
        System.out.println("     \"-XX:+UseContainerSupport\",   # respect cgroup limits");
        System.out.println("     \"-jar\", \"app.jar\"]");

        System.out.println("\n4. Layer your Dockerfile for better caching");
        System.out.println("   Copy pom.xml and download dependencies BEFORE copying source.");
        System.out.println("   Dependencies change rarely; source changes often.");
        System.out.println("   This way, the dependency layer is cached on most rebuilds.");

        System.out.println("\n5. Use .dockerignore to exclude unnecessary files");
        System.out.println("   .dockerignore contents:");
        System.out.println("     target/");
        System.out.println("     .git/");
        System.out.println("     *.md");
        System.out.println("     .env");

        System.out.println("\n6. Run as a non-root user");
        System.out.println("   RUN addgroup -S appgroup && adduser -S appuser -G appgroup");
        System.out.println("   USER appuser");
        System.out.println("   Why: reduces attack surface if the container is compromised");

        System.out.println("\n7. Health checks");
        System.out.println("   HEALTHCHECK --interval=30s --timeout=3s \\");
        System.out.println("     CMD wget -qO- http://localhost:8080/health || exit 1");
    }
}
