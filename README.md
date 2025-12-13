# Spring Boot Exercise – PostgreSQL & H2 (Profile-Based)

A clean, modular **Spring Boot 3** application built with **Java 17** and **Maven**, demonstrating best practices such as:
- RESTful APIs with multiple HTTP methods
- Pagination & search
- Aspect-Oriented logging (request & response)
- PostgreSQL integration
- H2 in-memory database (isolated via profiles)
- Flyway database migrations
- External API calls
- Unit & integration testing

---

## 🧰 Tech Stack

- **Java**: 17  
- **Spring Boot**: 3.x  
- **Build Tool**: Maven  
- **Databases**:
  - PostgreSQL (default / primary)
  - H2 (test & local lightweight environment)
- **ORM**: Spring Data JPA (Hibernate)
- **DB Migration**: Flyway
- **AOP**: AspectJ
- **HTTP Client**: WebClient
- **Testing**: JUnit 5, Mockito, Testcontainers

---

# 1. Run app
mvn spring-boot:run

# 2. Run with PostgreSQL
mvn spring-boot:run -Dspring-boot.run.profiles=postgresql


# 3. (Optional) Run with H2
mvn spring-boot:run -Dspring-boot.run.profiles=h2
