# Ichigo Logistics — Corporate Website

Spring Boot corporate introduction website for **株式会社いちご物流 (ICHIGO LOGISTICS Co., Ltd.)**, a Japanese logistics company.

- **Codebase & identifiers**: English
- **Website UI & content**: Japanese (tailored for Japanese customers)

## Tech Stack

- Java 17
- Spring Boot 3.4.2 (`spring-boot-starter-web`, `spring-boot-starter-thymeleaf`)
- Maven
- HTML5 / CSS3 (Thymeleaf templates, no external frontend build step required)

## Pages

- `GET /` — Corporate home page (Hero mission, key metrics, philosophy & CEO message, core services, recent history, company overview, major hubs)
- `GET /about` — Company overview, key metrics, and regional hubs
- `GET /history` — Full corporate history timeline (2004–2026)

## Prerequisites & Running Locally

Ensure **JDK 17+** and **Maven 3.9+** are installed and available on your `PATH`.

```bash
# Run tests
mvn test

# Start the web server (http://localhost:8080)
mvn spring-boot:run
```
