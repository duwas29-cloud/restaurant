package com.nhahang.model;

public class ChiTietHoaDon {
    private int detailId;
    private int billId;
    private int foodId;
    private int quantity;
    private double unitPrice;
    private double lineTotal;

    public ChiTietHoaDon() {
    }

    public ChiTietHoaDon(int detailId, int billId, int foodId, int quantity, double unitPrice, double lineTotal) {
        this.detailId = detailId;
        this.billId = billId;
        this.foodId = foodId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.lineTotal = lineTotal;
    }

    public ChiTietHoaDon(int billId, int foodId, int quantity, double unitPrice, double lineTotal) {
        this.billId = billId;
        this.foodId = foodId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.lineTotal = lineTotal;
    }

    public int getDetailId() {
        return detailId;
    }

    public void setDetailId(int detailId) {
        this.detailId = detailId;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getFoodId() {
        return foodId;
    }

    public void setFoodId(int foodId) {
        this.foodId = foodId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getLineTotal() {
        return lineTotal;
    }

    public void setLineTotal(double lineTotal) {
        this.lineTotal = lineTotal;
    }
}