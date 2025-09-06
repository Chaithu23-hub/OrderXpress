package com.orderxpress;
import javax.swing.*;
import java.awt.*;

public class LoginWindow extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton, registerButton;
    private UserService userService;

    public LoginWindow() {
        userService = new UserService();

        setTitle("OrderXpress - Login");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center the window

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        loginButton = new JButton("Login");
        panel.add(loginButton);

        registerButton = new JButton("Register");
        panel.add(registerButton);

        add(panel);

        // Login button action
        loginButton.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter username and password.");
                return;
            }

            int userId = userService.login(username, password);
            if (userId != -1) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                new Dashboard(userId).setVisible(true);
                this.dispose();
                // Proceed to dashboard - implement Dashboard window next
                // For example: new Dashboard(userId).setVisible(true);
                this.dispose();  // close login window
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password.");
            }
        });

        // Register button action
        registerButton.addActionListener(e -> {
            new RegisterWindow().setVisible(true);
            this.dispose();  // close login window
        });
    }
    

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginWindow().setVisible(true));
    }
}
