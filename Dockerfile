# Build stage: compile and package the application
FROM eclipse-temurin:25-jdk AS builder

WORKDIR /app

# Copy project files
COPY pom.xml .
COPY mvnw .
COPY mvnw.cmd .
COPY .mvn .mvn
COPY src src

# Build the application using Maven wrapper
RUN ./mvnw clean package

# Runtime stage: run the application
FROM eclipse-temurin:25-jre

RUN apt update && apt install curl -y

WORKDIR /pokedex

# Copy the JAR from the builder stage
COPY --from=builder /app/target/pokedex-*.jar pokedex.jar

# Expose port 5000 for the application, customize this variable as needed.
ENV SERVER_PORT=5000
EXPOSE ${SERVER_PORT}

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD curl -f http://localhost:${SERVER_PORT}/actuator/health || exit 1

# Run the application with port 5000 configured via environment variable
ENTRYPOINT ["java", "-jar", "pokedex.jar"]
CMD ["--server.port=${SERVER_PORT}"]
