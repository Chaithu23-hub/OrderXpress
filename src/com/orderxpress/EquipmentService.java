package com.orderxpress;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipmentService {

    public List<Equipment> getAllEquipment() {
        List<Equipment> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM equipment";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                Equipment eq = new Equipment();
                eq.setEquipmentId(rs.getInt("equipment_id"));
                eq.setName(rs.getString("name"));
                eq.setPrice(rs.getDouble("price"));
                eq.setQuantity(rs.getInt("quantity"));
                list.add(eq);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    public boolean buyEquipment(int equipmentId, int quantity) {
    String checkQuery = "SELECT quantity FROM equipment WHERE equipment_id = ?";
    String updateQuery = "UPDATE equipment SET quantity = quantity - ? WHERE equipment_id = ? AND quantity >= ?";

    try (Connection con = DBConnection.getConnection()) {
        // Check if enough quantity is available
        PreparedStatement checkStmt = con.prepareStatement(checkQuery);
        checkStmt.setInt(1, equipmentId);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            int availableQty = rs.getInt("quantity");
            if (availableQty < quantity) {
                return false; // Not enough stock
            }
        } else {
            return false; // Equipment not found
        }

        // Update quantity
        PreparedStatement updateStmt = con.prepareStatement(updateQuery);
        updateStmt.setInt(1, quantity);
        updateStmt.setInt(2, equipmentId);
        updateStmt.setInt(3, quantity);

        int rows = updateStmt.executeUpdate();
        return rows > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

}
