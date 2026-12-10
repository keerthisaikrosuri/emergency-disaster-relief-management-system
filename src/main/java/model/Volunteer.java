package model;

public class Volunteer {

    private String volunteerId;
    private String name;
    private Integer age;
    private String phone;
    private String email;
    private String skill;
    private String availability;
    private String status;

    public Volunteer() {
    }

    public Volunteer(String volunteerId, String name, Integer age,
                     String phone, String email, String skill,
                     String availability, String status) {

        this.volunteerId = volunteerId;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.email = email;
        this.skill = skill;
        this.availability = availability;
        this.status = status;
    }

    public String getVolunteerId() {
        return volunteerId;
    }

    public void setVolunteerId(String volunteerId) {
        this.volunteerId = volunteerId;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    public String getAvailability() {
        return availability;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return volunteerId + " | "
                + name + " | "
                + age + " | "
                + phone + " | "
                + email + " | "
                + skill + " | "
                + availability + " | "
                + status;
    }
}
