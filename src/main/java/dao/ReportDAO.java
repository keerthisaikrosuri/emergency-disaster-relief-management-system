package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import config.DBConnection;

public class ReportDAO {

    // =========================================
    // 1. ACTIVE DISASTER REPORT
    // =========================================

    public ResultSet getActiveDisasters() throws SQLException {

        String sql =
                "SELECT Disaster_ID, Disaster_Name, Disaster_Type, " +
                "Location, Severity, Status, Start_Date, End_Date " +
                "FROM Active_Disaster_Overview";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }


    // =========================================
    // 2. RESOURCE STOCK REPORT
    // =========================================

    public ResultSet getResourceStock() throws SQLException {

        String sql =
                "SELECT Resource_ID, Resource_Name, Resource_Type, " +
                "Unit, Quantity_Available, Minimum_Required, Stock_Status " +
                "FROM Resource_Stock_Status";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }


    // =========================================
    // 3. RELIEF REQUEST REPORT
    // =========================================

    public ResultSet getReliefRequests() throws SQLException {

        String sql =
                "SELECT r.Request_ID, " +
                "v.Name AS Victim_Name, " +
                "res.Resource_Name, " +
                "r.Quantity_Requested, " +
                "r.Priority, " +
                "r.Status " +
                "FROM Relief_Request r " +
                "JOIN Victim v ON r.Victim_ID = v.Victim_ID " +
                "JOIN Resource res ON r.Resource_ID = res.Resource_ID " +
                "ORDER BY r.Priority";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }


    // =========================================
    // 4. SHELTER OCCUPANCY REPORT
    // =========================================

    public ResultSet getShelterOccupancy() throws SQLException {

        String sql =
                "SELECT s.Shelter_Name, " +
                "s.Capacity, " +
                "COUNT(sr.Registration_ID) AS Current_Occupancy, " +
                "s.Capacity - COUNT(sr.Registration_ID) AS Available_Spaces " +
                "FROM Shelter s " +
                "LEFT JOIN Shelter_Registration sr " +
                "ON s.Shelter_ID = sr.Shelter_ID " +
                "AND sr.Status = 'Active' " +
                "GROUP BY s.Shelter_ID, s.Shelter_Name, s.Capacity";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }


    // =========================================
    // 5. RESOURCE INVENTORY REPORT
    // =========================================

    public ResultSet getResourceInventory() throws SQLException {

        String sql =
                "SELECT Resource_Name, " +
                "Resource_Type, " +
                "Unit, " +
                "Quantity_Available, " +
                "Minimum_Required, " +
                "CASE " +
                "WHEN Quantity_Available < Minimum_Required " +
                "THEN 'LOW STOCK' " +
                "ELSE 'SUFFICIENT STOCK' " +
                "END AS Stock_Status " +
                "FROM Resource " +
                "ORDER BY Quantity_Available ASC";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }


    // =========================================
    // 6. DISTRIBUTION REPORT
    // =========================================

    public ResultSet getDistributionReport() throws SQLException {

        String sql =
                "SELECT d.Distribution_ID, " +
                "v.Name AS Victim_Name, " +
                "res.Resource_Name, " +
                "d.Quantity_Distributed, " +
                "d.Distribution_Date, " +
                "d.Status " +
                "FROM Distribution d " +
                "JOIN Relief_Request r " +
                "ON d.Request_ID = r.Request_ID " +
                "JOIN Victim v " +
                "ON r.Victim_ID = v.Victim_ID " +
                "JOIN Resource res " +
                "ON d.Resource_ID = res.Resource_ID " +
                "ORDER BY d.Distribution_Date";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }


    // =========================================
    // 7. OVERALL DISASTER REPORT
    // =========================================

    public ResultSet getOverallDisasterReport() throws SQLException {

        String sql =
                "SELECT d.Disaster_Name, " +
                "COUNT(DISTINCT v.Victim_ID) AS Total_Victims, " +
                "COUNT(DISTINCT va.Volunteer_ID) AS Total_Volunteers, " +
                "COUNT(DISTINCT s.Shelter_ID) AS Total_Shelters, " +
                "COUNT(DISTINCT rr.Request_ID) AS Total_Requests " +
                "FROM Disaster d " +
                "LEFT JOIN Victim v " +
                "ON d.Disaster_ID = v.Disaster_ID " +
                "LEFT JOIN Volunteer_Assignment va " +
                "ON d.Disaster_ID = va.Disaster_ID " +
                "LEFT JOIN Shelter s " +
                "ON d.Disaster_ID = s.Disaster_ID " +
                "LEFT JOIN Relief_Request rr " +
                "ON d.Disaster_ID = rr.Disaster_ID " +
                "GROUP BY d.Disaster_ID, d.Disaster_Name";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }


    // =========================================
    // 8. HIGH PRIORITY PENDING REQUESTS
    // =========================================

    public ResultSet getHighPriorityRequests() throws SQLException {

        String sql =
                "SELECT r.Request_ID, " +
                "v.Name AS Victim_Name, " +
                "res.Resource_Name, " +
                "r.Quantity_Requested, " +
                "r.Request_Date, " +
                "r.Priority, " +
                "r.Status " +
                "FROM Relief_Request r " +
                "JOIN Victim v " +
                "ON r.Victim_ID = v.Victim_ID " +
                "JOIN Resource res " +
                "ON r.Resource_ID = res.Resource_ID " +
                "WHERE r.Priority = 'High' " +
                "AND r.Status = 'Pending' " +
                "ORDER BY r.Request_Date";

        Connection con = DBConnection.getConnection();

        PreparedStatement ps =
                con.prepareStatement(sql);

        return ps.executeQuery();
    }
}