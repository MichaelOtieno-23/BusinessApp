package com.example.businessapp;

public class User {
    public String name;
    public String email;
    public String phone;
    public String role; // "customer" or "owner"

    public User() {}

    public User(String name, String email, String phone, String role) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.role = role;
    }
}