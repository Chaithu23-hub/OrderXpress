package com.orderxpress;

import javax.swing.*;
import java.awt.*;

public class BuyEquipmentWindow extends JFrame {

    private EquipmentService equipmentService;

    private JTextField equipmentIdField;
    private JTextField quantityField;
    private JButton buyButton, cancelButton;

    public BuyEquipmentWindow(int userId) {
        equipmentService = new EquipmentService();

        setTitle("Buy Equipment");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Equipment ID:"));
        equipmentIdField = new JTextField();
        add(equipmentIdField);

        add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        add(quantityField);

        buyButton = new JButton("Buy");
        cancelButton = new JButton("Cancel");

        add(buyButton);
        add(cancelButton);

        buyButton.addActionListener(e -> {
            try {
                int equipId = Integer.parseInt(equipmentIdField.getText().trim());
                int qty = Integer.parseInt(quantityField.getText().trim());

                if (qty <= 0) {
                    JOptionPane.showMessageDialog(this, "Quantity must be positive.");
                    return;
                }

                boolean success = equipmentService.buyEquipment(equipId, qty);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Purchase successful!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Purchase failed! Check equipment ID or quantity.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
            }
        });

        cancelButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}
