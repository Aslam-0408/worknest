package com.example.workerapp;

public class Worker {

    private String name;
    private String email;
    private String password;
    private String mobile;
    private String age;
    private String address;
    private String education;
    private String skills;
    private String experience;
    private String category;   // ✅ ADDED

    // 🔹 REQUIRED empty constructor for Firebase
    public Worker() {
    }

    // 🔹 Full constructor (UPDATED)
    public Worker(String name, String email, String password, String mobile,
                  String age, String address, String education,
                  String skills, String experience, String category) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.mobile = mobile;
        this.age = age;
        this.address = address;
        this.education = education;
        this.skills = skills;
        this.experience = experience;
        this.category = category; // ✅
    }

    // 🔹 Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getMobile() {
        return mobile;
    }

    public String getAge() {
        return age;
    }

    public String getAddress() {
        return address;
    }

    public String getEducation() {
        return education;
    }

    public String getSkills() {
        return skills;
    }

    public String getExperience() {
        return experience;
    }

    public String getCategory() {   // ✅
        return category;
    }

    // 🔹 Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public void setCategory(String category) { // ✅
        this.category = category;
    }
}
