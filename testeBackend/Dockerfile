# Stage 1: Build
FROM maven:3.9.12-eclipse-temurin-21 AS build
WORKDIR /app

# Copiar pom.xml e código-fonte
COPY pom.xml .
COPY src ./src

# Build do projeto (skip testes)
RUN mvn clean package -DskipTests

# Stage 2: Runtime leve
FROM eclipse-temurin:21
WORKDIR /app

# Copiar o jar da build
COPY --from=build /app/target/testeBackend-0.0.1-SNAPSHOT.jar app.jar

# Porta que o Spring Boot vai expor
EXPOSE 8080

# Comando para iniciar a aplicação
ENTRYPOINT ["java","-jar","app.jar"]