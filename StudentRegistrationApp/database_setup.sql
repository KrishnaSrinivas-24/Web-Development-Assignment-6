-- Create database for student registration
CREATE DATABASE IF NOT EXISTS student_db;

-- Use the database
USE student_db;

-- Drop existing table if it exists
DROP TABLE IF EXISTS student;

-- Create student table
CREATE TABLE student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    student_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone_number VARCHAR(15) NOT NULL,
    date_of_birth DATE NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    address VARCHAR(255) NOT NULL,
    course VARCHAR(50) NOT NULL,
    registration_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample records
INSERT INTO student (student_name, email, phone_number, date_of_birth, gender, address, course) VALUES 
('Rajesh Kumar', 'rajesh@email.com', '9876543210', '2004-05-15', 'Male', '123 Main St, Delhi', 'Computer Science'),
('Priya Singh', 'priya@email.com', '9876543211', '2004-06-20', 'Female', '456 Oak Ave, Mumbai', 'Electronics'),
('Amit Patel', 'amit@email.com', '9876543212', '2004-07-10', 'Male', '789 Pine Rd, Bangalore', 'Mechanical'),
('Anjali Verma', 'anjali@email.com', '9876543213', '2004-08-25', 'Female', '321 Elm St, Pune', 'Civil'),
('Vikram Singh', 'vikram@email.com', '9876543214', '2004-09-12', 'Male', '654 Maple Dr, Chennai', 'Computer Science');

-- Display the records
SELECT * FROM student;
