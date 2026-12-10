package model;

import java.time.LocalDate;

public class ShelterRegistration {

    private String registrationId;
    private String victimId;
    private String shelterId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;

    public ShelterRegistration() {
    }

    public ShelterRegistration(String registrationId,
                               String victimId,
                               String shelterId,
                               LocalDate checkInDate,
                               LocalDate checkOutDate,
                               String status) {

        this.registrationId = registrationId;
        this.victimId = victimId;
        this.shelterId = shelterId;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = status;
    }

    public String getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(String registrationId) {
        this.registrationId = registrationId;
    }

    public String getVictimId() {
        return victimId;
    }

    public void setVictimId(String victimId) {
        this.victimId = victimId;
    }

    public String getShelterId() {
        return shelterId;
    }

    public void setShelterId(String shelterId) {
        this.shelterId = shelterId;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return registrationId + " | "
                + victimId + " | "
                + shelterId + " | "
                + checkInDate + " | "
                + checkOutDate + " | "
                + status;
    }
}