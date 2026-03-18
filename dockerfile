# Build stage
FROM maven:3.9-eclipse-temurin-21 AS builder
WORKDIR /build
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests
# Runtime stage
FROM eclipse-temurin:21-jre
ARG CACHEBUST=1
WORKDIR /app
COPY --from=builder /build/target/quarkus-app/ /app/
EXPOSE 8084
ENTRYPOINT ["java", "-XX:+UseVirtualThreads", "-XX:+UseZGC", "-Xms256m", "-Xmx512m", "-jar", "quarkus-run.jar"]