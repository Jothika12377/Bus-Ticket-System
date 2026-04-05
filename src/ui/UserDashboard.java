package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDashboard extends JFrame {

    int userId;
    String userName = "";

    public UserDashboard(int userId) {
        this.userId = userId;

        fetchUserName();  // ✅ get name from DB

        setTitle("User Dashboard");
        setSize(650, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 1, 15, 15));

        JLabel welcome = new JLabel("Welcome, " + userName, SwingConstants.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 20));

        JButton busBookingBtn = new JButton("Book Ticket");
        JButton myBookingsBtn = new JButton("My Bookings");
        JButton logoutBtn = new JButton("Logout");

        Font btnFont = new Font("Arial", Font.BOLD, 16);
        busBookingBtn.setFont(btnFont);
        myBookingsBtn.setFont(btnFont);
        logoutBtn.setFont(btnFont);

        add(welcome);
        add(busBookingBtn);
        add(myBookingsBtn);
        add(logoutBtn);

        busBookingBtn.addActionListener(e -> {
            setVisible(false);
            new UserBusBookingFrame(userId, this);
        });

        myBookingsBtn.addActionListener(e -> {
            setVisible(false);
            new MyBookingsFrame(userId, this);
        });

        logoutBtn.addActionListener(e -> {
            new HomePage();
            dispose();
        });

        setVisible(true);
    }

    // ✅ NEW METHOD
    private void fetchUserName() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "SELECT name FROM users WHERE user_id=?");
            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                userName = rs.getString("name");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}