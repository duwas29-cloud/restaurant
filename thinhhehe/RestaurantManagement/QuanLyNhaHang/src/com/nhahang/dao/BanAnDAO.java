package com.nhahang.dao;

import com.nhahang.model.BanAn;
import com.nhahang.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BanAnDAO {
    // Xem danh sách toàn bộ bàn
    public List<BanAn> getAllTables() {
        List<BanAn> tables = new ArrayList<>();
        String query = "SELECT * FROM Tables";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query);
                ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                tables.add(new BanAn(rs.getInt("id"), rs.getInt("table_number"), rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println("Loi khi lay danh sach ban: " + e.getMessage());
        }
        return tables;
    }

    // Cập nhật trạng thái bàn
    public boolean updateTrangThaiBan(int idBan, String trangThai) {
        String query = "UPDATE Tables SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setString(1, trangThai);
            stmt.setInt(2, idBan);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi cap nhat trang thai: " + e.getMessage());
            return false;
        }
    }
}