# 🎓 Student Management System

A production-grade RESTful backend built with **Spring Boot 3**, **MySQL**, and **Spring Data JPA** — exposing 15+ API endpoints for complete CRUD operations on student records, plus search, analytics, and bulk operations. Includes a stunning dark-themed frontend UI.

---

## 📐 Architecture

```
student-management-system/
├── src/main/java/com/sms/studentms/
│   ├── controller/        → REST endpoints (StudentController)
│   ├── service/           → Service interface
│   ├── serviceImpl/       → Business logic (StudentServiceImpl)
│   ├── repository/        → Spring Data JPA (StudentRepository)
│   ├── model/             → JPA Entity (Student)
│   ├── dto/               → Request/Response DTOs (StudentDTO)
│   ├── response/          → Standardized ApiResponse, PagedResponse
│   ├── exception/         → Custom exceptions + Global handler
│   └── config/            → OpenAPI config, DataSeeder
├── src/main/resources/
│   └── application.properties
└── frontend/
    └── index.html         → Standalone dark-theme UI
```

---

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8+

### 1. Configure Database

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=YOUR_MYSQL_PASSWORD
```

### 2. Build & Run

```bash
cd student-management-system
mvn clean install -DskipTests
mvn spring-boot:run
```

The server starts at **http://localhost:8080**

### 3. Open the Frontend

Just open `frontend/index.html` in your browser — no build step needed.

---

## 📡 API Reference (15+ Endpoints)

Base URL: `http://localhost:8080/api/v1/students`

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/` | Create a new student |
| `GET` | `/` | Get all students (paginated + sortable) |
| `GET` | `/{id}` | Get student by ID |
| `GET` | `/email/{email}` | Get student by email |
| `GET` | `/roll/{rollNumber}` | Get student by roll number |
| `PUT` | `/{id}` | Full/partial update (patch-style) |
| `DELETE` | `/{id}` | Delete student |
| `GET` | `/department/{dept}` | Filter by department (paginated) |
| `GET` | `/year/{year}` | Filter by year (paginated) |
| `GET` | `/status/{status}` | Filter by status (paginated) |
| `GET` | `/search?query=` | Full-text search across name/email/roll/dept |
| `GET` | `/analytics/top-performers` | Top students by dept (sorted by CGPA) |
| `GET` | `/analytics/cgpa-range?min=&max=` | Students within CGPA range |
| `GET` | `/analytics/dashboard` | Stats: counts, dept breakdown, status counts |
| `PATCH` | `/bulk/status` | Bulk update status by dept + year |

---

## 🔍 Swagger UI

Interactive API docs available at: **http://localhost:8080/swagger-ui.html**

---

## 📊 Standardized Response Format

All endpoints return a consistent wrapper:

```json
{
  "success": true,
  "message": "Student created successfully",
  "data": { ... },
  "timestamp": "2024-01-15T10:30:00"
}
```

Errors:
```json
{
  "success": false,
  "message": "Validation failed",
  "data": { "email": "Email must be valid" },
  "timestamp": "2024-01-15T10:30:00"
}
```

---

## 🗂 Student Entity Fields

| Field | Type | Notes |
|-------|------|-------|
| id | Long | Auto-generated |
| firstName, lastName | String | 2–50 chars |
| email | String | Unique, validated |
| rollNumber | String | Unique |
| phone | String | 10–15 digits |
| department | String | — |
| year | Integer | 1–4 |
| gender | String | — |
| dateOfBirth | LocalDate | Must be past |
| address | String | Optional |
| cgpa | Double | 0.0–10.0 |
| status | Enum | ACTIVE / INACTIVE / GRADUATED / SUSPENDED |
| createdAt, updatedAt | LocalDateTime | Auto-audited |

---

## ✅ Key Engineering Highlights

- **Layered architecture**: Controller → Service Interface → ServiceImpl → Repository — reduces coupling and improves testability
- **Spring Data JPA optimization**: custom `@Query` annotations, indexed columns on `email`, `rollNumber`, `department`, `year`
- **HikariCP connection pooling**: max 10 connections, tuned timeouts
- **Standardized responses**: `ApiResponse<T>` wrapper across all 15+ endpoints
- **Global exception handler**: `@RestControllerAdvice` handles validation, not-found, duplicate, and generic errors
- **Pagination + sorting**: all list endpoints paginated with `PagedResponse<T>`
- **Data seeder**: 10 sample students auto-seeded on first run

---

## 🧪 Sample Postman Tests

```bash
# Create student
curl -X POST http://localhost:8080/api/v1/students \
  -H "Content-Type: application/json" \
  -d '{"firstName":"Sai","lastName":"Teja","email":"sai@kmit.in","rollNumber":"22B91A9999","phone":"9999999999","department":"Computer Science","year":3,"gender":"Male","dateOfBirth":"2003-05-01","cgpa":9.1}'

# Get all students
curl http://localhost:8080/api/v1/students?page=0&size=5

# Search
curl "http://localhost:8080/api/v1/students/search?query=Arjun"

# Dashboard stats
curl http://localhost:8080/api/v1/students/analytics/dashboard
```
