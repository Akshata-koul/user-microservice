FROM openjdk:17-jdk-slim

WORKDIR /app

# Copy the JAR file
COPY target/user-microservice-1.0.0.jar app.jar

# Create non-root user
RUN groupadd -r spring && useradd -r -g spring spring
USER spring

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
