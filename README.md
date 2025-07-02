# Auto Financial Web Application

## Overview

**Auto** is a Spring Boot-based web application designed to manage financial accounts. This project demonstrates a complete web application stack, including:

* Spring Boot 4.0.2 backend
* H2 in-memory database for easy testing
* REST APIs and MVC endpoints
* Thymeleaf front-end templates
* Automated testing with JUnit 5 and Mockito

The project is also fully integrated with automation scripts for testing functionality, reliability, and performance.

---

## Features

* **Account Management:** Create, read, and manage financial accounts.
* **In-memory Database:** H2 database is used for quick testing and development.
* **REST APIs:** Access account data programmatically.
* **MVC Frontend:** User-friendly web interface using Thymeleaf templates.
* **Unit and Integration Tests:** Ensures correctness and stability.
* **Automated Data Loader:** Sample data preloaded on application startup.

---

## Requirements

* Java 21
* Maven 3.8+
* Spring Boot 4.0.2
* Browser for front-end access (Chrome, Firefox, etc.)

---

## Installation

1. **Clone the repository:**

```bash
git clone <repository-url>
cd app-web-automation-test
```

2. **Build the project:**

```bash
./mvnw clean install
```

3. **Run the application:**

```bash
./mvnw spring-boot:run
```

or skip tests:

```bash
./mvnw spring-boot:run -DskipTests
```

4. **Stop the application:**

To stop the Spring Boot application running on port 8080:

```bash
# Kill the process listening on port 8080
lsof -i :8080 | grep java | awk '{print $2}' | xargs kill -9

# Or forcefully kill all Maven/Java processes
pkill -9 -f "spring-boot:run"

# Or on Windows
taskkill /IM java.exe /F
```

5. **Access the application:**

* Frontend: `http://localhost:8080/`
* Health: `http://localhost:8080/actuator/health`
* H2 Console: `http://localhost:8080/h2-console`
* Swagger UI: `http://localhost:8080/swagger-ui/index.html`
* OpenAPI Docs: `http://localhost:8080/v3/api-docs`

  * JDBC URL: `jdbc:h2:mem:testdb`
  * Username: `sa`
  * Password: (leave blank)

---

## API Endpoints

### REST API - Account Management

**Base URL:** `http://localhost:8080/api/accounts`

#### 1. Get All Accounts
```http
GET /api/accounts
```
**Response:** List of all accounts
```json
[
  {
    "id": 1,
    "name": "Alice",
    "type": "Savings",
    "balance": 5000.0
  },
  {
    "id": 2,
    "name": "Bob",
    "type": "Checking",
    "balance": 2000.0
  }
]
```

#### 2. Get Account by ID
```http
GET /api/accounts/{id}
```
**Example:** `GET /api/accounts/1`

**Response:**
```json
{
  "id": 1,
  "name": "Alice",
  "type": "Savings",
  "balance": 5000.0
}
```

#### 3. Create New Account
```http
POST /api/accounts
Content-Type: application/json

{
  "name": "David",
  "type": "Savings",
  "balance": 4000.0
}

```

### Health Endpoint
The application exposes a health check via Spring Boot Actuator:

```http
GET /actuator/health
```

**Response:**
```json
{
  "status": "UP"
}
```

**Response:**
```json
{
  "id": 3,
  "name": "David",
  "type": "Savings",
  "balance": 4000.0
}
```

### Web UI Endpoints

#### 1. Home Page (Account List)
```http
GET /
```
Displays all accounts in a Thymeleaf template

#### 2. Add Account Form
```http
GET /add
```
Shows the form to create a new account

#### 3. Submit Account Form
```http
POST /add
Content-Type: application/x-www-form-urlencoded

name=David&type=Savings&balance=4000.0
```
Redirects to `/` after successful submission

### Admin Endpoints

#### 1. H2 Database Console
```http
GET /h2-console
```
Web-based SQL console for the in-memory H2 database

#### 2. Swagger UI Documentation
```http
GET /swagger-ui/index.html
```
Interactive API documentation and testing interface

#### 3. OpenAPI JSON Schema
```http
GET /v3/api-docs
```
Machine-readable API documentation in OpenAPI format

---

## Project Structure

```
src/
 ├─ main/
 │   ├─ java/org/web/auto/
 │   │   ├─ controller/       # REST and MVC controllers
 │   │   ├─ model/            # JPA entities (Account.java)
 │   │   ├─ repository/       # Spring Data JPA repositories
 │   │   ├─ service/          # Business logic services
 │   │   └─ DataLoader.java   # Preload sample data
 │   └─ resources/
 │       ├─ application.yml   # Spring Boot configuration
 │       └─ templates/        # Thymeleaf HTML templates
 └─ test/
     └─ java/org/web/auto/    # Unit and integration tests
```

---

## Running Tests

The project includes comprehensive **unit tests** and **integration tests** with 100% pass rate:

### Run All Tests

```bash
./mvnw test
```

### Run Specific Test Class

```bash
./mvnw test -Dtest=AccountControllerIntegrationTest
./mvnw test -Dtest=WebControllerIntegrationTest
./mvnw test -Dtest=AccountServiceTest
./mvnw test -Dtest=AutoApplicationTests
```

### Run Tests Quietly (Minimal Output)

```bash
./mvnw test -q
```

### Run Tests with Coverage (JaCoCo)

```bash
./mvnw test jacoco:report
```
./mvnw surefire-report:report



After running the above command, open the coverage report:

```bash
open target/site/jacoco/index.html
```

The JaCoCo report includes:
- **index.html** - Overall coverage summary
- **jacoco.xml** - Machine-readable coverage data
- **jacoco.csv** - CSV format coverage metrics
- **Per-package reports** - Detailed coverage for each package (org.web.auto.controller, org.web.auto.service, etc.)

### Test Structure

The test suite includes:

* **AccountControllerIntegrationTest** (5 tests)
  - Tests for getting all accounts
  - Tests for retrieving accounts by ID
  - Tests for creating new accounts
  - Tests for account type and balance validation

* **WebControllerIntegrationTest** (4 tests)
  - Tests for web controller account access
  - Tests for adding accounts via web interface
  - Tests for account retrieval and persistence
  - Tests for default data loading

* **AccountServiceTest** (3 tests)
  - Unit tests for service layer methods
  - Tests for repository mocking
  - Tests for business logic validation

* **AutoApplicationTests** (3 tests)
  - Tests for application context loading
  - Tests for required beans existence
  - Tests for data loader initialization

**Total Tests:** 19 | **Passed:** 19 ✅ | **Failed:** 0

---

## Dependencies

Key dependencies:

* `spring-boot-starter-webmvc` – for MVC web application
* `spring-boot-starter-data-jpa` – for database access
* `h2` – in-memory database
* `spring-boot-starter-thymeleaf` – frontend templates
* `spring-boot-starter-test` – testing with JUnit 5 and Mockito

---

## Configuration

Example `application.yml`:

```yaml
spring:
  application:
    name: auto
  h2:
    console:
      enabled: true
      path: /h2-console
  datasource:
    url: jdbc:h2:mem:testdb
    driver-class-name: org.h2.Driver
    username: sa
    password:
```

---

## Contribution

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature/your-feature`
3. Commit your changes: `git commit -m "Add some feature"`
4. Push to the branch: `git push origin feature/your-feature`
5. Open a Pull Request.

---