package com.nhahang.dao;

import com.nhahang.util.DatabaseConnection;
import java.sql.*;

public class RecipeD {
    
    public boolean insertRecipeItem(int foodId, int ingredientId, double qtyRequired) {
        String sql = "INSERT INTO Recipe (food_id, ingredient_id, quantity_required) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, foodId);
            ps.setInt(2, ingredientId);
            ps.setDouble(3, qtyRequired);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Lỗi thêm công thức: " + e.getMessage());
            return false;
        }
    }

    public boolean processInventoryForOrder(int foodId, int orderQuantity, boolean isRefund) {
        String sql = "SELECT ingredient_id, quantity_required FROM Recipe WHERE food_id = ?";
        double multiplier = isRefund ? 1.0 : -1.0; 
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, foodId);
            ResultSet rs = ps.executeQuery();
            
            WarehouseD wDAO = new WarehouseD();
            boolean allSuccess = true;

            while (rs.next()) {
                int ingId = rs.getInt("ingredient_id");
                double qtyPerPortion = rs.getDouble("quantity_required");
                
                double totalChange = qtyPerPortion * orderQuantity * multiplier;
                
                boolean success = wDAO.updateQuantity(ingId, totalChange);
                if (!success) allSuccess = false;
            }
            return allSuccess;
            
        } catch (SQLException e) {
            System.err.println("Lỗi xử lý trừ/hoàn kho: " + e.getMessage());
            return false;
        }
    }

    public String checkIngredientsAvailability(int foodId, int orderQuantity) { // kiểm tra nguyên liệu
    String sql = "SELECT r.quantity_required, w.ingredientName, w.quantity as current_stock, w.unit " +
                 "FROM Recipe r " +
                 "JOIN Warehouse w ON r.ingredient_id = w.id " +
                 "WHERE r.food_id = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, foodId);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            double requiredPerPortion = rs.getDouble("quantity_required");
            double currentStock = rs.getDouble("current_stock");
            String name = rs.getString("ingredientName");
            String unit = rs.getString("unit");

            double totalRequired = requiredPerPortion * orderQuantity;

            
            if (totalRequired > currentStock) {
                return "Từ chối Order: Không đủ nguyên liệu '" + name + "'\n" +
                       "   (Cần: " + totalRequired + " " + unit + " | Trong kho chỉ còn: " + currentStock + " " + unit + ")";
            }
        }
        return "OK"; 

    } catch (SQLException e) {
        System.err.println("Lỗi kiểm tra kho: " + e.getMessage());
        return "Lỗi Database";
    }
}

    public String requestOrderDeduction(int foodId, int orderQuantity) { // hàm trừ khi order
        String checkStatus = checkIngredientsAvailability(foodId, orderQuantity);
        
        if (!checkStatus.equals("OK")) {
            return checkStatus; 
        }

        boolean isDeducted = processInventoryForOrder(foodId, orderQuantity, false);
        
        if (isDeducted) {
            return "SUCCESS";
        } else {
            return "LỖI HỆ THỐNG: Không thể trừ nguyên liệu trong database";
        }
    }

    public boolean requestRefundInventory(int foodId, int orderQuantity) { // hàm hoàn lại khi hủy order
        return processInventoryForOrder(foodId, orderQuantity, true);
    }
}