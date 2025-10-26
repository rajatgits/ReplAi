# Use OpenJDK 25 base image
FROM openjdk:25-jdk-slim

# Set maintainer label
LABEL maintainer="rajatrajemails@gmail.com"

# Set working directory
WORKDIR /app

# Copy the JAR file to the container
COPY target/*.jar replai-0.0.1-SNAPSHOT.jar

# Expose the port your Spring Boot app runs on
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "replai-0.0.1-SNAPSHOT.jar"]