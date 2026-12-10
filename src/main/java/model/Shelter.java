package model;

public class Shelter {

    private String shelterId;
    private String disasterId;
    private String shelterName;
    private String location;
    private Integer capacity;
    private String contactNumber;
    private String status;

    // Empty constructor
    public Shelter() {
    }

    // Full constructor
    public Shelter(String shelterId,
                   String disasterId,
                   String shelterName,
                   String location,
                   Integer capacity,
                   String contactNumber,
                   String status) {

        this.shelterId = shelterId;
        this.disasterId = disasterId;
        this.shelterName = shelterName;
        this.location = location;
        this.capacity = capacity;
        this.contactNumber = contactNumber;
        this.status = status;
    }

    public String getShelterId() {
        return shelterId;
    }

    public void setShelterId(String shelterId) {
        this.shelterId = shelterId;
    }

    public String getDisasterId() {
        return disasterId;
    }

    public void setDisasterId(String disasterId) {
        this.disasterId = disasterId;
    }

    public String getShelterName() {
        return shelterName;
    }

    public void setShelterName(String shelterName) {
        this.shelterName = shelterName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return shelterId + " | "
                + disasterId + " | "
                + shelterName + " | "
                + location + " | "
                + capacity + " | "
                + contactNumber + " | "
                + status;
    }
}