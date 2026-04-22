package com.nhahang.view;

import com.nhahang.dao.FoodD;
import com.nhahang.model.ChiTietHoaDon;
import com.nhahang.model.Food;
import com.nhahang.service.ThanhToanService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ThanhToanView {
    private Scanner sc = new Scanner(System.in);
    private ThanhToanService thanhToanService = new ThanhToanService();
    private FoodD foodD = new FoodD();

    public void thanhToan() {
        List<ChiTietHoaDon> dsMon = new ArrayList<>();

        System.out.print("Nhap ma nhan vien: ");
        int employeeId = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap ma ban: ");
        int tableId = Integer.parseInt(sc.nextLine());

        System.out.print("Nhap so luong mon trong hoa don: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("=== Mon thu " + (i + 1) + " ===");

            ChiTietHoaDon ct = new ChiTietHoaDon();

            System.out.print("Nhap ma mon: ");
            int foodId = Integer.parseInt(sc.nextLine());
            ct.setFoodId(foodId);

            System.out.print("Nhap so luong: ");
            int quantity = Integer.parseInt(sc.nextLine());
            ct.setQuantity(quantity);

            Food food = foodD.getById(foodId);
            if (food == null) {
                System.out.println("Khong tim thay ma mon. Bo qua mon nay.");
                continue;
            }

            double unitPrice = food.getPrice();
            ct.setUnitPrice(unitPrice);
            ct.setLineTotal(quantity * unitPrice);

            dsMon.add(ct);

            System.out.println("Ten mon: " + food.getFoodName());
            System.out.println("Don gia lay tu DB: " + unitPrice);
            System.out.println("Thanh tien: " + ct.getLineTotal());
        }

        if (dsMon.isEmpty()) {
            System.out.println("Khong co mon hop le de thanh toan.");
            return;
        }

        System.out.print("Nhap phan tram giam gia (%): ");
        double discountPercent = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap phan tram thue (%): ");
        double taxPercent = Double.parseDouble(sc.nextLine());

        int billId = thanhToanService.lapHoaDon(employeeId, tableId, dsMon, discountPercent, taxPercent);

        if (billId != -1) {
            System.out.println("Thanh toan thanh cong. Ma hoa don: " + billId);
            inHoaDon(billId, dsMon, discountPercent, taxPercent);
        } else {
            System.out.println("Thanh toan that bai.");
        }
    }

    public void inHoaDon(int billId, List<ChiTietHoaDon> dsMon, double discountPercent, double taxPercent) {
        double subtotal = 0;
        System.out.println("\n========== HOA DON ==========");
        System.out.println("Ma hoa don: " + billId);

        for (ChiTietHoaDon ct : dsMon) {
            Food food = foodD.getById(ct.getFoodId());
            String tenMon = (food != null) ? food.getFoodName() : "Khong tim thay";

            subtotal += ct.getLineTotal();

            System.out.println("Mon: " + tenMon
                    + " | Ma mon: " + ct.getFoodId()
                    + " | So luong: " + ct.getQuantity()
                    + " | Don gia: " + ct.getUnitPrice()
                    + " | Thanh tien: " + ct.getLineTotal());
        }

        double discount = subtotal * discountPercent / 100.0;
        double tax = (subtotal - discount) * taxPercent / 100.0;
        double total = subtotal - discount + tax;

        System.out.println("------------------------------------");
        System.out.println("Tam tinh: " + subtotal);
        System.out.println("Giam gia: " + discount);
        System.out.println("Thue: " + tax);
        System.out.println("Tong thanh toan: " + total);
        System.out.println("====================================\n");
    }
}