# Use an official OpenJDK 20 base image
FROM eclipse-temurin:20-jdk-jammy

# Set working directory in container
WORKDIR /app

# Copy the built JAR from target folder into container
COPY target/translation-service-0.0.1-SNAPSHOT.jar app.jar

# Expose port 8080
EXPOSE 8080

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]