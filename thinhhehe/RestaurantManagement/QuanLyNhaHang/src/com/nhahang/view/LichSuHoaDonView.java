package com.nhahang.view;

import com.nhahang.dao.ChiTietHoaDonDAO;
import com.nhahang.dao.FoodD;
import com.nhahang.dao.HoaDonDAO;
import com.nhahang.model.ChiTietHoaDon;
import com.nhahang.model.Food;
import com.nhahang.model.HoaDon;

import java.util.List;
import java.util.Scanner;

public class LichSuHoaDonView {
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private ChiTietHoaDonDAO chiTietHoaDonDAO = new ChiTietHoaDonDAO();
    private FoodD foodD = new FoodD();
    private Scanner sc = new Scanner(System.in);

    public void hienThiTatCaHoaDon() {
        List<HoaDon> list = hoaDonDAO.getAllHoaDon();
        if (list.isEmpty()) {
            System.out.println("Khong co hoa don nao.");
            return;
        }

        for (HoaDon hd : list) {
            System.out.println("Ma HD: " + hd.getBillId()
                    + " | NV: " + hd.getEmployeeId()
                    + " | Ban: " + hd.getTableId()
                    + " | Ngay: " + hd.getCreatedAt()
                    + " | Tong: " + hd.getTotalAmount()
                    + " | Trang thai: " + hd.getStatus());
        }
    }

    public void timTheoNgay() {
        System.out.print("Nhap ngay (yyyy-MM-dd): ");
        String date = sc.nextLine();

        List<HoaDon> list = hoaDonDAO.findByDate(date);
        if (list.isEmpty()) {
            System.out.println("Khong tim thay hoa don nao.");
            return;
        }

        for (HoaDon hd : list) {
            System.out.println("Ma HD: " + hd.getBillId()
                    + " | NV: " + hd.getEmployeeId()
                    + " | Ban: " + hd.getTableId()
                    + " | Tong: " + hd.getTotalAmount()
                    + " | Ngay: " + hd.getCreatedAt());
        }
    }

    public void timTheoNhanVien() {
        System.out.print("Nhap ma nhan vien: ");
        int employeeId = Integer.parseInt(sc.nextLine());

        List<HoaDon> list = hoaDonDAO.findByEmployeeId(employeeId);
        if (list.isEmpty()) {
            System.out.println("Khong tim thay hoa don nao.");
            return;
        }

        for (HoaDon hd : list) {
            System.out.println("Ma HD: " + hd.getBillId()
                    + " | NV: " + hd.getEmployeeId()
                    + " | Ban: " + hd.getTableId()
                    + " | Tong: " + hd.getTotalAmount()
                    + " | Ngay: " + hd.getCreatedAt());
        }
    }

    public void xemChiTietHoaDon() {
        System.out.print("Nhap ma hoa don: ");
        int billId = Integer.parseInt(sc.nextLine());

        List<ChiTietHoaDon> list = chiTietHoaDonDAO.getChiTietByBillId(billId);
        if (list.isEmpty()) {
            System.out.println("Khong co chi tiet hoa don.");
            return;
        }

        System.out.println("===== CHI TIET HOA DON =====");
        for (ChiTietHoaDon ct : list) {
            Food food = foodD.getById(ct.getFoodId());
            String tenMon = (food != null) ? food.getFoodName() : "Khong tim thay";

            System.out.println("Mon: " + tenMon
                    + " | Ma mon: " + ct.getFoodId()
                    + " | So luong: " + ct.getQuantity()
                    + " | Don gia: " + ct.getUnitPrice()
                    + " | Thanh tien: " + ct.getLineTotal());
        }
    }
}