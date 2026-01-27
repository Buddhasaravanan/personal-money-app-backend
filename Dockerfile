# Use Java 21 (since you use Java 21 locally)
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy all project files
COPY . .

# Build the application
RUN ./mvnw clean package -DskipTests

# Expose port (Render will map automatically)
EXPOSE 8081

# Run the jar
CMD ["java", "-jar", "target/financial-planner-0.0.1-SNAPSHOT.jar"]
