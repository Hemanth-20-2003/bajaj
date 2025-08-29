# Bajaj Finserv Health Qualifier

Spring Boot application that:
1. Generates a webhook on startup
2. Solves SQL problems based on registration number
3. Submits the solution using JWT token

## Build Instructions

1. Make sure you have Java 17 and Maven installed
2. Run: `mvn clean package`
3. The JAR file will be created in `target/bajaj-finserv-health-1.0.0.jar`

## How it works

- On startup, the app sends a POST request to generate a webhook
- Based on the last two digits of REG12347 (47), it determines which question to solve
- Since 47 is odd, it solves Question 1 (Employee department salary analysis)
- The solution SQL query is submitted to the webhook URL with JWT authorization

## Features

- Uses RestTemplate for HTTP requests
- H2 in-memory database with sample data
- JPA repositories for data access
- CommandLineRunner for automatic execution on startup
- No controllers/endpoints - everything runs automatically
