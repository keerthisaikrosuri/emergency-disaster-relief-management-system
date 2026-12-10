-- Emergency and Disaster Relief Management System
-- Synthetic demonstration data
-- Run once after 01_schema.sql on a fresh database.
-- All records are fictional.

USE emergency_relief_management;

START TRANSACTION;

INSERT INTO disaster
(Disaster_ID, Disaster_Name, Disaster_Type,
 Location, Start_Date, Severity, Status)
VALUES
('D001', 'Demo Flood', 'Flood',
 'Hyderabad', '2026-12-01', 'High', 'Active');

INSERT INTO resource
(Resource_ID, Resource_Name, Resource_Type,
 Unit, Quantity_Available, Minimum_Required)
VALUES
('R001', 'Drinking Water', 'Essential',
 'Litres', 500, 100),
('R002', 'Food Packets', 'Food',
 'Packets', 20, 50);

INSERT INTO victim
(Victim_ID, Disaster_ID, Name, Age, Gender)
VALUES
('V001', 'D001', 'Demo Victim', 30, 'Female');

INSERT INTO relief_request
(Request_ID, Disaster_ID, Victim_ID,
 Resource_ID, Quantity_Requested,
 Request_Date, Priority, Status)
VALUES
('RR001', 'D001', 'V001',
 'R001', 10, '2026-12-02', 'High', 'Pending');

INSERT INTO distribution
(Distribution_ID, Request_ID, Resource_ID,
 Quantity_Distributed, Distribution_Date, Status)
VALUES
('DIST001', 'RR001', 'R001',
 5, '2026-12-03', 'Completed');

COMMIT;