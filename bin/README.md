# ConnectSphere – Enterprise Social Media Platform

![ConnectSphere Logo](src/main/resources/static/images/default-cover.svg)

> **Connect &bull; Share &bull; Engage**  
> An enterprise-grade social networking application built with **Java 21**, **Spring Boot 3.3.x**, **Spring Data JPA**, **Spring Security**, **JSP/JSTL**, **Bootstrap 5**, and **MySQL 8**.

---

## Technical Features Overview

- **User Authentication & Authorization**: Form-based authentication, BCrypt password hashing, session management, Role-Based Access Control (RBAC with `ROLE_USER` & `ROLE_ADMIN`), CSRF protection, and audit logging.
- **User Profile Management**: Profiles, avatars, cover photos, bio updates, password change, follower/following relationships.
- **Content Creation & Timeline Feed**: Post creation with image uploads, paginated news feed, post moderation, author controls.
- **Social Interactivity**: Real-time AJAX like toggling, post commenting, instant direct messaging between users, and unread notification badges.
- **Unified Search**: Unified user and post search functionality.
- **Administrator Portal**: Analytical dashboard with platform metrics, user status toggling, account locking, post moderation, and audit logs.
- **Enterprise Engineering Standards**: Layered architecture (Controller -> Service -> Repository -> Entity), DTO pattern, custom mappers, global exception handling, transaction management, HikariCP pool, Logback logging.

---

## Tech Stack & Architecture

| Layer | Technology |
| :--- | :--- |
| **Language** | Java 21 LTS |
| **Framework** | Spring Boot 3.3.2 |
| **Security** | Spring Security 6 (Form Login, CSRF, BCrypt) |
| **Persistence** | Spring Data JPA, Hibernate 6 |
| **Database** | MySQL 8.0 (H2 fallback for instant testing) |
| **Presentation** | JSP, JSTL 3.0, HTML5, CSS3, Bootstrap 5.3, JavaScript |
| **Build & Tooling** | Apache Maven 3.9+, Docker, Eclipse / IntelliJ |
| **Testing** | JUnit 5, Mockito, Spring Security Test |

---

## Getting Started & Running Locally

### Option 1: Run with Embedded H2 Fallback (No MySQL Setup Needed)

1. Clone or import the project into your IDE (Eclipse or IntelliJ IDEA).
2. Open terminal in the project root:
   ```bash
   mvn clean spring-boot:run
   ```
3. Open your browser and navigate to:
   `http://localhost:8080`

### Option 2: Run with MySQL 8

1. Ensure MySQL server is running on `localhost:3306`.
2. Create database `connectsphere_db` (or allow Spring Boot initialization to create it automatically).
3. Configure credentials in `src/main/resources/application-dev.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/connectsphere_db?createDatabaseIfNotExist=true
   spring.datasource.username=root
   spring.datasource.password=root
   ```
4. Run the application:
   ```bash
   mvn clean spring-boot:run
   ```

### Default Credentials

| User Type | Username | Password | Roles |
| :--- | :--- | :--- | :--- |
| **Administrator** | `admin` | `password123` | `ROLE_ADMIN`, `ROLE_USER` |
| **Standard User** | `john_doe` | `password123` | `ROLE_USER` |
| **Standard User** | `jane_smith` | `password123` | `ROLE_USER` |

---

## Docker Deployment

To spin up ConnectSphere along with a dedicated MySQL 8 database container using Docker Compose:

```bash
docker-compose up --build -d
```

Access the application at `http://localhost:8080`.

---

## Project Structure

```text
connectsphere/
├── src/
│   ├── main/
│   │   ├── java/com/connectsphere/
│   │   │   ├── config/
│   │   │   ├── constants/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── enums/
│   │   │   ├── exception/
│   │   │   ├── mapper/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   ├── service/
│   │   │   └── util/
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       ├── application-prod.properties
│   │       ├── schema.sql
│   │       ├── data.sql
│   │       └── static/ & WEB-INF/jsp/
│   └── test/
├── docs/
│   ├── api-docs.md
│   ├── Postman_Collection.json
│   └── diagrams/
├── Dockerfile
├── docker-compose.yml
└── pom.xml
```

---

## Documentation & Diagrams

Complete architecture diagrams (Mermaid format), API documentation, and Postman Collections are located under the `/docs/` directory:
- [API Documentation](docs/api-docs.md)
- [Postman Collection](docs/Postman_Collection.json)
- [UML Diagrams](docs/diagrams/UML_DIAGRAMS.md)

---

## License

This project is licensed under the [MIT License](LICENSE).
