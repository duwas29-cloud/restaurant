package com.nhahang.dao;

import com.nhahang.model.HoaDon;
import com.nhahang.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoaDonDAO {

    public int insertHoaDon(HoaDon hoaDon) {
        String sql = "INSERT INTO Bills (employee_id, table_id, created_at, subtotal, discount, tax, total_amount, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, hoaDon.getEmployeeId());
            ps.setInt(2, hoaDon.getTableId());
            ps.setTimestamp(3, new Timestamp(hoaDon.getCreatedAt().getTime()));
            ps.setDouble(4, hoaDon.getSubtotal());
            ps.setDouble(5, hoaDon.getDiscount());
            ps.setDouble(6, hoaDon.getTax());
            ps.setDouble(7, hoaDon.getTotalAmount());
            ps.setString(8, hoaDon.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Loi khi them hoa don: " + e.getMessage());
            e.printStackTrace();
        }

        return -1;
    }

    public List<HoaDon> getAllHoaDon() {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM Bills ORDER BY created_at DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setBillId(rs.getInt("bill_id"));
                hd.setEmployeeId(rs.getInt("employee_id"));
                hd.setTableId(rs.getInt("table_id"));
                hd.setCreatedAt(rs.getTimestamp("created_at"));
                hd.setSubtotal(rs.getDouble("subtotal"));
                hd.setDiscount(rs.getDouble("discount"));
                hd.setTax(rs.getDouble("tax"));
                hd.setTotalAmount(rs.getDouble("total_amount"));
                hd.setStatus(rs.getString("status"));
                list.add(hd);
            }

        } catch (Exception e) {
            System.out.println("Loi khi lay danh sach hoa don: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public List<HoaDon> findByDate(String date) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM Bills WHERE DATE(created_at) = ? ORDER BY created_at DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, date);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HoaDon hd = new HoaDon();
                    hd.setBillId(rs.getInt("bill_id"));
                    hd.setEmployeeId(rs.getInt("employee_id"));
                    hd.setTableId(rs.getInt("table_id"));
                    hd.setCreatedAt(rs.getTimestamp("created_at"));
                    hd.setSubtotal(rs.getDouble("subtotal"));
                    hd.setDiscount(rs.getDouble("discount"));
                    hd.setTax(rs.getDouble("tax"));
                    hd.setTotalAmount(rs.getDouble("total_amount"));
                    hd.setStatus(rs.getString("status"));
                    list.add(hd);
                }
            }

        } catch (Exception e) {
            System.out.println("Loi khi tim hoa don theo ngay: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public List<HoaDon> findByEmployeeId(int employeeId) {
        List<HoaDon> list = new ArrayList<>();
        String sql = "SELECT * FROM Bills WHERE employee_id = ? ORDER BY created_at DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    HoaDon hd = new HoaDon();
                    hd.setBillId(rs.getInt("bill_id"));
                    hd.setEmployeeId(rs.getInt("employee_id"));
                    hd.setTableId(rs.getInt("table_id"));
                    hd.setCreatedAt(rs.getTimestamp("created_at"));
                    hd.setSubtotal(rs.getDouble("subtotal"));
                    hd.setDiscount(rs.getDouble("discount"));
                    hd.setTax(rs.getDouble("tax"));
                    hd.setTotalAmount(rs.getDouble("total_amount"));
                    hd.setStatus(rs.getString("status"));
                    list.add(hd);
                }
            }

        } catch (Exception e) {
            System.out.println("Loi khi tim hoa don theo nhan vien: " + e.getMessage());
            e.printStackTrace();
        }

        return list;
    }

    public void thongKeTheoNgay() {
        String sql = "SELECT DATE(created_at) AS ngay, SUM(total_amount) AS doanhthu, COUNT(*) AS sohoadon " +
                     "FROM Bills WHERE status = 'PAID' GROUP BY DATE(created_at) ORDER BY DATE(created_at) DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("Ngay: " + rs.getString("ngay")
                        + " | Doanh thu: " + rs.getDouble("doanhthu")
                        + " | So hoa don: " + rs.getInt("sohoadon"));
            }

        } catch (Exception e) {
            System.out.println("Loi thong ke theo ngay: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void thongKeTheoThang() {
        String sql = "SELECT DATE_FORMAT(created_at, '%Y-%m') AS thang, SUM(total_amount) AS doanhthu, COUNT(*) AS sohoadon " +
                     "FROM Bills WHERE status = 'PAID' GROUP BY DATE_FORMAT(created_at, '%Y-%m') ORDER BY thang DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("Thang: " + rs.getString("thang")
                        + " | Doanh thu: " + rs.getDouble("doanhthu")
                        + " | So hoa don: " + rs.getInt("sohoadon"));
            }

        } catch (Exception e) {
            System.out.println("Loi thong ke theo thang: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void thongKeTheoNam() {
        String sql = "SELECT YEAR(created_at) AS nam, SUM(total_amount) AS doanhthu, COUNT(*) AS sohoadon " +
                     "FROM Bills WHERE status = 'PAID' GROUP BY YEAR(created_at) ORDER BY nam DESC";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("Nam: " + rs.getInt("nam")
                        + " | Doanh thu: " + rs.getDouble("doanhthu")
                        + " | So hoa don: " + rs.getInt("sohoadon"));
            }

        } catch (Exception e) {
            System.out.println("Loi thong ke theo nam: " + e.getMessage());
            e.printStackTrace();
        }
    }
}