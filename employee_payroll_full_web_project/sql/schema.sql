CREATE DATABASE IF NOT EXISTS payroll_db;
USE payroll_db;

CREATE TABLE IF NOT EXISTS roles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    junior_min DOUBLE,
    junior_max DOUBLE,
    experienced_min DOUBLE,
    experienced_max DOUBLE
);

CREATE TABLE IF NOT EXISTS employees (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone VARCHAR(15) NOT NULL,
    location VARCHAR(100) NOT NULL,
    role_id INT NOT NULL,
    experience_level ENUM('JUNIOR', 'EXPERIENCED') NOT NULL,
    basic_salary DOUBLE NOT NULL,
    hra DOUBLE,
    da DOUBLE,
    deductions DOUBLE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_role FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS payroll (
    id INT PRIMARY KEY AUTO_INCREMENT,
    employee_id INT NOT NULL,
    month INT NOT NULL,
    year INT NOT NULL,
    gross_salary DOUBLE NOT NULL,
    net_salary DOUBLE NOT NULL,
    generated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (employee_id) REFERENCES employees(id)
);

INSERT INTO roles (name, junior_min, junior_max, experienced_min, experienced_max) VALUES
('Backend Developer', 6, 8, 15, 20),
('Frontend Developer', 6, 8, 13, 18),
('Full-Stack Developer', 6, 9, 14, 20),
('DevOps / Cloud Engineer', 7, 9, 15, 22),
('QA Automation Engineer', 5, 7, 10, 15),
('Manual Tester', 4, 5, 8, 12),
('Security Engineer', 7, 9, 14, 20),
('Data Engineer', 6, 9, 14, 20),
('Data Analyst', 5, 7, 10, 15),
('ML / AI Engineer', 7, 10, 15, 25),
('UI / UX Designer', 4, 6, 9, 14),
('Business Analyst', 5, 7, 10, 14),
('HR Manager', 6, 8, 12, 16),
('Finance / Payroll', 5, 7, 10, 14)
ON DUPLICATE KEY UPDATE name = VALUES(name);
