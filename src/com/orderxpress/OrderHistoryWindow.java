package com.orderxpress;

import javax.swing.*;
import java.util.List;

public class OrderHistoryWindow extends JFrame {

    private OrderService orderService;

    public OrderHistoryWindow(int userId) {
        this.orderService = new OrderService();

        setTitle("Order History");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        List<Order> orders = orderService.getOrdersByUser(userId);

        DefaultListModel<String> model = new DefaultListModel<>();
        for (Order order : orders) {
            String entry = String.format("Order ID: %d | Type: %s | Item ID: %d | Qty: %d | Date: %s",
                    order.getOrderId(), order.getItemType(), order.getItemId(),
                    order.getQuantity(), order.getOrderDate().toString());
            model.addElement(entry);
        }

        JList<String> list = new JList<>(model);
        add(new JScrollPane(list));

        setVisible(true);
    }
}
