package com.nhahang.dao;

import com.nhahang.model.OrderDetail;
import com.nhahang.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDAO {
    // Thêm món vào bàn
    // Giả định: Sẽ tạo một Bill (Hóa đơn) tạm nếu bàn chưa có bill nào đang mở
    // (is_paid = FALSE)
    public boolean addFoodToTable(int tableId, int foodId, int quantity, double priceAtTime) {
        Connection conn = null;
        try {
            conn = DatabaseConnection.getConnection();
            conn.setAutoCommit(false);

            // 1. Tìm hoặc tạo Bill chưa thanh toán
            int billId = -1;
            String findBillQuery = "SELECT id FROM Bills WHERE table_id = ? AND is_paid = FALSE";
            try (PreparedStatement ps1 = conn.prepareStatement(findBillQuery)) {
                ps1.setInt(1, tableId);
                ResultSet rs = ps1.executeQuery();
                if (rs.next()) {
                    billId = rs.getInt("id");
                } else {
                    // Tạo Bill mới (user_id tạm để null hoặc 1)
                    String createBillQuery = "INSERT INTO Bills (table_id, total_amount, is_paid) VALUES (?, 0, FALSE)";
                    try (PreparedStatement ps2 = conn.prepareStatement(createBillQuery,
                            PreparedStatement.RETURN_GENERATED_KEYS)) {
                        ps2.setInt(1, tableId);
                        ps2.executeUpdate();
                        ResultSet generatedKeys = ps2.getGeneratedKeys();
                        if (generatedKeys.next()) {
                            billId = generatedKeys.getInt(1);
                        }
                    }
                }
            }

            // 2. Thêm vào OrderDetails
            if (billId != -1) {
                String insertOrderQuery = "INSERT INTO OrderDetails (bill_id, food_id, quantity, price_at_time) VALUES (?, ?, ?, ?)";
                try (PreparedStatement ps3 = conn.prepareStatement(insertOrderQuery)) {
                    ps3.setInt(1, billId);
                    ps3.setInt(2, foodId);
                    ps3.setInt(3, quantity);
                    ps3.setDouble(4, priceAtTime);
                    ps3.executeUpdate();
                }

                // 3. Chuyển trạng thái bàn sang "Occupied"
                String updateTableQuery = "UPDATE Tables SET status = 'Occupied' WHERE id = ?";
                try (PreparedStatement ps4 = conn.prepareStatement(updateTableQuery)) {
                    ps4.setInt(1, tableId);
                    ps4.executeUpdate();
                }

                conn.commit();
                return true;
            }
        } catch (SQLException e) {
            if (conn != null)
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            System.out.println("Lỗi gọi món: " + e.getMessage());
        } finally {
            if (conn != null)
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
        }
        return false;
    }

    // Gọi cho Thành viên 4 để tính tiền
    public List<OrderDetail> getOrderDetailByTable(int idBan) {
        List<OrderDetail> list = new ArrayList<>();
        String query = "SELECT od.* FROM OrderDetails od JOIN Bills b ON od.bill_id = b.id WHERE b.table_id = ? AND b.is_paid = FALSE";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, idBan);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                OrderDetail od = new OrderDetail();
                od.setId(rs.getInt("id"));
                od.setBillId(rs.getInt("bill_id"));
                od.setFoodId(rs.getInt("food_id"));
                od.setQuantity(rs.getInt("quantity"));
                od.setPriceAtTime(rs.getDouble("price_at_time"));
                list.add(od);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}