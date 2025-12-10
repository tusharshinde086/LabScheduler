DROP DATABASE IF EXISTS labscheduler;
CREATE DATABASE labscheduler;
USE labscheduler;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50),
    password VARCHAR(50),
    role VARCHAR(20)
);

INSERT INTO users(username, password, role) VALUES
('admin', 'admin123', 'admin'),
('faculty1', 'faculty123', 'faculty'),
('faculty2', 'faculty456', 'faculty'),
('labhead', 'labhead123', 'admin');

CREATE TABLE schedule (
    id INT AUTO_INCREMENT PRIMARY KEY,
    lab VARCHAR(100),
    date DATE,
    time TIME,
    faculty VARCHAR(100),
    subject VARCHAR(100)
);

INSERT INTO schedule(lab, date, time, faculty, subject) VALUES
('Computer Lab 1', '2025-01-10', '09:00:00', 'Dr. Meera', 'Java Programming'),
('Computer Lab 1', '2025-01-10', '11:00:00', 'Dr. Meera', 'Advanced Java'),
('Computer Lab 2', '2025-01-11', '10:00:00', 'Prof. Suresh', 'DBMS'),
('Computer Lab 2', '2025-01-11', '14:00:00', 'Prof. Suresh', 'SQL Practice'),
('Networking Lab', '2025-01-12', '09:30:00', 'Prof. Anita', 'Computer Networks'),
('Networking Lab', '2025-01-12', '13:30:00', 'Prof. Anita', 'Routing Lab'),
('Electronics Lab', '2025-01-13', '10:00:00', 'Dr. Ramesh', 'Microprocessors'),
('Electronics Lab', '2025-01-13', '15:00:00', 'Dr. Ramesh', 'Embedded Systems'),
('AI Lab', '2025-01-14', '09:00:00', 'Prof. Kavita', 'Machine Learning'),
('AI Lab', '2025-01-14', '11:30:00', 'Prof. Kavita', 'Neural Networks'),
('Project Lab', '2025-01-15', '10:00:00', 'Prof. Rahul', 'Major Project Work'),
('Project Lab', '2025-01-15', '14:00:00', 'Prof. Rahul', 'Minor Project Review'),
('Computer Lab 3', '2025-01-16', '09:00:00', 'Prof. Neha', 'Web Technologies'),
('Computer Lab 3', '2025-01-16', '11:00:00', 'Prof. Neha', 'Servlets & JSP'),
('Computer Lab 1', '2025-01-17', '10:00:00', 'Dr. Meera', 'Data Structures');
