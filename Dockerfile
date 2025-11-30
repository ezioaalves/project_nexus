# Stage 1: Build the application using Maven
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copy the Maven wrapper files
COPY project-nexus/mvnw .
COPY project-nexus/.mvn ./.mvn

# Copy the pom.xml and download dependencies to a cache layer
COPY project-nexus/pom.xml .
RUN ./mvnw dependency:go-offline -B

# Copy the rest of the application source code
COPY project-nexus/src ./src

# Build the application, skipping tests
RUN ./mvnw clean install -DskipTests

# Stage 2: Create the final, smaller runtime image
FROM eclipse-temurin:21-jre-jammy
WORKDIR /app

# Copy the application JAR from the build stage
COPY --from=build /app/target/project-nexus-0.0.1-SNAPSHOT.jar app.jar

# Expose the port the application runs on
EXPOSE 8080

# Command to run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
