// DockerComposeDemo.java — 10-Build-And-Deploy/02-Docker
// Concept: Docker Compose for multi-container applications
// Module: 10-Build-And-Deploy
//
// Docker Compose defines and runs multi-container applications.
// A docker-compose.yml file describes all services, networks, and volumes.
// One command (docker compose up) starts everything.

public class DockerComposeDemo {

    public static void main(String[] args) {
        System.out.println("Docker Compose Reference");
        System.out.println("========================");

        System.out.println("\nExample docker-compose.yml for a Java app + PostgreSQL:");
        System.out.println("""
            version: '3.9'

            services:
              app:
                build: .                          # build from local Dockerfile
                ports:
                  - "8080:8080"                   # host:container
                environment:
                  - DB_HOST=db                    # 'db' resolves to the db service
                  - DB_PORT=5432
                  - DB_NAME=myapp
                  - DB_USER=admin
                  - DB_PASS=secret
                depends_on:
                  db:
                    condition: service_healthy    # wait for DB health check

              db:
                image: postgres:15-alpine
                environment:
                  POSTGRES_DB: myapp
                  POSTGRES_USER: admin
                  POSTGRES_PASSWORD: secret
                volumes:
                  - pgdata:/var/lib/postgresql/data  # persist data across restarts
                healthcheck:
                  test: ["CMD-SHELL", "pg_isready -U admin"]
                  interval: 5s
                  timeout: 5s
                  retries: 5

            volumes:
              pgdata:                             # named volume — managed by Docker
            """);

        System.out.println("Docker Compose commands:");
        String[][] commands = {
            {"docker compose up",          "start all services (foreground)"},
            {"docker compose up -d",       "start all services (detached/background)"},
            {"docker compose down",        "stop and remove containers"},
            {"docker compose down -v",     "also remove volumes (deletes DB data)"},
            {"docker compose logs -f app", "follow logs for the 'app' service"},
            {"docker compose ps",          "list service status"},
            {"docker compose exec app sh", "open a shell in the running 'app' container"},
        };
        for (String[] cmd : commands) {
            System.out.printf("  %-40s — %s%n", cmd[0], cmd[1]);
        }
    }
}
