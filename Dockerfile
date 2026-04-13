# -------- BUILD STAGE --------
FROM maven:3.9.6-eclipse-temurin-21 AS builder

WORKDIR /app
COPY . .

# Run tests + generate Allure results + report
RUN mvn clean test package allure:report

# -------- RUNTIME STAGE --------
FROM eclipse-temurin:21-jdk

WORKDIR /app

# Copy jar
COPY --from=builder /app/target/orderbookVertX.jar app.jar

# Copy Allure report (IMPORTANT)
COPY --from=builder /app/target/site/allure-maven-plugin /app/allure-report

EXPOSE 9090

ENTRYPOINT ["java", "-jar", "app.jar"]