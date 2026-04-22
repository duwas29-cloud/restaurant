package com.nhahang.model;

public class MonBanChay {
    private int foodId;
    private String foodName;
    private int totalQuantity;

    public MonBanChay() {
    }

    public MonBanChay(int foodId, String foodName, int totalQuantity) {
        this.foodId = foodId;
        this.foodName = foodName;
        this.totalQuantity = totalQuantity;
    }

    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public int getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(int totalQuantity) {
        this.totalQuantity = totalQuantity;
    }
}