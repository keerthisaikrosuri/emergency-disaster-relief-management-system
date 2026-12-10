-- Emergency and Disaster Relief Management System
-- Application login account setup
-- Run only on a fresh installation.
-- Generate BCrypt hashes using PasswordHashGenerator.
-- Replace all three placeholders before executing.

USE emergency_relief_management;

START TRANSACTION;

INSERT INTO `user`
(User_ID, Username, Password_Hash, Full_Name, Role, Status)
VALUES
('U001', 'admin1',
 'REPLACE_WITH_ADMIN_BCRYPT_HASH',
 'Demo Administrator', 'ADMIN', 'Active'),

('U002', 'coordinator1',
 'REPLACE_WITH_COORDINATOR_BCRYPT_HASH',
 'Demo Coordinator', 'RELIEF_COORDINATOR', 'Active'),

('U003', 'shelter1',
 'REPLACE_WITH_SHELTER_BCRYPT_HASH',
 'Demo Shelter Staff', 'SHELTER_STAFF', 'Active');

COMMIT;