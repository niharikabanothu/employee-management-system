-- ============================================================
-- Employee Management System — Database Schema
-- ============================================================

CREATE DATABASE IF NOT EXISTS ems_db;
USE ems_db;

-- Department Table
CREATE TABLE IF NOT EXISTS department (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    location    VARCHAR(100)
);

-- Employee Table
CREATE TABLE IF NOT EXISTS employee (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    name            VARCHAR(100) NOT NULL,
    email           VARCHAR(100) NOT NULL UNIQUE,
    salary          DECIMAL(10, 2) NOT NULL,
    designation     VARCHAR(100) NOT NULL,
    department_id   BIGINT,
    FOREIGN KEY (department_id) REFERENCES department(id) ON DELETE SET NULL
);

-- Project Table
CREATE TABLE IF NOT EXISTS project (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    title       VARCHAR(100) NOT NULL,
    description TEXT,
    budget      DECIMAL(12, 2) NOT NULL,
    deadline    DATE,
    status      ENUM('ACTIVE', 'COMPLETED', 'ON_HOLD') DEFAULT 'ACTIVE'
);

-- Employee-Project (Many-to-Many)
CREATE TABLE IF NOT EXISTS employee_project (
    employee_id     BIGINT NOT NULL,
    project_id      BIGINT NOT NULL,
    PRIMARY KEY (employee_id, project_id),
    FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE CASCADE,
    FOREIGN KEY (project_id) REFERENCES project(id) ON DELETE CASCADE
);

-- Attendance Table
CREATE TABLE IF NOT EXISTS attendance (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    employee_id     BIGINT NOT NULL,
    date            DATE NOT NULL,
    status          ENUM('PRESENT', 'ABSENT', 'LEAVE', 'HALF_DAY') NOT NULL,
    FOREIGN KEY (employee_id) REFERENCES employee(id) ON DELETE CASCADE
);

-- ============================================================
-- Sample Data
-- ============================================================

INSERT INTO department (name, location) VALUES
('Engineering', 'Bangalore'),
('HR', 'Hyderabad'),
('Finance', 'Mumbai'),
('Product', 'Pune');

INSERT INTO employee (name, email, salary, designation, department_id) VALUES
('Niharika Banothu', 'niharika@ems.com', 85000, 'Software Engineer', 1),
('Ravi Kumar',       'ravi@ems.com',     90000, 'Senior Engineer',   1),
('Priya Sharma',     'priya@ems.com',     60000, 'HR Manager',        2),
('Arjun Mehta',      'arjun@ems.com',    110000, 'Tech Lead',         1),
('Sneha Reddy',      'sneha@ems.com',     75000, 'Product Manager',   4);

INSERT INTO project (title, description, budget, deadline, status) VALUES
('EMS Backend',     'Employee Management REST API',      500000, '2027-12-31', 'ACTIVE'),
('HR Portal',       'Internal HR management portal',     300000, '2027-06-30', 'ACTIVE'),
('Finance Tracker', 'Budget and expense tracking system', 200000, '2027-03-31', 'ON_HOLD');

INSERT INTO employee_project (employee_id, project_id) VALUES
(1, 1), (2, 1), (4, 1),
(3, 2),
(5, 3);

INSERT INTO attendance (employee_id, date, status) VALUES
(1, '2026-04-28', 'PRESENT'),
(1, '2026-04-29', 'PRESENT'),
(1, '2026-04-30', 'LEAVE'),
(2, '2026-04-28', 'PRESENT'),
(2, '2026-04-29', 'ABSENT'),
(3, '2026-04-28', 'PRESENT'),
(3, '2026-04-29', 'HALF_DAY');

-- ============================================================
-- Useful Queries (for interview reference)
-- ============================================================

-- 1. Get all employees with their department names (JOIN)
SELECT e.name, e.email, e.salary, d.name AS department, d.location
FROM employee e
JOIN department d ON e.department_id = d.id;

-- 2. Get employees with salary > 80000
SELECT e.name, e.salary, d.name AS department
FROM employee e
JOIN department d ON e.department_id = d.id
WHERE e.salary > 80000
ORDER BY e.salary DESC;

-- 3. Count employees per department
SELECT d.name AS department, COUNT(e.id) AS employee_count
FROM department d
LEFT JOIN employee e ON d.id = e.department_id
GROUP BY d.name;

-- 4. Get employees assigned to a specific project
SELECT e.name, e.designation, p.title AS project
FROM employee e
JOIN employee_project ep ON e.id = ep.employee_id
JOIN project p ON ep.project_id = p.id
WHERE p.id = 1;

-- 5. Attendance summary for an employee
SELECT a.status, COUNT(*) AS count
FROM attendance a
WHERE a.employee_id = 1
GROUP BY a.status;

-- 6. Present days in April 2026 for employee 1
SELECT COUNT(*) AS present_days
FROM attendance
WHERE employee_id = 1
  AND status = 'PRESENT'
  AND MONTH(date) = 4
  AND YEAR(date) = 2026;
