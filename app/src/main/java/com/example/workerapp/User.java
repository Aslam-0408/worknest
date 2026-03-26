package com.example.workerapp;

public class User {

    private String name;
    private String email;
    private String password;
    private String mobile;
    private String address;

    // 🔹 REQUIRED empty constructor for Firebase
    public User() {
    }

    // 🔹 Constructor
    public User(String name, String email, String password,
                String mobile, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.mobile = mobile;
        this.address = address;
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

    public String getAddress() {
        return address;
    }

    // 🔹 Setters (optional but recommended)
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

    public void setAddress(String address) {
        this.address = address;
    }
}
