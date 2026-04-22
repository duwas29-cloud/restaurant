package com.nhahang.dao;

import com.nhahang.model.Category;
import com.nhahang.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoryD {
    
    public List<Category> getAllCategories() {
        List<Category> list = new ArrayList<>();
        String sql = "SELECT * FROM Categories";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                list.add(new Category(rs.getInt("id"), 
                                    rs.getString("category_name")));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi getAllCategories: " + e.getMessage());
        }
        return list;
    }
  
    public boolean update(Category c) {
        String sql = "UPDATE Categories SET category_name = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getCategoryName());
            ps.setInt(2, c.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM Categories WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Không thể xóa danh mục đang có món ăn!");
            return false;
        }
    }

    public boolean insert(Category c) {
    String sql = "INSERT INTO Categories (category_name) VALUES (?)";
    
    try (Connection conn = DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        ps.setString(1, c.getCategoryName());
        int rowAffected = ps.executeUpdate();
        if (rowAffected > 0) {
            try (ResultSet generatedKeys = ps.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    c.setId(generatedKeys.getInt(1));
                }
            }
            return true;
        }
    } catch (SQLException e) {
        System.err.println("Lỗi insert Category: " + e.getMessage());
        e.printStackTrace();
    }
    return false;
}


public boolean isCategoryExists(String name) {
    String sql = "SELECT COUNT(*) FROM Categories WHERE LOWER(category_name) = LOWER(?)";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setString(1, name.trim());
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt(1) > 0; 
        }
    } catch (SQLException e) {
        System.err.println("Lỗi kiểm tra trùng danh mục: " + e.getMessage());
    }
    return false;
}

public Category getById(int id) {
    String sql = "SELECT * FROM Categories WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Category(rs.getInt("id"), rs.getString("category_name"));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}

}