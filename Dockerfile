# Dockerfile for Jira Backend
FROM eclipse-temurin:21-jdk-alpine

WORKDIR /app

# Copy Maven wrapper and pom
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# Copy source
COPY src src

# Build
RUN ./mvnw clean package -DskipTests

# Run
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "target/jira-backend-1.0.0.jar"]
