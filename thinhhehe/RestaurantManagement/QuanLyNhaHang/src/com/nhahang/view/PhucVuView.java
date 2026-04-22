package com.nhahang.view;

import com.nhahang.dao.BanAnDAO;
import com.nhahang.dao.DatBanDAO;
import com.nhahang.dao.OrderDAO;
import com.nhahang.dao.FoodD;
import com.nhahang.model.BanAn;
import com.nhahang.model.Food;
import com.nhahang.model.Booking;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

public class PhucVuView {
    private BanAnDAO banAnDAO = new BanAnDAO();
    private DatBanDAO datBanDAO = new DatBanDAO();
    private OrderDAO orderDAO = new OrderDAO();
    private FoodD foodDAO = new FoodD();
    private Scanner scanner = new Scanner(System.in);

    public void showMenu() {
        while (true) {
            System.out.println("\n=== HE THONG QUAN LY PHUC VU (Thanh vien 3) ===");
            System.out.println("1. Xem danh sach ban an");
            System.out.println("2. Dat ban truoc");
            System.out.println("3. Khach goi mon (Order)");
            System.out.println("4. Confirm dat ban");
            System.out.println("5. Xem mon da goi");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so!");
                continue;
            }

            switch (choice) {
                case 1:
                    quanLyBanAn();
                    break;
                case 2:
                    datBan();
                    break;
                case 3:
                    goiMon();
                    break;
                case 4:
                    confirmDatBan();
                    break;
                case 5:
                    xemMonDaGoi();
                    break;
                case 0:
                    System.out.println("Da thoat module Phuc vu.");
                    return;
                default:
                    System.out.println("Chuc nang khong hop le!");
            }
        }
    }

    private void quanLyBanAn() {
        System.out.println("\n--- DANH SACH BAN AN ---");
        System.out.println(String.format("%-8s %-12s %-20s", "Ban ID", "Trang thai", "Thong tin dat ban"));
        System.out.println("---------------------------------------------------------------");
        List<BanAn> tables = banAnDAO.getAllTables();
        for (BanAn ban : tables) {
            String bookingInfo = "-";
            if (!ban.getTrangThai().equals("Empty")) {
                List<Booking> bookings = datBanDAO.getBookingsByTableId(ban.getId());
                if (!bookings.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    for (Booking b : bookings) {
                        sb.append(b.getCustomerName())
                                .append(" (")
                                .append(b.getCustomerPhone())
                                .append(") ")
                                .append(b.getBookingTime())
                                .append(" [")
                                .append(b.getStatus())
                                .append("] ");
                    }
                    bookingInfo = sb.toString().trim();
                }
            }
            System.out.println(String.format("%-8s %-12s %-20s", ban.getId(),
                    ban.getTrangThai().equals("Empty") ? "Trong" : "Co khach", bookingInfo));
        }
    }

    private void datBan() {
        System.out.println("\n--- DAT BAN TRUOC ---");
        try {
            System.out.print("Nhap ID ban muon dat: ");
            int tableId = Integer.parseInt(scanner.nextLine());
            System.out.print("Ten khach hang: ");
            String name = scanner.nextLine();
            System.out.print("So dien thoai: ");
            String phone = scanner.nextLine();

            // Gia lap thoi gian khach den la 1 tieng sau (3600000 ms)
            Timestamp bookingTime = new Timestamp(System.currentTimeMillis() + 3600000);

            if (datBanDAO.createBooking(tableId, name, phone, bookingTime)) {
                System.out.println("Dat ban thanh cong cho " + name + " luc " + bookingTime);
            } else {
                System.out.println("Dat ban that bai! Ban nay co the dang khong trong.");
            }
        } catch (Exception e) {
            System.out.println("Loi nhap lieu!");
        }
    }

    private void confirmDatBan() {
        System.out.println("\n--- XAC NHAN DAT BAN ---");
        try {
            System.out.print("Nhap ID dat ban can xac nhan: ");
            int bookingId = Integer.parseInt(scanner.nextLine());
            if (datBanDAO.confirmBooking(bookingId)) {
                System.out.println("Xac nhan dat ban thanh cong.");
            } else {
                System.out.println("Xac nhan dat ban that bai. Kiem tra lai ID dat ban.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Loi nhap lieu! Vui long nhap so hop le.");
        }
    }

    private void hienThiThucDon() {
        System.out.println("\n--- THUC DON NHA HANG ---");
        List<Food> menu = foodDAO.getAllFoods();

        if (menu.isEmpty()) {
            System.out.println("Thuc don dang trong!");
            return;
        }

        for (Food f : menu) {
            // Chi hien thi cac mon an co trang thai Available
            if (f.isAvailable()) {
                System.out.println("[ID: " + f.getId() + "] "
                        + f.getFoodName()
                        + " (" + f.getCategoryName() + ") "
                        + " - Gia: " + f.getPrice() + " VND");
            }
        }
        System.out.println("-------------------------");
    }

    private void goiMon() {
        System.out.println("\n--- GOI MON (ORDER) ---");
        try {
            System.out.print("Nhap ID ban khach ngoi: ");
            int tableId = Integer.parseInt(scanner.nextLine());

            // In thuc don cho khach chon
            hienThiThucDon();

            boolean hasOrdered = false;

            // Vong lap goi mon lien tuc
            while (true) {
                System.out.print("\nNhap ID mon an (Hoac nhap '0' de thoat): ");
                int foodId = Integer.parseInt(scanner.nextLine());

                if (foodId == 0) {
                    if (hasOrdered) {
                        System.out.println("=> Da chot danh sach mon cho ban " + tableId + "!");
                    } else {
                        System.out.println("=> Da huy goi mon.");
                    }
                    break;
                }

                System.out.print("Nhap so luong: ");
                int quantity = Integer.parseInt(scanner.nextLine());

                // Lay thong tin mon an tu CSDL thong qua DAO cua Thanh vien 2
                Food food = foodDAO.getById(foodId);

                // Kiem tra mon an co ton tai va co dang mo ban khong
                if (food == null || !food.isAvailable()) {
                    System.out.println("Loi: Mon an khong ton tai hoac da het! Vui long chon lai.");
                    continue;
                }

                double price = food.getPrice();

                // Luu vao CSDL chi tiet goi mon
                if (orderDAO.addFoodToTable(tableId, foodId, quantity, price)) {
                    System.out
                            .println("+ Da them mon (" + food.getFoodName() + " x" + quantity + ") vao ban " + tableId);
                    hasOrdered = true;
                } else {
                    System.out.println("- Loi: Khong the them mon. Vui long kiem tra lai ID ban.");
                    break;
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Loi nhap lieu! Vui long chi nhap so. Qua trinh bi gian doan.");
        }
    }

    private void xemMonDaGoi() {
        System.out.println("\n--- XEM MON DA GOI THEO BAN ---");
        try {
            System.out.print("Nhap ID ban muon xem: ");
            int tableId = Integer.parseInt(scanner.nextLine());
            List<com.nhahang.model.OrderDetail> orderDetails = orderDAO.getOrderDetailByTable(tableId);
            if (orderDetails.isEmpty()) {
                System.out.println("Ban nay chua goi mon hoac da thanh toan.");
                return;
            }
            System.out.println(String.format("%-6s %-25s %-10s %-12s %-12s", "ID", "Ten mon", "So luong", "Don gia",
                    "Thanh tien"));
            System.out.println("----------------------------------------------------------------------------");
            for (com.nhahang.model.OrderDetail od : orderDetails) {
                com.nhahang.model.Food food = foodDAO.getById(od.getFoodId());
                String foodName = food != null ? food.getFoodName() : "Unknown";
                double subtotal = od.getPriceAtTime() * od.getQuantity();
                System.out.println(String.format("%-6s %-25s %-10s %-12.2f %-12.2f", od.getId(), foodName,
                        od.getQuantity(), od.getPriceAtTime(), subtotal));
            }
        } catch (NumberFormatException e) {
            System.out.println("Loi nhap lieu! Vui long nhap so hop le.");
        }
    }

    public static void main(String[] args) {
        PhucVuView view = new PhucVuView();
        view.showMenu();
    }
}