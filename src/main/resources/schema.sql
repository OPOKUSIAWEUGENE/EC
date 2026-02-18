-- TechBridge ICT Staff Management System
-- Database Schema Initialization Script
-- MariaDB 10.11+

-- Create database if not exists
CREATE DATABASE IF NOT EXISTS techbridge_db 
    CHARACTER SET utf8mb4 
    COLLATE utf8mb4_unicode_ci;

USE techbridge_db;

-- Create user for application
CREATE USER IF NOT EXISTS 'techbridge_user'@'%' IDENTIFIED BY 'techbridge_pass';
GRANT ALL PRIVILEGES ON techbridge_db.* TO 'techbridge_user'@'%';
FLUSH PRIVILEGES;

-- Create ict_staff table
CREATE TABLE IF NOT EXISTS ict_staff (
    id BINARY(16) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    role VARCHAR(50) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_email (email),
    INDEX idx_name (name),
    INDEX idx_role (role)
) ENGINE=InnoDB 
  DEFAULT CHARSET=utf8mb4 
  COLLATE=utf8mb4_unicode_ci;

-- Insert sample data (optional)
-- INSERT INTO ict_staff (id, name, role, email) VALUES 
-- (UUID_TO_BIN('550e8400-e29b-41d4-a716-446655440000'), 'John Doe', 'System Administrator', 'john.doe@techbridge.ict');
