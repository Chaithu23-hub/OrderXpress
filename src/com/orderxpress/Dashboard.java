package com.orderxpress;

import javax.swing.*;
import java.awt.*;

public class Dashboard extends JFrame {
    public Dashboard(int userId) {
        setTitle("OrderXpress Dashboard");
        setSize(400, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new GridLayout(8, 1, 10, 10));

        JButton btnViewEquipment = new JButton("View Equipment");
        JButton btnBuyEquipment = new JButton("Buy Equipment");
        JButton btnViewMaterials = new JButton("View Materials");
        JButton btnBuyMaterials = new JButton("Buy Materials");
        JButton btnViewTeams = new JButton("View Teams");
        JButton btnHireTeams = new JButton("Hire Teams");
        JButton btnViewOrders = new JButton("View Orders");
        JButton btnLogout = new JButton("Logout");

        add(btnViewEquipment);
        add(btnBuyEquipment);
        add(btnViewMaterials);
        add(btnBuyMaterials);
        add(btnViewTeams);
        add(btnHireTeams);
        add(btnViewOrders);
        add(btnLogout);

        btnLogout.addActionListener(e -> {
            new LoginWindow().setVisible(true);
            dispose();
        });

        setVisible(true);
        btnViewEquipment.addActionListener(e -> {
    new EquipmentWindow(userId).setVisible(true);
});
btnBuyEquipment.addActionListener(e -> {
    new BuyEquipmentWindow(userId).setVisible(true);
});
btnViewMaterials.addActionListener(e -> new MaterialWindow(userId).setVisible(true));
btnBuyMaterials.addActionListener(e -> new BuyMaterialWindow(userId).setVisible(true));
btnViewTeams.addActionListener(e -> new TeamWindow(userId).setVisible(true));
btnHireTeams.addActionListener(e -> new HireTeamWindow(userId).setVisible(true));
btnViewOrders.addActionListener(e -> new OrderHistoryWindow(userId).setVisible(true));



    }
}
