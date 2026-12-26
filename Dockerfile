# Etapa 1: construir la aplicación con Maven
FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copiar primero las dependencias
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copiar el código fuente
COPY src ./src

# Generar el JAR
RUN mvn clean package -DskipTests

# Etapa 2: ejecutar la aplicación
FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/target/weather-api-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]