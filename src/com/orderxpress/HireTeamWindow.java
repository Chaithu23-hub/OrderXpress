package com.orderxpress;

import javax.swing.*;
import java.awt.*;

public class HireTeamWindow extends JFrame {

    private TeamService teamService;

    private JTextField teamIdField;
    private JTextField daysField;
    private JButton hireButton, cancelButton;

    public HireTeamWindow(int userId) {
        teamService = new TeamService();

        setTitle("Hire Team");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Team ID:"));
        teamIdField = new JTextField();
        add(teamIdField);

        add(new JLabel("Number of days:"));
        daysField = new JTextField();
        add(daysField);

        hireButton = new JButton("Hire");
        cancelButton = new JButton("Cancel");

        add(hireButton);
        add(cancelButton);

        hireButton.addActionListener(e -> {
            try {
                int teamId = Integer.parseInt(teamIdField.getText().trim());
                int days = Integer.parseInt(daysField.getText().trim());

                if (days <= 0) {
                    JOptionPane.showMessageDialog(this, "Number of days must be positive.");
                    return;
                }

                boolean success = teamService.hireTeam(userId, teamId, days);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Team hired successfully!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to hire team. Check team ID.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
            }
        });

        cancelButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}
