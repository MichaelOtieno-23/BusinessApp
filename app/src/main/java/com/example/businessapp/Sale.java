package com.example.businessapp;

import java.util.Date;

public class Sale {
    public String userId;
    public String userName;
    public String branchId;
    public String branchName;
    public String drinkId;
    public String drinkName;
    public int quantity;
    public double totalPrice;
    public Date timestamp;

    public Sale() {}

    public Sale(String userId, String userName, String branchId, String branchName, 
                String drinkId, String drinkName, int quantity, double totalPrice, Date timestamp) {
        this.userId = userId;
        this.userName = userName;
        this.branchId = branchId;
        this.branchName = branchName;
        this.drinkId = drinkId;
        this.drinkName = drinkName;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.timestamp = timestamp;
    }
}