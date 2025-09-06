package com.orderxpress;

import javax.swing.*;
import java.util.List;

public class MaterialWindow extends JFrame {
    private MaterialService materialService;

    public MaterialWindow(int userId) {
        this.materialService = new MaterialService();

        setTitle("Material List");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        List<Material> materialList = materialService.getAllMaterials();

     DefaultListModel<String> model = new DefaultListModel<>();
for (Material m : materialList) {
    model.addElement("ID: " + m.getMaterialId() + " | " + m.getName() + " - Price: $" + m.getPrice() + " - Qty: " + m.getQuantity());
}



        JList<String> list = new JList<>(model);
        add(new JScrollPane(list));

        setVisible(true);
    }
}
