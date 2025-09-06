package com.orderxpress;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeamService {

    public List<Team> getAllTeams() {
        List<Team> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection()) {
            String query = "SELECT * FROM teams";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);
            while (rs.next()) {
                Team team = new Team();
                team.setTeamId(rs.getInt("team_id"));
                team.setRole(rs.getString("role"));
                team.setPricePerDay(rs.getDouble("price_per_day"));
                list.add(team);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean hireTeam(int userId, int teamId, int days) {
        String insertOrder = "INSERT INTO orders(user_id, item_type, item_id, quantity) VALUES (?, 'Team', ?, ?)";
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(insertOrder);
            ps.setInt(1, userId);
            ps.setInt(2, teamId);
            ps.setInt(3, days);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
