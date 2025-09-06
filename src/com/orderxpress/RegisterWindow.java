package com.orderxpress;

import javax.swing.*;
import java.awt.*;

public class RegisterWindow extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton registerButton, backButton;
    private UserService userService;

    public RegisterWindow() {
        userService = new UserService();

        setTitle("OrderXpress - Register");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        registerButton = new JButton("Register");
        panel.add(registerButton);

        backButton = new JButton("Back to Login");
        panel.add(backButton);

        add(panel);

        registerButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Username cannot be empty.");
                return;
            }
            if (password.isEmpty() || password.length() < 6) {
                JOptionPane.showMessageDialog(this, "Password must be at least 6 characters.");
                return;
            }

            boolean success = userService.register(username, password);
            if (success) {
                JOptionPane.showMessageDialog(this, "Registration successful! Please login.");
                new LoginWindow().setVisible(true);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed! Username may already exist.");
            }
        });

        backButton.addActionListener(e -> {
            new LoginWindow().setVisible(true);
            this.dispose();
        });
    }
}
