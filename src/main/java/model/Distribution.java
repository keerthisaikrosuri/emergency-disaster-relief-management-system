package model;

import java.time.LocalDate;

public class Distribution {

    private String distributionId;
    private String requestId;
    private String resourceId;
    private int quantityDistributed;
    private LocalDate distributionDate;
    private String status;

    public Distribution() {
    }

    public Distribution(String distributionId,
                        String requestId,
                        String resourceId,
                        int quantityDistributed,
                        LocalDate distributionDate,
                        String status) {

        this.distributionId = distributionId;
        this.requestId = requestId;
        this.resourceId = resourceId;
        this.quantityDistributed = quantityDistributed;
        this.distributionDate = distributionDate;
        this.status = status;
    }

    public String getDistributionId() {
        return distributionId;
    }

    public void setDistributionId(String distributionId) {
        this.distributionId = distributionId;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public int getQuantityDistributed() {
        return quantityDistributed;
    }

    public void setQuantityDistributed(int quantityDistributed) {
        this.quantityDistributed = quantityDistributed;
    }

    public LocalDate getDistributionDate() {
        return distributionDate;
    }

    public void setDistributionDate(LocalDate distributionDate) {
        this.distributionDate = distributionDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return distributionId + " | "
                + requestId + " | "
                + resourceId + " | "
                + quantityDistributed + " | "
                + distributionDate + " | "
                + status;
    }
}
