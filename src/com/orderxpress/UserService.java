package com.orderxpress;

import java.sql.*;

public class UserService {
    // Register a new user
    public boolean register(String username, String password) {
    try (Connection con = DBConnection.getConnection()) {
        // Check if username exists
        String checkQuery = "SELECT username FROM users WHERE username = ?";
        PreparedStatement checkStmt = con.prepareStatement(checkQuery);
        checkStmt.setString(1, username);
        ResultSet rs = checkStmt.executeQuery();
        if (rs.next()) {
            return false; // username already exists
        }

        String insertQuery = "INSERT INTO users(username, password) VALUES (?, ?)";
        PreparedStatement ps = con.prepareStatement(insertQuery);
        ps.setString(1, username);
        ps.setString(2, password);
        int rows = ps.executeUpdate();
        return rows > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    // Login user
    public int login(String username, String password) {
    int userId = -1;
    try (Connection con = DBConnection.getConnection()) {
        String query = "SELECT user_id FROM users WHERE username = ? AND password = ?";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, username);
        ps.setString(2, password);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            userId = rs.getInt("user_id");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return userId;
}
}
