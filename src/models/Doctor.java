package models;

import enums.Gender;

public class Doctor {
    private Long id;
    private String fullName;
    private String lastName;
    private Gender gender;
    private int ExperienceYear;

    public Doctor() {
    }

    public Doctor(Long id, String fullName, String lastName, Gender gender, int experienceYear) {
        this.id = id;
        this.fullName = fullName;
        this.lastName = lastName;
        this.gender = gender;
        ExperienceYear = experienceYear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public int getExperienceYear() {
        return ExperienceYear;
    }

    public void setExperienceYear(int experienceYear) {
        ExperienceYear = experienceYear;
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", gender=" + gender +
                ", ExperienceYear=" + ExperienceYear +
                '}';
    }
}
