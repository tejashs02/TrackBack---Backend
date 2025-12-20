-- TrackBack MySQL Database Setup Script
-- Run this script to create all required databases and users

-- Create databases
CREATE DATABASE IF NOT EXISTS trackback_users;
CREATE DATABASE IF NOT EXISTS trackback_matches;
CREATE DATABASE IF NOT EXISTS trackback_admin;

-- Create dedicated user for TrackBack (recommended for security)
CREATE USER IF NOT EXISTS 'trackback'@'localhost' IDENTIFIED BY 'trackback123';

-- Grant privileges
GRANT ALL PRIVILEGES ON trackback_users.* TO 'trackback'@'localhost';
GRANT ALL PRIVILEGES ON trackback_matches.* TO 'trackback'@'localhost';
GRANT ALL PRIVILEGES ON trackback_admin.* TO 'trackback'@'localhost';

-- Apply changes
FLUSH PRIVILEGES;

-- Verify databases
SHOW DATABASES;

-- Show created user
SELECT User, Host FROM mysql.user WHERE User = 'trackback';

-- Success message
SELECT 'TrackBack databases and user created successfully!' AS Status;