package com.orderxpress;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaterialService {

    public List<Material> getAllMaterials() {
        List<Material> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM materials";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                Material mat = new Material();
                mat.setMaterialId(rs.getInt("material_id"));
                mat.setName(rs.getString("name"));
                mat.setPrice(rs.getDouble("price"));
                mat.setQuantity(rs.getInt("quantity"));
                list.add(mat);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean buyMaterial(int materialId, int quantity) {
        String checkQuery = "SELECT quantity FROM materials WHERE material_id = ?";
        String updateQuery = "UPDATE materials SET quantity = quantity - ? WHERE material_id = ? AND quantity >= ?";

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setInt(1, materialId);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                int availableQty = rs.getInt("quantity");
                if (availableQty < quantity) {
                    return false;
                }
            } else {
                return false;
            }

            PreparedStatement updateStmt = con.prepareStatement(updateQuery);
            updateStmt.setInt(1, quantity);
            updateStmt.setInt(2, materialId);
            updateStmt.setInt(3, quantity);

            int rows = updateStmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
