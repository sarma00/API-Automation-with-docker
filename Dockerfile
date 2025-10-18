# Use Maven with JDK 17
FROM maven:3.9.9-eclipse-temurin-17

# Set working directory
WORKDIR /app

# Copy pom.xml and download dependencies first for caching
COPY pom.xml .

# Download dependencies (no code yet)
RUN mvn clean install -DskipTests

# Copy rest of the project
COPY src ./src

# Run tests by default
CMD ["mvn", "test"]
