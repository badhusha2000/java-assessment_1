# Spring Boot Exercise – H2 & OpenFeign

A clean, modular **Spring Boot 3** application built with **Java 17** and **Maven**, demonstrating best practices such as:
- RESTful APIs with multiple HTTP methods (Users & Orders)
- **External API Integration via Spring Cloud OpenFeign**
- Pagination & searching
- Aspect-Oriented logging (request & response)
- H2 in-memory database (default)
- Global Exception Handling
- Unit & integration testing (Mockito, MockMvc)

---

## 🧰 Tech Stack

- **Java**: 17
- **Spring Boot**: 3.3.x
- **Build Tool**: Maven
- **Database**: H2 (In-Memory)
    - Default profile: `h2`
- **ORM**: Spring Data JPA (Hibernate)
- **HTTP Client**: Spring Cloud OpenFeign (Declarative REST Client)
- **AOP**: AspectJ
- **Testing**: JUnit 5, Mockito, MockMvc

---

## 🚀 Getting Started

### Prerequisites
- JDK 17 installed
- Maven installed (or use `./mvnw`)

### 1. Build the project
```bash
mvn clean install
```

### 2. Run the application
The application runs on port `8080` by default and uses the **H2** profile.
```bash
mvn spring-boot:run
```

### 3. Access Database Console
- **URL**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:testdb`
- **User**: `sa`
- **Password**: `password`

---

## 🔌 API Documentation

### 👤 User Management (`/users`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/users` | Create a new user (Validates name & email) |
| `GET` | `/users/{id}` | Get user by ID |
| `PUT` | `/users/{id}` | Update user details |
| `DELETE` | `/users/{id}` | Delete a user |
| `GET` | `/users/search` | Search users by name (supports pagination) |

### 📦 Order Management (`/orders`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/orders` | Create an order for a user |
| `GET` | `/orders/user` | Get all orders by user name (Query param: `name`) |

### 🌐 External API (JSONPlaceholder via Feign) (`/external/jsonplaceholder`)

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `GET` | `/external/jsonplaceholder/posts` | Get all posts |
| `GET` | `/external/jsonplaceholder/posts/{id}` | Get post by ID |
| `GET` | `/external/jsonplaceholder/posts/{id}/comments` | Get comments for a post |
| `GET` | `/external/jsonplaceholder/users/{id}` | Get external user details by ID |

---

## 🧪 Testing

Run all unit and integration tests:
```bash
mvn clean test
```

### Test Coverage
- **Unit Tests**: Services (User, Order, JsonPlaceholder) are tested using **Mockito**.
- **Integration Tests**: Controllers and Repositories are tested using **MockMvc** and **H2**.

---

## 📂 Project Structure
```
src/main/java/com/example/demo
├── client       # Feign Clients
├── config       # Configuration (Feign, etc.)
├── controller   # REST Controllers
├── dto          # Data Transfer Objects
├── entity       # JPA Entities
├── exception    # Global Exception Handling
├── repository   # JPA Repositories
├── service      # Business Logic
└── aspect       # AOP Logging
```
