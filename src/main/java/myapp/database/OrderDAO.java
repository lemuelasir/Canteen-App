package myapp.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import myapp.models.Order;

public class OrderDAO {
    
    public boolean createOrder(Order order) {
        String sql = "INSERT INTO orders (user_id, items, total) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, order.getUserId());
            pstmt.setString(2, order.getItems());
            pstmt.setDouble(3, order.getTotal());
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}