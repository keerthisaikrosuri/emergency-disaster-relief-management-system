package model;

public class Resource {

    private String resourceId;
    private String resourceName;
    private String resourceType;
    private String unit;
    private Integer quantityAvailable;
    private Integer minimumRequired;

    public Resource() {
    }

    public Resource(String resourceId,
                    String resourceName,
                    String resourceType,
                    String unit,
                    Integer quantityAvailable,
                    Integer minimumRequired) {

        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.resourceType = resourceType;
        this.unit = unit;
        this.quantityAvailable = quantityAvailable;
        this.minimumRequired = minimumRequired;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getResourceName() {
        return resourceName;
    }

    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public String getResourceType() {
        return resourceType;
    }

    public void setResourceType(String resourceType) {
        this.resourceType = resourceType;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Integer getQuantityAvailable() {
        return quantityAvailable;
    }

    public void setQuantityAvailable(Integer quantityAvailable) {
        this.quantityAvailable = quantityAvailable;
    }

    public Integer getMinimumRequired() {
        return minimumRequired;
    }

    public void setMinimumRequired(Integer minimumRequired) {
        this.minimumRequired = minimumRequired;
    }

    @Override
    public String toString() {
        return resourceId + " | "
                + resourceName + " | "
                + resourceType + " | "
                + unit + " | "
                + quantityAvailable + " | "
                + minimumRequired;
    }
}
