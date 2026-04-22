package com.nhahang.view;

import com.nhahang.dao.ChiTietHoaDonDAO;
import com.nhahang.dao.HoaDonDAO;
import com.nhahang.model.MonBanChay;

import java.util.List;
import java.util.Scanner;

public class ThongKeDoanhThuView {
    private HoaDonDAO hoaDonDAO = new HoaDonDAO();
    private ChiTietHoaDonDAO chiTietHoaDonDAO = new ChiTietHoaDonDAO();
    private Scanner sc = new Scanner(System.in);

    public void menuThongKe() {
        int choice;

        do {
            System.out.println("\n===== THONG KE DOANH THU =====");
            System.out.println("1. Thong ke theo ngay");
            System.out.println("2. Thong ke theo thang");
            System.out.println("3. Thong ke theo nam");
            System.out.println("4. Mon ban chay");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    hoaDonDAO.thongKeTheoNgay();
                    break;
                case 2:
                    hoaDonDAO.thongKeTheoThang();
                    break;
                case 3:
                    hoaDonDAO.thongKeTheoNam();
                    break;
                case 4:
                    hienThiMonBanChay();
                    break;
                case 0:
                    System.out.println("Thoat thong ke.");
                    break;
                default:
                    System.out.println("Lua chon khong hop le.");
            }
        } while (choice != 0);
    }

    private void hienThiMonBanChay() {
        List<MonBanChay> list = chiTietHoaDonDAO.getMonBanChay();

        if (list.isEmpty()) {
            System.out.println("Khong co du lieu mon ban chay.");
            return;
        }

        System.out.println("===== MON BAN CHAY =====");
        for (MonBanChay mon : list) {
            StringBuilder bar = new StringBuilder();
            for (int i = 0; i < mon.getTotalQuantity(); i++) {
                bar.append("|");
            }

            System.out.println(mon.getFoodName() + " - " + mon.getTotalQuantity() + " " + bar);
        }
    }
}