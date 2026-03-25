-- Create database
CREATE DATABASE IF NOT EXISTS company_db;

-- Use the database
USE company_db;

-- Drop existing table if it exists
DROP TABLE IF EXISTS employee;

-- Create employee table
CREATE TABLE employee (
    emp_id INT PRIMARY KEY,
    emp_name VARCHAR(100) NOT NULL,
    department VARCHAR(50) NOT NULL,
    salary DECIMAL(10, 2) NOT NULL
);

-- Insert sample records
INSERT INTO employee (emp_id, emp_name, department, salary) VALUES 
(101, 'John Smith', 'IT', 50000.00),
(102, 'Sarah Johnson', 'HR', 45000.00),
(103, 'Mike Davis', 'Finance', 55000.00),
(104, 'Lisa Wilson', 'Marketing', 48000.00),
(105, 'James Brown', 'IT', 52000.00),
(106, 'Emma White', 'Operations', 46000.00),
(107, 'Robert Taylor', 'Finance', 58000.00),
(108, 'Jennifer Lee', 'HR', 47000.00);

-- Display the records
SELECT * FROM employee;
