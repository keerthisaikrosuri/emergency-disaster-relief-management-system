package model;

import java.time.LocalDate;

public class VolunteerAssignment {

    private String assignmentId;
    private String volunteerId;
    private String disasterId;
    private String role;
    private LocalDate assignedDate;
    private String status;

    public VolunteerAssignment() {
    }

    public VolunteerAssignment(String assignmentId,
                               String volunteerId,
                               String disasterId,
                               String role,
                               LocalDate assignedDate,
                               String status) {

        this.assignmentId = assignmentId;
        this.volunteerId = volunteerId;
        this.disasterId = disasterId;
        this.role = role;
        this.assignedDate = assignedDate;
        this.status = status;
    }

    public String getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(String assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(String volunteerId) {
        this.volunteerId = volunteerId;
    }

    public String getDisasterId() {
        return disasterId;
    }

    public void setDisasterId(String disasterId) {
        this.disasterId = disasterId;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return assignmentId + " | "
                + volunteerId + " | "
                + disasterId + " | "
                + role + " | "
                + assignedDate + " | "
                + status;
    }
}
