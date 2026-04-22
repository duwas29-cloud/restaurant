package com.nhahang.dao;

import com.nhahang.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;
import java.util.ArrayList;
import com.nhahang.model.Booking;

public class DatBanDAO {
    // Lưu thông tin đặt bàn
    public boolean createBooking(int tableId, String customerName, String phone, Timestamp bookingTime) {
        // Kiểm tra xem bàn tồn tại và đang trống không
        String checkQuery = "SELECT status FROM Tables WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection()) {
            try (PreparedStatement checkStmt = conn.prepareStatement(checkQuery)) {
                checkStmt.setInt(1, tableId);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && !rs.getString("status").equals("Empty")) {
                    System.out.println("Ban nay hien dang khong trong!");
                    return false;
                }
            }

            // Nếu hợp lệ, tiến hành đặt
            String insertQuery = "INSERT INTO Bookings (table_id, customer_name, customer_phone, booking_time) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = conn.prepareStatement(insertQuery)) {
                stmt.setInt(1, tableId);
                stmt.setString(2, customerName);
                stmt.setString(3, phone);
                stmt.setTimestamp(4, bookingTime);
                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    // Cập nhật trạng thái bàn
                    String updateTableQuery = "UPDATE Tables SET status = 'Booked' WHERE id = ?";
                    try (PreparedStatement updateStmt = conn.prepareStatement(updateTableQuery)) {
                        updateStmt.setInt(1, tableId);
                        updateStmt.executeUpdate();
                    }
                    return true;
                } else {
                    return false;
                }
            }
        } catch (SQLException e) {
            System.out.println("Loi dat ban: " + e.getMessage());
            return false;
        }
    }

    // Xác nhận đặt bàn
    public boolean confirmBooking(int bookingId) {
        String updateQuery = "UPDATE Bookings SET status = 'confirmed' WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(updateQuery)) {
            stmt.setInt(1, bookingId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Loi xac nhan dat ban: " + e.getMessage());
            return false;
        }
    }

    // Xem chi tiết thông tin khách hàng đã đặt bàn theo thời gian
    public List<Booking> getBookingsByTableId(int tableId) {
        List<Booking> bookings = new ArrayList<>();
        String query = "SELECT id, table_id, customer_name, customer_phone, booking_time, status FROM Bookings WHERE table_id = ? ORDER BY booking_time ASC";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(query)) {
            stmt.setInt(1, tableId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Booking booking = new Booking();
                booking.setId(rs.getInt("id"));
                booking.setTableId(rs.getInt("table_id"));
                booking.setCustomerName(rs.getString("customer_name"));
                booking.setCustomerPhone(rs.getString("customer_phone"));
                booking.setBookingTime(rs.getTimestamp("booking_time"));
                booking.setStatus(rs.getString("status"));
                bookings.add(booking);
            }
        } catch (SQLException e) {
            System.out.println("Loi lay danh sach dat ban: " + e.getMessage());
        }
        return bookings;
    }
}