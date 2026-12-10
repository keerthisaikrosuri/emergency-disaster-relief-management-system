package model;

public class Victim {

    private String victimId;
    private String disasterId;
    private String name;
    private Integer age;
    private String gender;
    private String phone;
    private String address;
    private String medicalStatus;
    private String needs;

    public Victim() {
    }

    public Victim(String victimId, String disasterId, String name,
                  Integer age, String gender, String phone,
                  String address, String medicalStatus, String needs) {

        this.victimId = victimId;
        this.disasterId = disasterId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.address = address;
        this.medicalStatus = medicalStatus;
        this.needs = needs;
    }

    public String getVictimId() {
        return victimId;
    }

    public void setVictimId(String victimId) {
        this.victimId = victimId;
    }

    public String getDisasterId() {
        return disasterId;
    }

    public void setDisasterId(String disasterId) {
        this.disasterId = disasterId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMedicalStatus() {
        return medicalStatus;
    }

    public void setMedicalStatus(String medicalStatus) {
        this.medicalStatus = medicalStatus;
    }

    public String getNeeds() {
        return needs;
    }

    public void setNeeds(String needs) {
        this.needs = needs;
    }

    @Override
    public String toString() {
        return victimId + " | "
                + name + " | "
                + disasterId + " | "
                + age + " | "
                + gender + " | "
                + medicalStatus + " | "
                + needs;
    }
}
