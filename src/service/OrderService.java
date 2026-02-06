package service;

import util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class OrderService {

    public void placeOrder(int userId, double totalAmount) {

        String sql = "INSERT INTO orders(user_id, total_amount, order_date) VALUES (?, ?, datetime('now'))";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setDouble(2, totalAmount);
            ps.executeUpdate();

            System.out.println("Order placed successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

