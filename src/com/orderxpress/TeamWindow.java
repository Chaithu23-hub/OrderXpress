package com.orderxpress;

import javax.swing.*;
import java.util.List;

public class TeamWindow extends JFrame {

    private TeamService teamService;

    public TeamWindow(int userId) {
        this.teamService = new TeamService();

        setTitle("Teams List");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        List<Team> teams = teamService.getAllTeams();

        DefaultListModel<String> model = new DefaultListModel<>();
for (Team team : teams) {
    model.addElement("ID: " + team.getTeamId() + " | Role: " + team.getRole() + " - Price per day: $" + team.getPricePerDay());
}


        JList<String> list = new JList<>(model);
        add(new JScrollPane(list));

        setVisible(true);
    }
}
