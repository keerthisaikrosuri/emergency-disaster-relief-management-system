-- Emergency and Disaster Relief Management System
-- MySQL 8.0.16+; fresh installation only.
-- Run using mysql client without --force. Do not run against an existing schema.
-- CREATE DATABASE intentionally fails if the database already exists.
CREATE DATABASE `emergency_relief_management` CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE `emergency_relief_management`;
SET NAMES utf8mb4;

CREATE TABLE `disaster` (
  `Disaster_ID` varchar(10) NOT NULL,
  `Disaster_Name` varchar(100) NOT NULL,
  `Disaster_Type` varchar(50) NOT NULL,
  `Location` varchar(100) NOT NULL,
  `Start_Date` date NOT NULL,
  `End_Date` date DEFAULT NULL,
  `Severity` varchar(20) DEFAULT NULL,
  `Status` varchar(30) DEFAULT NULL,
  `Description` text,
  PRIMARY KEY (`Disaster_ID`),
  CONSTRAINT `chk_disaster_dates` CHECK (((`End_Date` is null) or (`End_Date` >= `Start_Date`))),
  CONSTRAINT `chk_disaster_severity` CHECK ((`Severity` in (_utf8mb4'Low',_utf8mb4'Medium',_utf8mb4'High',_utf8mb4'Critical'))),
  CONSTRAINT `chk_disaster_status` CHECK ((`Status` in (_utf8mb4'Planned',_utf8mb4'Active',_utf8mb4'Resolved',_utf8mb4'Closed')))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `resource` (
  `Resource_ID` varchar(10) NOT NULL,
  `Resource_Name` varchar(100) NOT NULL,
  `Resource_Type` varchar(50) DEFAULT NULL,
  `Unit` varchar(30) DEFAULT NULL,
  `Quantity_Available` int DEFAULT NULL,
  `Minimum_Required` int DEFAULT NULL,
  PRIMARY KEY (`Resource_ID`),
  CONSTRAINT `chk_resource_minimum` CHECK (((`Minimum_Required` is null) or (`Minimum_Required` >= 0))),
  CONSTRAINT `chk_resource_quantity` CHECK (((`Quantity_Available` is null) or (`Quantity_Available` >= 0)))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `volunteer` (
  `Volunteer_ID` varchar(10) NOT NULL,
  `Name` varchar(100) NOT NULL,
  `Age` int DEFAULT NULL,
  `Phone` varchar(15) DEFAULT NULL,
  `Email` varchar(100) DEFAULT NULL,
  `Skill` varchar(100) DEFAULT NULL,
  `Availability` varchar(30) DEFAULT NULL,
  `Status` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`Volunteer_ID`),
  CONSTRAINT `chk_volunteer_age` CHECK (((`Age` is null) or (`Age` between 18 and 100))),
  CONSTRAINT `chk_volunteer_availability` CHECK (((`Availability` is null) or (`Availability` in (_utf8mb4'Available',_utf8mb4'Unavailable')))),
  CONSTRAINT `chk_volunteer_status` CHECK (((`Status` is null) or (`Status` in (_utf8mb4'Active',_utf8mb4'Inactive'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `user` (
  `User_ID` varchar(10) NOT NULL,
  `Username` varchar(50) NOT NULL,
  `Password_Hash` varchar(255) NOT NULL,
  `Full_Name` varchar(100) NOT NULL,
  `Role` varchar(50) NOT NULL,
  `Status` varchar(30) DEFAULT NULL,
  `Created_At` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`User_ID`),
  UNIQUE KEY `Username` (`Username`),
  CONSTRAINT `chk_user_role` CHECK ((`Role` in (_utf8mb4'ADMIN',_utf8mb4'RELIEF_COORDINATOR',_utf8mb4'SHELTER_STAFF'))),
  CONSTRAINT `chk_user_status` CHECK (((`Status` is null) or (`Status` in (_utf8mb4'Active',_utf8mb4'Inactive'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `victim` (
  `Victim_ID` varchar(10) NOT NULL,
  `Disaster_ID` varchar(10) NOT NULL,
  `Name` varchar(100) NOT NULL,
  `Age` int DEFAULT NULL,
  `Gender` varchar(20) DEFAULT NULL,
  `Phone` varchar(15) DEFAULT NULL,
  `Address` varchar(200) DEFAULT NULL,
  `Medical_Status` varchar(100) DEFAULT NULL,
  `Needs` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`Victim_ID`),
  KEY `Disaster_ID` (`Disaster_ID`),
  CONSTRAINT `victim_ibfk_1` FOREIGN KEY (`Disaster_ID`) REFERENCES `disaster` (`Disaster_ID`),
  CONSTRAINT `chk_victim_age` CHECK (((`Age` is null) or (`Age` between 0 and 120))),
  CONSTRAINT `chk_victim_gender` CHECK (((`Gender` is null) or (`Gender` in (_utf8mb4'Male',_utf8mb4'Female',_utf8mb4'Other'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `shelter` (
  `Shelter_ID` varchar(10) NOT NULL,
  `Disaster_ID` varchar(10) NOT NULL,
  `Shelter_Name` varchar(100) NOT NULL,
  `Location` varchar(100) DEFAULT NULL,
  `Capacity` int DEFAULT NULL,
  `Contact_Number` varchar(15) DEFAULT NULL,
  `Status` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`Shelter_ID`),
  KEY `Disaster_ID` (`Disaster_ID`),
  CONSTRAINT `shelter_ibfk_1` FOREIGN KEY (`Disaster_ID`) REFERENCES `disaster` (`Disaster_ID`),
  CONSTRAINT `chk_shelter_capacity` CHECK (((`Capacity` is null) or (`Capacity` > 0))),
  CONSTRAINT `chk_shelter_status` CHECK (((`Status` is null) or (`Status` in (_utf8mb4'Open',_utf8mb4'Closed',_utf8mb4'Full'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `donation` (
  `Donation_ID` varchar(10) NOT NULL,
  `Disaster_ID` varchar(10) NOT NULL,
  `Donor_Name` varchar(100) NOT NULL,
  `Donor_Type` varchar(50) DEFAULT NULL,
  `Phone` varchar(15) DEFAULT NULL,
  `Donation_Type` varchar(50) DEFAULT NULL,
  `Amount` decimal(12,2) DEFAULT NULL,
  `Donation_Date` date DEFAULT NULL,
  PRIMARY KEY (`Donation_ID`),
  KEY `Disaster_ID` (`Disaster_ID`),
  CONSTRAINT `donation_ibfk_1` FOREIGN KEY (`Disaster_ID`) REFERENCES `disaster` (`Disaster_ID`),
  CONSTRAINT `chk_donation_amount` CHECK (((`Amount` is null) or (`Amount` >= 0))),
  CONSTRAINT `chk_donation_type` CHECK (((`Donation_Type` is null) or (`Donation_Type` in (_utf8mb4'Money',_utf8mb4'Materials'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `relief_request` (
  `Request_ID` varchar(10) NOT NULL,
  `Disaster_ID` varchar(10) NOT NULL,
  `Victim_ID` varchar(10) NOT NULL,
  `Resource_ID` varchar(10) NOT NULL,
  `Quantity_Requested` int NOT NULL,
  `Request_Date` date DEFAULT NULL,
  `Priority` varchar(30) DEFAULT NULL,
  `Status` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`Request_ID`),
  KEY `Disaster_ID` (`Disaster_ID`),
  KEY `Victim_ID` (`Victim_ID`),
  KEY `Resource_ID` (`Resource_ID`),
  CONSTRAINT `relief_request_ibfk_1` FOREIGN KEY (`Disaster_ID`) REFERENCES `disaster` (`Disaster_ID`),
  CONSTRAINT `relief_request_ibfk_2` FOREIGN KEY (`Victim_ID`) REFERENCES `victim` (`Victim_ID`),
  CONSTRAINT `relief_request_ibfk_3` FOREIGN KEY (`Resource_ID`) REFERENCES `resource` (`Resource_ID`),
  CONSTRAINT `chk_request_priority` CHECK (((`Priority` is null) or (`Priority` in (_utf8mb4'Low',_utf8mb4'Medium',_utf8mb4'High',_utf8mb4'Critical')))),
  CONSTRAINT `chk_request_quantity` CHECK ((`Quantity_Requested` > 0)),
  CONSTRAINT `chk_request_status` CHECK (((`Status` is null) or (`Status` in (_utf8mb4'Pending',_utf8mb4'Approved',_utf8mb4'Fulfilled',_utf8mb4'Rejected',_utf8mb4'Cancelled'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `donation_item` (
  `Donation_Item_ID` varchar(10) NOT NULL,
  `Donation_ID` varchar(10) NOT NULL,
  `Resource_ID` varchar(10) NOT NULL,
  `Quantity` int NOT NULL,
  `Description` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`Donation_Item_ID`),
  KEY `Donation_ID` (`Donation_ID`),
  KEY `Resource_ID` (`Resource_ID`),
  CONSTRAINT `donation_item_ibfk_1` FOREIGN KEY (`Donation_ID`) REFERENCES `donation` (`Donation_ID`),
  CONSTRAINT `donation_item_ibfk_2` FOREIGN KEY (`Resource_ID`) REFERENCES `resource` (`Resource_ID`),
  CONSTRAINT `chk_donation_item_quantity` CHECK ((`Quantity` > 0))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `distribution` (
  `Distribution_ID` varchar(10) NOT NULL,
  `Request_ID` varchar(10) NOT NULL,
  `Resource_ID` varchar(10) NOT NULL,
  `Quantity_Distributed` int NOT NULL,
  `Distribution_Date` date DEFAULT NULL,
  `Status` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`Distribution_ID`),
  KEY `Request_ID` (`Request_ID`),
  KEY `Resource_ID` (`Resource_ID`),
  CONSTRAINT `distribution_ibfk_1` FOREIGN KEY (`Request_ID`) REFERENCES `relief_request` (`Request_ID`),
  CONSTRAINT `distribution_ibfk_2` FOREIGN KEY (`Resource_ID`) REFERENCES `resource` (`Resource_ID`),
  CONSTRAINT `chk_distribution_quantity` CHECK ((`Quantity_Distributed` > 0)),
  CONSTRAINT `chk_distribution_status` CHECK (((`Status` is null) or (`Status` in (_utf8mb4'Pending',_utf8mb4'Completed',_utf8mb4'Cancelled'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `shelter_registration` (
  `Registration_ID` varchar(10) NOT NULL,
  `Victim_ID` varchar(10) NOT NULL,
  `Shelter_ID` varchar(10) NOT NULL,
  `Check_In_Date` date DEFAULT NULL,
  `Check_Out_Date` date DEFAULT NULL,
  `Status` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`Registration_ID`),
  KEY `Victim_ID` (`Victim_ID`),
  KEY `Shelter_ID` (`Shelter_ID`),
  CONSTRAINT `shelter_registration_ibfk_1` FOREIGN KEY (`Victim_ID`) REFERENCES `victim` (`Victim_ID`),
  CONSTRAINT `shelter_registration_ibfk_2` FOREIGN KEY (`Shelter_ID`) REFERENCES `shelter` (`Shelter_ID`),
  CONSTRAINT `chk_registration_dates` CHECK (((`Check_Out_Date` is null) or (`Check_In_Date` is null) or (`Check_Out_Date` >= `Check_In_Date`))),
  CONSTRAINT `chk_registration_status` CHECK (((`Status` is null) or (`Status` in (_utf8mb4'Active',_utf8mb4'Completed',_utf8mb4'Cancelled'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

CREATE TABLE `volunteer_assignment` (
  `Assignment_ID` varchar(10) NOT NULL,
  `Volunteer_ID` varchar(10) NOT NULL,
  `Disaster_ID` varchar(10) NOT NULL,
  `Role` varchar(100) DEFAULT NULL,
  `Assigned_Date` date DEFAULT NULL,
  `Status` varchar(30) DEFAULT NULL,
  PRIMARY KEY (`Assignment_ID`),
  KEY `Volunteer_ID` (`Volunteer_ID`),
  KEY `Disaster_ID` (`Disaster_ID`),
  CONSTRAINT `volunteer_assignment_ibfk_1` FOREIGN KEY (`Volunteer_ID`) REFERENCES `volunteer` (`Volunteer_ID`),
  CONSTRAINT `volunteer_assignment_ibfk_2` FOREIGN KEY (`Disaster_ID`) REFERENCES `disaster` (`Disaster_ID`),
  CONSTRAINT `chk_assignment_status` CHECK (((`Status` is null) or (`Status` in (_utf8mb4'Active',_utf8mb4'Completed',_utf8mb4'Cancelled'))))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Views
CREATE SQL SECURITY INVOKER VIEW `active_disaster_overview` AS select `disaster`.`Disaster_ID` AS `Disaster_ID`,`disaster`.`Disaster_Name` AS `Disaster_Name`,`disaster`.`Disaster_Type` AS `Disaster_Type`,`disaster`.`Location` AS `Location`,`disaster`.`Severity` AS `Severity`,`disaster`.`Status` AS `Status`,`disaster`.`Start_Date` AS `Start_Date`,`disaster`.`End_Date` AS `End_Date` from `disaster` where (`disaster`.`Status` = 'Active');

CREATE SQL SECURITY INVOKER VIEW `resource_stock_status` AS select `resource`.`Resource_ID` AS `Resource_ID`,`resource`.`Resource_Name` AS `Resource_Name`,`resource`.`Resource_Type` AS `Resource_Type`,`resource`.`Unit` AS `Unit`,`resource`.`Quantity_Available` AS `Quantity_Available`,`resource`.`Minimum_Required` AS `Minimum_Required`,(case when (`resource`.`Quantity_Available` < `resource`.`Minimum_Required`) then 'LOW STOCK' else 'SUFFICIENT STOCK' end) AS `Stock_Status` from `resource`;

DELIMITER $$

CREATE TRIGGER `Validate_Distribution_Insert` BEFORE INSERT ON `distribution` FOR EACH ROW BEGIN

    DECLARE v_Requested_Quantity INT;
    DECLARE v_Request_Resource_ID VARCHAR(10);

    SELECT
        Quantity_Requested,
        Resource_ID
    INTO
        v_Requested_Quantity,
        v_Request_Resource_ID
    FROM relief_request
    WHERE Request_ID = NEW.Request_ID;

    IF NEW.Quantity_Distributed <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Distributed quantity must be greater than zero';
    END IF;

    IF NEW.Resource_ID <> v_Request_Resource_ID THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Distributed resource must match the relief request resource';
    END IF;

    IF NEW.Quantity_Distributed > v_Requested_Quantity THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Distributed quantity cannot exceed requested quantity';
    END IF;

END$$

CREATE TRIGGER `Validate_Distribution_Update` BEFORE UPDATE ON `distribution` FOR EACH ROW BEGIN

    DECLARE v_Requested_Quantity INT;
    DECLARE v_Request_Resource_ID VARCHAR(10);

    SELECT
        Quantity_Requested,
        Resource_ID
    INTO
        v_Requested_Quantity,
        v_Request_Resource_ID
    FROM relief_request
    WHERE Request_ID = NEW.Request_ID;

    IF NEW.Quantity_Distributed <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Updated distributed quantity must be greater than zero';
    END IF;

    IF NEW.Resource_ID <> v_Request_Resource_ID THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Updated distributed resource must match the relief request resource';
    END IF;

    IF NEW.Quantity_Distributed > v_Requested_Quantity THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Updated distributed quantity cannot exceed requested quantity';
    END IF;

END$$

CREATE TRIGGER `Validate_Relief_Request_Quantity_Insert` BEFORE INSERT ON `relief_request` FOR EACH ROW BEGIN

    IF NEW.Quantity_Requested <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Requested quantity must be greater than zero';
    END IF;

END$$

CREATE TRIGGER `Validate_Relief_Request_Quantity_Update` BEFORE UPDATE ON `relief_request` FOR EACH ROW BEGIN

    IF NEW.Quantity_Requested <= 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Updated requested quantity must be greater than zero';
    END IF;

END$$

CREATE TRIGGER `Validate_Resource_Quantity_Insert` BEFORE INSERT ON `resource` FOR EACH ROW BEGIN

    IF NEW.Quantity_Available < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Resource quantity cannot be negative';
    END IF;

    IF NEW.Minimum_Required < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Minimum required quantity cannot be negative';
    END IF;

END$$

CREATE TRIGGER `Validate_Resource_Quantity_Update` BEFORE UPDATE ON `resource` FOR EACH ROW BEGIN

    IF NEW.Quantity_Available < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Updated resource quantity cannot be negative';
    END IF;

    IF NEW.Minimum_Required < 0 THEN
        SIGNAL SQLSTATE '45000'
        SET MESSAGE_TEXT =
        'Updated minimum required quantity cannot be negative';
    END IF;

END$$

CREATE PROCEDURE `Generate_Active_Disaster_Report`()
BEGIN

    -- Variables to store cursor values
    DECLARE v_Disaster_ID VARCHAR(10);
    DECLARE v_Disaster_Name VARCHAR(100);
    DECLARE v_Victim_Count INT;

    -- Variable used to detect the end of the cursor
    DECLARE done INT DEFAULT 0;

    -- Cursor declaration
    DECLARE disaster_cursor CURSOR FOR
        SELECT
            d.Disaster_ID,
            d.Disaster_Name,
            COUNT(v.Victim_ID) AS Total_Victims
        FROM disaster d
        LEFT JOIN victim v
            ON d.Disaster_ID = v.Disaster_ID
        WHERE d.Status = 'Active'
        GROUP BY
            d.Disaster_ID,
            d.Disaster_Name;

    -- Handler for cursor completion
    DECLARE CONTINUE HANDLER FOR NOT FOUND
        SET done = 1;

    -- Create temporary table for cursor-generated report
    DROP TEMPORARY TABLE IF EXISTS Cursor_Disaster_Report;

    CREATE TEMPORARY TABLE Cursor_Disaster_Report (
        Disaster_ID VARCHAR(10),
        Disaster_Name VARCHAR(100),
        Total_Victims INT
    );

    -- Open cursor
    OPEN disaster_cursor;

    -- Process each active disaster
    cursor_loop: LOOP

        FETCH disaster_cursor
        INTO v_Disaster_ID,
             v_Disaster_Name,
             v_Victim_Count;

        IF done = 1 THEN
            LEAVE cursor_loop;
        END IF;

        INSERT INTO Cursor_Disaster_Report
        (
            Disaster_ID,
            Disaster_Name,
            Total_Victims
        )
        VALUES
        (
            v_Disaster_ID,
            v_Disaster_Name,
            v_Victim_Count
        );

    END LOOP;

    -- Close cursor
    CLOSE disaster_cursor;

    -- Display cursor-generated report
    SELECT
        Disaster_ID,
        Disaster_Name,
        Total_Victims
    FROM Cursor_Disaster_Report;

    -- Remove temporary table
    DROP TEMPORARY TABLE IF EXISTS Cursor_Disaster_Report;

END$$

CREATE PROCEDURE `Get_Disaster_Report`(
    IN p_Disaster_ID VARCHAR(10)
)
BEGIN

    SELECT
        d.Disaster_ID,
        d.Disaster_Name,
        d.Location,
        d.Severity,
        d.Status,
        COUNT(DISTINCT v.Victim_ID) AS Total_Victims,
        COUNT(DISTINCT va.Volunteer_ID) AS Total_Volunteers,
        COUNT(DISTINCT s.Shelter_ID) AS Total_Shelters,
        COUNT(DISTINCT rr.Request_ID) AS Total_Relief_Requests
    FROM disaster d
    LEFT JOIN victim v
        ON d.Disaster_ID = v.Disaster_ID
    LEFT JOIN volunteer_assignment va
        ON d.Disaster_ID = va.Disaster_ID
    LEFT JOIN shelter s
        ON d.Disaster_ID = s.Disaster_ID
    LEFT JOIN relief_request rr
        ON d.Disaster_ID = rr.Disaster_ID
    WHERE d.Disaster_ID = p_Disaster_ID
    GROUP BY
        d.Disaster_ID,
        d.Disaster_Name,
        d.Location,
        d.Severity,
        d.Status;

END$$

CREATE PROCEDURE `Get_Pending_Relief_Requests`()
BEGIN

    SELECT
        r.Request_ID,
        v.Name AS Victim_Name,
        d.Disaster_Name,
        res.Resource_Name,
        r.Quantity_Requested,
        r.Request_Date,
        r.Priority,
        r.Status
    FROM relief_request r
    JOIN victim v
        ON r.Victim_ID = v.Victim_ID
    JOIN disaster d
        ON r.Disaster_ID = d.Disaster_ID
    JOIN resource res
        ON r.Resource_ID = res.Resource_ID
    WHERE r.Status = 'Pending'
    ORDER BY r.Priority, r.Request_Date;

END$$

DELIMITER ;
