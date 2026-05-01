# Employee Management System 🏢

A production-ready **REST API** built with **Java Spring Boot** and **MySQL** for managing employees, departments, projects, and attendance.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.2 |
| Database | MySQL 8 |
| ORM | Spring Data JPA / Hibernate |
| Build Tool | Maven |
| API Testing | Postman |

---

## 📐 System Design

```
┌─────────────────────────────────────────────┐
│              REST API Layer                  │
│   (Controllers — @RestController)           │
├─────────────────────────────────────────────┤
│             Business Logic Layer             │
│        (Services — @Service)                │
├─────────────────────────────────────────────┤
│             Data Access Layer                │
│     (Repositories — JpaRepository)          │
├─────────────────────────────────────────────┤
│               MySQL Database                 │
└─────────────────────────────────────────────┘
```

### Database Schema (ER Diagram)

```
department (1) ──────< employee (N)
employee   (N) >────< project  (N)   [via employee_project]
employee   (1) ──────< attendance (N)
```

---

## ⚙️ Setup & Run

### Prerequisites
- Java 17+
- MySQL 8+
- Maven 3.8+

### Step 1 — Create Database
```sql
CREATE DATABASE ems_db;
```
Or run the full schema:
```bash
mysql -u root -p < schema.sql
```

### Step 2 — Configure DB credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### Step 3 — Build & Run
```bash
mvn clean install
mvn spring-boot:run
```
Server starts at: `http://localhost:8080`

---

## 📡 API Endpoints

### 🏬 Departments `/api/departments`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/departments` | Create department |
| GET | `/api/departments` | Get all departments |
| GET | `/api/departments/{id}` | Get by ID |
| PUT | `/api/departments/{id}` | Update department |
| DELETE | `/api/departments/{id}` | Delete department |

### 👤 Employees `/api/employees`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/employees?departmentId=1` | Create employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |
| GET | `/api/employees/department/{deptId}` | Get by department |
| GET | `/api/employees/salary?min=50000` | Filter by salary |
| POST | `/api/employees/{empId}/projects/{projectId}` | Assign to project |
| DELETE | `/api/employees/{empId}/projects/{projectId}` | Remove from project |
| GET | `/api/employees/stats/department-count` | Dept-wise count |

### 📁 Projects `/api/projects`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/projects` | Create project |
| GET | `/api/projects` | Get all projects |
| GET | `/api/projects/{id}` | Get by ID |
| PUT | `/api/projects/{id}` | Update project |
| DELETE | `/api/projects/{id}` | Delete project |
| GET | `/api/projects/status?status=ACTIVE` | Filter by status |
| GET | `/api/projects/employee/{employeeId}` | Projects by employee |
| PATCH | `/api/projects/{id}/status?status=COMPLETED` | Update status |

### 📅 Attendance `/api/attendance`

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/attendance?employeeId=1&date=2026-05-01&status=PRESENT` | Mark attendance |
| GET | `/api/attendance/employee/{id}` | Get all attendance |
| GET | `/api/attendance/employee/{id}/range?start=2026-04-01&end=2026-04-30` | By date range |
| GET | `/api/attendance/employee/{id}/report` | Attendance report |
| GET | `/api/attendance/employee/{id}/present-days?month=5&year=2026` | Present day count |
| PATCH | `/api/attendance/{id}?status=ABSENT` | Update attendance |

---

## 📦 Sample Requests

### Create Department
```json
POST /api/departments
{
  "name": "Engineering",
  "location": "Bangalore"
}
```

### Create Employee
```json
POST /api/employees?departmentId=1
{
  "name": "Niharika Banothu",
  "email": "niharika@ems.com",
  "salary": 85000,
  "designation": "Software Engineer"
}
```

### Create Project
```json
POST /api/projects
{
  "title": "EMS Backend",
  "description": "Employee Management REST API",
  "budget": 500000,
  "deadline": "2027-12-31"
}
```

---

## ✅ Features

- **Full CRUD** for Employee, Department, Project, Attendance
- **Many-to-Many** relationship — Employees ↔ Projects
- **Custom SQL JOIN queries** — filter by salary, department name, project
- **Attendance reporting** — monthly present days, summary stats
- **Input validation** with meaningful error messages
- **Global exception handling** with structured error responses
- **Clean 3-layer architecture** — Controller → Service → Repository

---

## 🧠 OOP Concepts Used

| Concept | Where Used |
|---|---|
| **Encapsulation** | All model classes with private fields + getters/setters |
| **Inheritance** | JpaRepository extends CrudRepository |
| **Polymorphism** | Service layer — method overloading for queries |
| **Abstraction** | Repository interfaces hide DB implementation |

---

## 👩‍💻 Author

**Niharika Banothu**  
M.Tech Artificial Intelligence — NIT Bhopal  
[LinkedIn](https://linkedin.com/in/niharikabanothu) | [GitHub](https://github.com/niharikabanothu)
