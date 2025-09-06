package com.orderxpress;

import javax.swing.*;
import java.util.List;

public class EquipmentWindow extends JFrame {

    private EquipmentService equipmentService;

    public EquipmentWindow(int userId) {
        this.equipmentService = new EquipmentService();

        setTitle("Equipment List");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        List<Equipment> equipmentList = equipmentService.getAllEquipment();

        DefaultListModel<String> model = new DefaultListModel<>();
for (Equipment eq : equipmentList) {
    model.addElement("ID: " + eq.getEquipmentId() + " | " + eq.getName() + " - Price: $" + eq.getPrice() + " - Qty: " + eq.getQuantity());
}


        JList<String> list = new JList<>(model);
        add(new JScrollPane(list));

        setVisible(true);
    }
}
