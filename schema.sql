-- ============================================
-- Student Management System — Database Schema
-- ============================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS student_db;

-- Step 2: Use the database
USE student_db;

-- Step 3: Create the students table
CREATE TABLE IF NOT EXISTS students (
    id       INT           AUTO_INCREMENT PRIMARY KEY,
    name     VARCHAR(100)  NOT NULL,
    roll_no  VARCHAR(50)   NOT NULL,
    course   VARCHAR(100)  NOT NULL,
    marks    INT           NOT NULL CHECK (marks >= 0 AND marks <= 100)
);

-- Step 4: (Optional) Insert sample data for testing
INSERT INTO students (name, roll_no, course, marks) VALUES
    ('Omkar Sharma',    '101', 'Artificial Intelligence', 92),
    ('Priya Patel',     '102', 'Data Science',            88),
    ('Rahul Verma',     '103', 'Computer Science',        76),
    ('Sneha Kulkarni',  '104', 'Machine Learning',        95),
    ('Arjun Mehta',     '105', 'Cybersecurity',           81);
