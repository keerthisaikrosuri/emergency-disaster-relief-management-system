package model;

import java.time.LocalDate;

public class Disaster {

    private String disasterId;
    private String disasterName;
    private String disasterType;
    private String location;
    private LocalDate startDate;
    private LocalDate endDate;
    private String severity;
    private String status;
    private String description;

    // Empty constructor
    public Disaster() {
    }

    // Constructor with all fields
    public Disaster(String disasterId, String disasterName,
                    String disasterType, String location,
                    LocalDate startDate, LocalDate endDate,
                    String severity, String status,
                    String description) {

        this.disasterId = disasterId;
        this.disasterName = disasterName;
        this.disasterType = disasterType;
        this.location = location;
        this.startDate = startDate;
        this.endDate = endDate;
        this.severity = severity;
        this.status = status;
        this.description = description;
    }

    public String getDisasterId() {
        return disasterId;
    }

    public void setDisasterId(String disasterId) {
        this.disasterId = disasterId;
    }

    public String getDisasterName() {
        return disasterName;
    }

    public void setDisasterName(String disasterName) {
        this.disasterName = disasterName;
    }

    public String getDisasterType() {
        return disasterType;
    }

    public void setDisasterType(String disasterType) {
        this.disasterType = disasterType;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public String getSeverity() {
        return severity;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Disaster{" +
                "disasterId='" + disasterId + '\'' +
                ", disasterName='" + disasterName + '\'' +
                ", disasterType='" + disasterType + '\'' +
                ", location='" + location + '\'' +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", severity='" + severity + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
