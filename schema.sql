-- Create the database
CREATE DATABASE IF NOT EXISTS project_tracker;
USE project_tracker;

-- Table for Users (Admins and Employees)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Table for Projects
CREATE TABLE IF NOT EXISTS projects (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description TEXT
);

-- Table for Tasks
CREATE TABLE IF NOT EXISTS tasks (
    id INT AUTO_INCREMENT PRIMARY KEY,
    description VARCHAR(255) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    project_id INT NOT NULL,
    assigned_to INT,
    FOREIGN KEY (project_id) REFERENCES projects(id) ON DELETE CASCADE,
    FOREIGN KEY (assigned_to) REFERENCES users(id) ON DELETE SET NULL
);

-- Insert dummy data (Optional)
INSERT IGNORE INTO users (username, password, role) VALUES ('admin', 'admin123', 'Admin');
INSERT IGNORE INTO users (username, password, role) VALUES ('alice', 'pass123', 'Employee');
INSERT IGNORE INTO users (username, password, role) VALUES ('bob', 'pass123', 'Employee');
