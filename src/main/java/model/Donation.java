package model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Donation {

    private String donationId;
    private String disasterId;
    private String donorName;
    private String donorType;
    private String phone;
    private String donationType;
    private BigDecimal amount;
    private LocalDate donationDate;

    public Donation() {
    }

    public Donation(String donationId,
                    String disasterId,
                    String donorName,
                    String donorType,
                    String phone,
                    String donationType,
                    BigDecimal amount,
                    LocalDate donationDate) {

        this.donationId = donationId;
        this.disasterId = disasterId;
        this.donorName = donorName;
        this.donorType = donorType;
        this.phone = phone;
        this.donationType = donationType;
        this.amount = amount;
        this.donationDate = donationDate;
    }

    public String getDonationId() {
        return donationId;
    }

    public void setDonationId(String donationId) {
        this.donationId = donationId;
    }

    public String getDisasterId() {
        return disasterId;
    }

    public void setDisasterId(String disasterId) {
        this.disasterId = disasterId;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getDonorType() {
        return donorType;
    }

    public void setDonorType(String donorType) {
        this.donorType = donorType;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDonationType() {
        return donationType;
    }

    public void setDonationType(String donationType) {
        this.donationType = donationType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDate getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(LocalDate donationDate) {
        this.donationDate = donationDate;
    }

    @Override
    public String toString() {
        return donationId + " | "
                + disasterId + " | "
                + donorName + " | "
                + donorType + " | "
                + phone + " | "
                + donationType + " | "
                + amount + " | "
                + donationDate;
    }
}
