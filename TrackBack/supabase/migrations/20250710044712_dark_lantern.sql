-- TrackBack Database Setup Script
-- Run this script to create the database

-- Create database
CREATE DATABASE IF NOT EXISTS trackback;

-- Use the database
USE trackback;

-- Create user (optional but recommended for security)
CREATE USER IF NOT EXISTS 'trackback'@'localhost' IDENTIFIED BY 'trackback123';

-- Grant privileges
GRANT ALL PRIVILEGES ON trackback.* TO 'trackback'@'localhost';

-- Apply changes
FLUSH PRIVILEGES;

-- Verify database
SHOW DATABASES;

-- Success message
SELECT 'TrackBack database created successfully!' AS Status;