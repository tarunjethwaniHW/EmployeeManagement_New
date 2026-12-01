-- DDL Script: Drop existing table and create employee_details table
DROP TABLE IF EXISTS employee_details CASCADE;

CREATE TABLE employee_details (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    phone VARCHAR(50),
    department VARCHAR(100),
    role VARCHAR(100),
    salary DOUBLE PRECISION NOT NULL,
    joiningdate VARCHAR(50),
    status VARCHAR(50) DEFAULT 'ACTIVE'
);

CREATE INDEX idx_employee_details_department ON employee_details(department);
