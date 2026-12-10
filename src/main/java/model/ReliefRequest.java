package model;

import java.time.LocalDate;

public class ReliefRequest {

    private String requestId;
    private String disasterId;
    private String victimId;
    private String resourceId;
    private int quantityRequested;
    private LocalDate requestDate;
    private String priority;
    private String status;

    public ReliefRequest() {
    }

    public ReliefRequest(String requestId,
                         String disasterId,
                         String victimId,
                         String resourceId,
                         int quantityRequested,
                         LocalDate requestDate,
                         String priority,
                         String status) {

        this.requestId = requestId;
        this.disasterId = disasterId;
        this.victimId = victimId;
        this.resourceId = resourceId;
        this.quantityRequested = quantityRequested;
        this.requestDate = requestDate;
        this.priority = priority;
        this.status = status;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getDisasterId() {
        return disasterId;
    }

    public void setDisasterId(String disasterId) {
        this.disasterId = disasterId;
    }

    public String getVictimId() {
        return victimId;
    }

    public void setVictimId(String victimId) {
        this.victimId = victimId;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public int getQuantityRequested() {
        return quantityRequested;
    }

    public void setQuantityRequested(int quantityRequested) {
        this.quantityRequested = quantityRequested;
    }

    public LocalDate getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(LocalDate requestDate) {
        this.requestDate = requestDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return requestId + " | "
                + disasterId + " | "
                + victimId + " | "
                + resourceId + " | "
                + quantityRequested + " | "
                + requestDate + " | "
                + priority + " | "
                + status;
    }
}
