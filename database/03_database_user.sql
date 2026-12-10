-- Emergency and Disaster Relief Management System
-- Database application account setup
-- Execute as a MySQL administrator.
-- Run after creating the database schema.
-- Save the generated password securely.

CREATE USER 'relief_app'@'localhost'
IDENTIFIED BY RANDOM PASSWORD;

GRANT SELECT, INSERT, UPDATE, DELETE, EXECUTE
ON emergency_relief_management.*
TO 'relief_app'@'localhost';

SHOW GRANTS FOR 'relief_app'@'localhost';