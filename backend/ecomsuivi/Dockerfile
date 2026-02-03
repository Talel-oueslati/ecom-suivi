# 1️⃣ Use Java 17
FROM eclipse-temurin:17-jdk-alpine

# 2️⃣ Set working directory
WORKDIR /app

# 3️⃣ Copy Maven wrapper and pom
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# 4️⃣ Download dependencies (cache layer)
RUN chmod +x mvnw && ./mvnw dependency:go-offline

# 5️⃣ Copy source code
COPY src src

# 6️⃣ Build the app
RUN ./mvnw clean package -DskipTests

# 7️⃣ Run the jar
EXPOSE 8080
CMD ["java", "-jar", "target/ecomsuivi-0.0.1-SNAPSHOT.jar"]
