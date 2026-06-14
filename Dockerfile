# ===== Stage 1: Build =====
# Menggunakan image Maven dengan JDK 17 untuk compile dan package
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
# Copy pom.xml dulu (agar dependency di-cache jika pom tidak berubah)
COPY pom.xml .
# Copy source code
COPY src ./src
# Build JAR tanpa menjalankan test (test sudah dijalankan di pipeline)
RUN mvn clean package -DskipTests

# ===== Stage 2: Runtime =====
# Menggunakan JRE Alpine yang lebih ringan (tanpa Maven/JDK)
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
# Copy JAR hasil build dari stage sebelumnya
COPY --from=build /app/target/counter-app-1.0.0.jar app.jar
# Jalankan aplikasi
CMD ["java", "-jar", "app.jar"]
