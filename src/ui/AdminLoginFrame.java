package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminLoginFrame extends JFrame {

    public AdminLoginFrame() {
        setTitle("Admin Login");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = UIStyles.createMainPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));

        JLabel title = UIStyles.createTitle("Admin Login");

        JPanel formPanel = UIStyles.createCardPanel();
        formPanel.setLayout(new GridLayout(3, 2, 12, 12));

        JLabel userLabel = UIStyles.createLabel("Username:");
        JTextField userField = UIStyles.createTextField();

        JLabel passLabel = UIStyles.createLabel("Password:");
        JPasswordField passField = UIStyles.createPasswordField();

        JButton loginBtn = UIStyles.createButton("Login", UIStyles.PRIMARY);
        JButton backBtn = UIStyles.createButton("Back", UIStyles.DANGER);

        formPanel.add(userLabel);
        formPanel.add(userField);
        formPanel.add(passLabel);
        formPanel.add(passField);
        formPanel.add(backBtn);
        formPanel.add(loginBtn);

        loginBtn.addActionListener(e -> {
            String username = userField.getText().trim();
            String password = new String(passField.getPassword());

            try {
                Connection con = DBConnection.getConnection();
                String query = "SELECT * FROM admin WHERE username=? AND password=?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, username);
                pst.setString(2, password);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Admin Login Successful");
                    new AdminDashboard();
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Admin Credentials");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> {
            new HomePage();
            dispose();
        });

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);
    }
}