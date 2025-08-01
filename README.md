# 🌍 Translation Management Service

A scalable and secure Spring Boot REST API to manage multilingual translations for frontend apps, designed with performance and testability in mind.

---

Features

- 🔐 **JWT-based authentication**
- 🌐 **Multi-locale support** (`en`, `fr`, `es`, ...)
- 🏷️ Tag-based grouping (e.g., `mobile`, `desktop`)
- 🔍 Search translations by key, locale, content, or tag
- 📤 Export translations in JSON format for frontend usage
- 🚀 Command-line tool to bulk generate 100k+ translations
- 📦 Docker-ready setup
- 🔒 Secure endpoints (JWT, Swagger)
- 🧪 95%+ test coverage (Mockito, JUnit 5)
- 📘 Swagger UI with JWT support

---

Tech Stack

- Java 20
- Spring Boot 3.x
- Spring Security (JWT)
- Spring Data JPA (H2 or PostgreSQL)
- Swagger / OpenAPI 3
- JUnit 5 & Mockito

---

Setup Instructions

1. Clone the repository

```bash
git clone https://github.com/ghulamabbas360/translation-service.git
cd translation-service

2. Build the project

./mvnw clean install

3. Run the application

./mvnw spring-boot:run

Server will start on http://localhost:8080.
🔐 Authentication
➤ Login to get JWT token:

POST /api/auth/login
Body:

{
  "username": "user",
  "password": "password"
}

Response:

{
  "token": "<JWT_TOKEN>"
}

➤ Use this token in Swagger UI:

    Go to http://localhost:8080/swagger-ui.html

    Click Authorize

    Paste the token (without Bearer prefix)

📤 Export Endpoint

    GET /api/translations/export
    Returns:

{
  "en": {
    "greeting": "Hello",
    ...
  },
  "fr": {
    "greeting": "Bonjour",
    ...
  }
}

🧪 Tests

Run unit tests:

./mvnw test

To generate test coverage report:

./mvnw clean verify

View the HTML report at:
target/site/jacoco/index.html
🏗️ Generate 100k+ Records

Populate DB with mock data for scalability tests:

curl -X POST http://localhost:8080/api/dev/populate

(Only available in dev mode)
🧩 Design Overview

    Layered architecture:

        controller: Handles REST requests

        service: Business logic

        repository: Data access

    SOLID principles: Code is modular and testable

    Custom search: Implemented using native SQL with optional parameters

    JWT Authentication: Stateless and secure token-based login

    OpenAPI: Documented and testable API with Swagger UI

🐳 Docker Support (optional)

To run with Docker:

docker build -t translation-service .
docker run -p 8080:8080 translation-service