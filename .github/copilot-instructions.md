<!-- .github/copilot-instructions.md
     Purpose: concise, actionable guidance for AI coding agents working on this repo.
-->

# Copilot / AI Agent Instructions — truelayer-pokedex

Keep this short and actionable. Refer to the listed files for examples.

- **Big picture:** This is a single-module Spring Boot application (see `src/main/java/me/alessandropetrozzelli/truelayer/pokedex`). It exposes a tiny REST API (`GreetingController`) and uses a Java `record` as a DTO (`Greeting`). The application is bootstrapped by `DemoApplication` and uses Spring Boot 4.

- **Build & test (must use wrapper):** Always use the Maven wrapper included in the repo.
  - Run tests: `./mvnw test`
  - Full build: `./mvnw clean build`
  - Run locally: `./mvnw spring-boot:run` or `java -jar target/pokedex-0.0.1-SNAPSHOT.jar` after a package build.

- **Debugging:** The Maven config configures the Spring Boot plugin JVM args to expose a debugger on port `5005` (see `pom.xml` plugin configuration). To attach a debugger, run the app with the wrapper and connect to `localhost:5005`.

- **Where to change code:** Put Java sources under `src/main/java/me/alessandropetrozzelli/truelayer/pokedex`. Controllers live beside the application class; follow existing packaging.

- **Patterns & conventions in this repo (concrete):**
  - DTOs: use Java `record` for simple immutable DTOs (example: `Greeting` in `Greeting.java`).
  - Web layer: use `@RestController` and simple `@GetMapping` handlers that return DTOs directly (example: `GreetingController#greeting`).
  - Thread-safety: small concurrency primitives are used where needed (e.g. `AtomicLong` counter in `GreetingController`).

- **Architectural notes / docs:** The repository includes ADRs under `doc/adr/` and a PDF with the challenge in `doc/TrueLayer-_Software_Engineering_Challenge.pdf`. Consult ADRs before making changes that affect architecture or requirements.

- **Project-specific gotchas:**
  - Use the included `./mvnw` wrapper — the project enforces versions via the POM (see `maven-enforcer-plugin` in `pom.xml`).
  - Java version is set to 25 in `pom.xml` (`<java.version>25</java.version>`). Match the execution environment or use the devcontainer to get the correct JDK.
  - The project uses Maven (see `./mvnw`); prefer commands in `pom.xml` and this repo's docs.

- **Testing & CI hints:** Tests are standard Spring Boot tests (JUnit 5 via `spring-boot-starter-test`). Keep tests focused and lightweight — there is currently a single smoke test (`DemoApplicationTests`).

- **What to change in PRs:** Keep changes small and focused. Update or add an ADR if the change introduces a new architectural decision. Run `./mvnw test` and `./mvnw clean build` before proposing changes.

- **Files worth inspecting when asked about behavior:**
  - `pom.xml` — build, plugins, Java version, debug JVM args
  - `src/main/java/.../DemoApplication.java` — app entrypoint
  - `src/main/java/.../GreetingController.java` — example controller
  - `src/main/java/.../Greeting.java` — example DTO pattern
  - `doc/adr/` and `doc/TrueLayer_Software_Engineering_Challenge.pdf` — requirements and decisions

- **If you need more context from humans:** Ask a short question referring to the ADR filename or the controller/endpoint you plan to change (for example: "I plan to add a POST /pokemon endpoint — does this conflict with ADR 0001?").

If anything here is unclear or you want me to include more examples (code snippets, common PR checklist, or development container notes), tell me which area to expand.
