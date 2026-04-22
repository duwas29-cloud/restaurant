package com.nhahang.model;

public class Food {
    private int id;
    private String foodName;
    private double price;
    private int categoryId;
    private String status;
    private String categoryName;
    
    public Food(){}
    public Food (int id, String foodName, double price,int categoryId, String status){
        this.id= id;
        this.foodName = foodName;
        this.price = price;
        this.categoryId=categoryId;
        this.status = status;
    }

    public Food(String foodName, double price,int categoryId, String status){
        this.foodName = foodName;
        this.price = price;
        this.categoryId=categoryId;
        this.status = status;
    }

    public String displayFood(){
        return "[" + id + "] - " + 
                foodName + " - " + 
                price + " - " + 
                status;  
    }
  
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public double getPrice() {
        return price;
    }

      public void setPrice(double price){
        this.price = price;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Boolean isAvailable(){
        if("Available".equals(status)){
            return true;
        }
        else return false;
    }  

    @Override
    public String toString(){
        return displayFood();
    }
    public String getCategoryName() {
        return categoryName;
    }
    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}
