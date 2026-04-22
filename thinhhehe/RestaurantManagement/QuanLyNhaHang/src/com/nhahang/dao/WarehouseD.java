package com.nhahang.dao;

import com.nhahang.model.Warehouse;
import com.nhahang.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class WarehouseD {
   
    public List<Warehouse> getAllWarehouse() {
        List<Warehouse> list = new ArrayList<>();
        String sql = "SELECT * FROM Warehouse";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Warehouse(
                    rs.getInt("id"),
                    rs.getString("ingredientName"),
                    rs.getDouble("quantity"),
                    rs.getString("unit")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    
    public List<Warehouse> getLowStockItems(double threshold) {
        List<Warehouse> list = new ArrayList<>();
        String sql = "SELECT * FROM Warehouse WHERE quantity < ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, threshold);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Warehouse(
                    rs.getInt("id"),
                    rs.getString("ingredientName"),
                    rs.getDouble("quantity"),
                    rs.getString("unit")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    
    public boolean updateQuantity(int id, double amount) {
        String sql = "UPDATE Warehouse SET quantity = quantity + ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, amount);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

public boolean insert(Warehouse w) {
    String sql = "INSERT INTO Warehouse (ingredientName, quantity, unit) VALUES (?, ?, ?)";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, w.getIngredientName());
        ps.setDouble(2, w.getQuantity());
        ps.setString(3, w.getUnit());
        
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.err.println("Lỗi Thêm kho: " + e.getMessage());
        return false;
    }
}

public boolean update(Warehouse w) {
    String sql = "UPDATE Warehouse SET ingredientName = ?, quanitty = ?, unit = ? WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setString(1, w.getIngredientName());
        ps.setDouble(2, w.getQuantity());
        ps.setString(3, w.getUnit());
        ps.setInt(4, w.getId());
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.err.println("Lỗi Sửa kho: " + e.getMessage());
        return false;
    }
}

public boolean delete(int id) {
    String sql = "DELETE FROM Warehouse WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        
        ps.setInt(1, id);
        return ps.executeUpdate() > 0;
    } catch (SQLException e) {
        System.err.println("Lỗi Xóa kho: " + e.getMessage());
        return false;
    }
}

public boolean isIngredientExists(String name){
    String sql = "SELECT COUNT(*) FROM Warehouse WHERE LOWER(ingredientName) = LOWER(?)";
    try(Connection conn= DatabaseConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, name.trim());
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return rs.getInt(1) >0;
            }
        } 
    catch (SQLException e){
        System.out.println("Lỗi " + e.getMessage());
    }
    return false;
}
public Warehouse getById(int id) {
    String sql = "SELECT * FROM Warehouse WHERE id = ?";
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return new Warehouse(
                rs.getInt("id"),
                rs.getString("ingredientName"),
                rs.getDouble("quantity"),
                rs.getString("unit")
            );
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return null;
}
}