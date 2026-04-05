package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserLoginFrame extends JFrame {

    public UserLoginFrame() {
        setTitle("User Login");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel mainPanel = UIStyles.createMainPanel();
        mainPanel.setLayout(new BorderLayout(20, 20));

        JLabel title = UIStyles.createTitle("User Login");

        JPanel formPanel = UIStyles.createCardPanel();
        formPanel.setLayout(new GridLayout(3, 2, 12, 12));

        JLabel emailLabel = UIStyles.createLabel("Email:");
        JTextField emailField = UIStyles.createTextField();

        JLabel passwordLabel = UIStyles.createLabel("Password:");
        JPasswordField passwordField = UIStyles.createPasswordField();

        JButton loginBtn = UIStyles.createButton("Login", UIStyles.SUCCESS);
        JButton backBtn = UIStyles.createButton("Back", UIStyles.DANGER);
        System.out.println("NEW CODE RUNNING");

        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(backBtn);
        formPanel.add(loginBtn);

        loginBtn.addActionListener(e -> {
            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            try {
                Connection con = DBConnection.getConnection();
                String query = "SELECT * FROM users WHERE email=? AND password=?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setString(1, email);
                pst.setString(2, password);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    int userId = rs.getInt("user_id");
                    JOptionPane.showMessageDialog(this, "User Login Successful");
                    new UserDashboard(userId);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid User Credentials");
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