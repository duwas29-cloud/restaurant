package com.nhahang.model;

import java.util.Date;

public class HoaDon {
    private int billId;
    private int employeeId;
    private int tableId;
    private Date createdAt;
    private double subtotal;
    private double discount;
    private double tax;
    private double totalAmount;
    private String status;

    public HoaDon() {
    }

    public HoaDon(int billId, int employeeId, int tableId, Date createdAt,
                  double subtotal, double discount, double tax,
                  double totalAmount, String status) {
        this.billId = billId;
        this.employeeId = employeeId;
        this.tableId = tableId;
        this.createdAt = createdAt;
        this.subtotal = subtotal;
        this.discount = discount;
        this.tax = tax;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public HoaDon(int employeeId, int tableId, Date createdAt,
                  double subtotal, double discount, double tax,
                  double totalAmount, String status) {
        this.employeeId = employeeId;
        this.tableId = tableId;
        this.createdAt = createdAt;
        this.subtotal = subtotal;
        this.discount = discount;
        this.tax = tax;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public int getBillId() {
        return billId;
    }

    public void setBillId(int billId) {
        this.billId = billId;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public int getTableId() {
        return tableId;
    }

    public void setTableId(int tableId) {
        this.tableId = tableId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getTax() {
        return tax;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}