# Stage 1: Build stage
FROM maven:3.8.5-openjdk-17 AS build
WORKDIR /app

# Copy pom.xml and source code
COPY pom.xml .
COPY src ./src

# Compile and package the application JAR
RUN mvn clean package -DskipTests

# Stage 2: Run stage
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Copy the generated JAR file from the build stage
COPY --from=build /app/target/mindplace-ai-0.0.1-SNAPSHOT.jar app.jar

# Fallback port configuration for Render
ENV PORT=10000
EXPOSE 10000

# Run the Spring Boot application, dynamically binding to Render's PORT variable
ENTRYPOINT ["sh", "-c", "java -jar app.jar --server.port=${PORT}"]
