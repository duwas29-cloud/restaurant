package com.nhahang.dao;

import com.nhahang.model.ChiTietHoaDon;
import com.nhahang.model.MonBanChay;
import com.nhahang.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ChiTietHoaDonDAO {

    public boolean insertChiTietHoaDon(ChiTietHoaDon ct) {
        String sql = "INSERT INTO BillDetails (bill_id, food_id, quantity, unit_price, line_total) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ct.getBillId());
            ps.setInt(2, ct.getFoodId());
            ps.setInt(3, ct.getQuantity());
            ps.setDouble(4, ct.getUnitPrice());
            ps.setDouble(5, ct.getLineTotal());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            System.out.println("Loi khi them chi tiet hoa don: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    public List<ChiTietHoaDon> getChiTietByBillId(int billId) {
        List<ChiTietHoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM BillDetails WHERE bill_id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, billId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    ChiTietHoaDon ct = new ChiTietHoaDon();
                    ct.setDetailId(rs.getInt("detail_id"));
                    ct.setBillId(rs.getInt("bill_id"));
                    ct.setFoodId(rs.getInt("food_id"));
                    ct.setQuantity(rs.getInt("quantity"));
                    ct.setUnitPrice(rs.getDouble("unit_price"));
                    ct.setLineTotal(rs.getDouble("line_total"));
                    list.add(ct);
                }
            }

        } catch (Exception e) {
            System.out.println("Loi khi lay chi tiet hoa don: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public List<MonBanChay> getMonBanChay() {
        List<MonBanChay> list = new ArrayList<>();

        String sql = "SELECT f.id, f.foodName, SUM(bd.quantity) AS total_quantity " +
                     "FROM BillDetails bd " +
                     "JOIN Food f ON bd.food_id = f.id " +
                     "GROUP BY f.id, f.foodName " +
                     "ORDER BY total_quantity DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MonBanChay mon = new MonBanChay(
                        rs.getInt("id"),
                        rs.getString("foodName"),
                        rs.getInt("total_quantity")
                );
                list.add(mon);
            }

        } catch (Exception e) {
            System.out.println("Loi khi thong ke mon ban chay: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }
}