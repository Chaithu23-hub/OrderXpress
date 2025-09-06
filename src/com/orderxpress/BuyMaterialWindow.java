package com.orderxpress;

import javax.swing.*;
import java.awt.*;

public class BuyMaterialWindow extends JFrame {

    private MaterialService materialService;

    private JTextField materialIdField;
    private JTextField quantityField;
    private JButton buyButton, cancelButton;

    public BuyMaterialWindow(int userId) {
        materialService = new MaterialService();

        setTitle("Buy Material");
        setSize(300, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        add(new JLabel("Material ID:"));
        materialIdField = new JTextField();
        add(materialIdField);

        add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        add(quantityField);

        buyButton = new JButton("Buy");
        cancelButton = new JButton("Cancel");

        add(buyButton);
        add(cancelButton);

        buyButton.addActionListener(e -> {
            try {
                int materialId = Integer.parseInt(materialIdField.getText().trim());
                int qty = Integer.parseInt(quantityField.getText().trim());

                if (qty <= 0) {
                    JOptionPane.showMessageDialog(this, "Quantity must be positive.");
                    return;
                }

                boolean success = materialService.buyMaterial(materialId, qty);
                if (success) {
                    JOptionPane.showMessageDialog(this, "Purchase successful!");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Purchase failed! Check material ID or quantity.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
            }
        });

        cancelButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}
