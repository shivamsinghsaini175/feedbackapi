#  Feedback API

A simple and robust RESTful API built with Spring Boot 3.5.2 and Java 21 for collecting and retrieving user feedback. This project demonstrates best practices in backend development using Spring Boot, PostgreSQL, and JUnit 5.

---

##  Tech Stack

| Layer         | Technology              |
|---------------|-------------------------|
| Language      | Java 21                 |
| Framework     | Spring Boot 3.5.2       |
| ORM           | Spring Data JPA         |
| Database      | PostgreSQL              |
| Validation    | Jakarta Bean Validation |
| Testing       | JUnit 5, Mockito        |
| Build Tool    | Maven                   |

---

##  Features

- **Submit Feedback** via `POST /feedback`
- **Retrieve All Feedback** via `GET /feedback`
- Input validation for `name`, `email`, and `message`
- Auto-generated `createdAt` timestamp
- Unit-tested service layer
- Clean, modular architecture

---

##  Getting Started

### Prerequisites

- Java 21
- Maven 3.8+
- PostgreSQL (port : 1800)

---

### Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE feedback_db;
```

---

###  Configure Application Properties

Update the credentials in:

`src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:1800/feedback_db
spring.datasource.username=your_db_username
spring.datasource.password=your_db_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

---

### 3️⃣ Build & Run

```bash
mvn clean install
mvn spring-boot:run
```

---

##  API Endpoints

### ➕ Submit Feedback

- **Method:** `POST`
- **URL:** `/feedback`
- **Content-Type:** `application/json`

#### Request Body

```json
{
  "name": "Shivam",
  "email": "Shivam@example.com",
  "message": "Excellent service. Very responsive."
}
```

#### Response

```json
{
  "id": 1,
  "name": "Shivamss",
  "email": "Shivamss@example.com",
  "message": "Excellent service. Very responsive.",
  "createdAt": "2025-07-24T12:34:56"
}
```

---

###  View All Feedback

- **Method:** `GET`
- **URL:** `/feedback`

#### Response

```json
[
  {
    "id": 1,
    "name": "Shivam",
    "email": "Shivam@example.com",
    "message": "Excellent service. Very responsive.",
    "createdAt": "2025-07-24T12:34:56"
  }
]
```

---

##  Running Tests

The project includes unit tests for the service layer using JUnit 5 and Mockito.

Run tests with:

```bash
mvn test
```

---

## Project Structure

```plaintext
src
├── main
│   ├── java
│   │   └── com.example.feedbackapi
│   │       ├── controller
│   │       ├── entity
│   │       ├── repository
│   │       └── service
│   └── resources
│       └── application.properties
└── test
    └── java
        └── com.example.feedbackapi.service
            └── FeedbackServiceTest.java
```

---

##  Author

**Shivam Singh Saini**

 Email : shivamsinghsaini175@example.com  


---

## ▶️ How to Run This Project

### Start the Server

```bash
mvn spring-boot:run
```

> Make sure PostgreSQL is running and properly configured in `application.properties`.

---

##  Run Unit Tests

```bash
mvn test
```

---

##  Sample API Requests (Insomnia / cURL)

### Submit Feedback (POST)

```bash
curl -X POST http://localhost:1801/feedback \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Shivam",
    "email": "shivam@example.com",
    "message": "Excellent support experience!"
}'
```

### Retrieve All Feedback (GET)

```bash
curl http://localhost:1801/feedback
```

