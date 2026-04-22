package com.nhahang.dao;

import com.nhahang.model.Food;
import com.nhahang.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FoodD {
    
    public List<Food> getAllFoods() {
        List<Food> list = new ArrayList<>();
        String sql = "SELECT f.*, c.category_name FROM Food f " +
                     "JOIN Categories c ON f.categoryId = c.id";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Food f = new Food(
                    rs.getInt("id"),
                    rs.getString("foodName"),
                    rs.getDouble("price"),
                    rs.getInt("categoryId"),
                    rs.getString("status")
                );
                f.setCategoryName(rs.getString("category_name"));
                list.add(f);
            }
        } catch (SQLException e) {
            System.err.println("Lỗi getAllFoods: " + e.getMessage());
        }
        return list;
    }

public int insertAndGetId(Food f) {
    String sql = "INSERT INTO Food (foodName, price, categoryId, status) VALUES (?, ?, ?, ?)";
    
    // Thêm Statement.RETURN_GENERATED_KEYS để yêu cầu MySQL trả về ID vừa tạo
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        
        ps.setString(1, f.getFoodName());
        ps.setDouble(2, f.getPrice());
        ps.setInt(3, f.getCategoryId());
        ps.setString(4, f.getStatus());
        
        int affectedRows = ps.executeUpdate();
        
        // Nếu thêm thành công, tiến hành lấy ID
        if (affectedRows > 0) {
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1); // Trả về con số ID vừa được tự động sinh ra
                }
            }
        }
    } catch (SQLException e) {
        System.err.println("Lỗi Thêm món: " + e.getMessage());
    }
    return -1; // Trả về -1 nếu quá trình thêm thất bại
}

public boolean isFoodExists(String foodName) {
    String sql = "SELECT COUNT(*) FROM food WHERE LOWER(foodName) = LOWER(?)";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, foodName.trim());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0;
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false;
}

    public boolean update(Food f) {
    String sql = "UPDATE Food SET foodName = ?, price = ?, status= ? WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, f.getFoodName());
        ps.setDouble(2, f.getPrice());
        ps.setString(3, f.getStatus());
        ps.setInt(4, f.getId());
        
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.err.println("Lỗi Sửa món: " + e.getMessage());
        return false;
    }
}

    public boolean delete(int id) {
    String sql = "DELETE FROM Food WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.err.println("Lỗi Xóa món: " + e.getMessage());
        return false;
    }
}

    public boolean updateStatus(int id, String newStatus) {
        String sql = "UPDATE Food SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    public Food getById(int id) {
    String sql = "SELECT * FROM Food WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Food(
                rs.getInt("id"),
                rs.getString("foodName"),
                rs.getDouble("price"),
                rs.getInt("categoryId"),
                rs.getString("status")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null; 
}
}