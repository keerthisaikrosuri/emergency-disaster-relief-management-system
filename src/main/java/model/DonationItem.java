package model;

public class DonationItem {

    private String donationItemId;
    private String donationId;
    private String resourceId;
    private int quantity;
    private String description;

    public DonationItem() {
    }

    public DonationItem(String donationItemId,
                        String donationId,
                        String resourceId,
                        int quantity,
                        String description) {

        this.donationItemId = donationItemId;
        this.donationId = donationId;
        this.resourceId = resourceId;
        this.quantity = quantity;
        this.description = description;
    }

    public String getDonationItemId() {
        return donationItemId;
    }

    public void setDonationItemId(String donationItemId) {
        this.donationItemId = donationItemId;
    }

    public String getDonationId() {
        return donationId;
    }

    public void setDonationId(String donationId) {
        this.donationId = donationId;
    }

    public String getResourceId() {
        return resourceId;
    }

    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return donationItemId + " | "
                + donationId + " | "
                + resourceId + " | "
                + quantity + " | "
                + description;
    }
}
