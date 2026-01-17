# Step 1: Use Java 17
FROM eclipse-temurin:17-jdk

# Step 2: Set working directory
WORKDIR /app

# Step 3: Copy everything
COPY . .

# Step 4: Build the Spring Boot app
RUN ./mvnw clean package -DskipTests

# Step 5: Run the app
CMD ["java", "-jar", "target/*.jar"]
