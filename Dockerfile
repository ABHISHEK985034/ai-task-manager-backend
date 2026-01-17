FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY . .

# Give permission to mvnw
RUN chmod +x mvnw

# Build the Spring Boot app
RUN ./mvnw clean package -DskipTests

# Run the app
CMD ["java", "-jar", "target/taskmanager-0.0.1-SNAPSHOT.jar"]

