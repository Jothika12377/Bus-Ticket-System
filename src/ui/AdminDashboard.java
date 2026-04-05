package ui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboard extends JFrame {

    public AdminDashboard() {
        setTitle("Admin Dashboard");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 15, 15));

        JButton addBusBtn = new JButton("Add Bus");
        JButton updateBusBtn = new JButton("Update Bus");
        JButton deleteBusBtn = new JButton("Delete Bus");
        JButton viewBusesBtn = new JButton("View Buses");
        JButton viewBookingsBtn = new JButton("View Bookings");
        JButton logoutBtn = new JButton("Logout");

        Font btnFont = new Font("Arial", Font.BOLD, 16);
        addBusBtn.setFont(btnFont);
        updateBusBtn.setFont(btnFont);
        deleteBusBtn.setFont(btnFont);
        viewBusesBtn.setFont(btnFont);
        viewBookingsBtn.setFont(btnFont);
        logoutBtn.setFont(btnFont);

        add(addBusBtn);
        add(updateBusBtn);
        add(deleteBusBtn);
        add(viewBusesBtn);
        add(viewBookingsBtn);
        add(logoutBtn);

        addBusBtn.addActionListener(e -> {
            setVisible(false);
            new AddBusFrame(this);
        });

        updateBusBtn.addActionListener(e -> {
            setVisible(false);
            new UpdateBusFrame(this);
        });

        deleteBusBtn.addActionListener(e -> {
            setVisible(false);
            new DeleteBusFrame(this);
        });

        viewBusesBtn.addActionListener(e -> {
            setVisible(false);
            new ViewBusesFrame(this);
        });

        viewBookingsBtn.addActionListener(e -> {
            setVisible(false);
            new ViewBookingsFrame(this);
        });

        logoutBtn.addActionListener(e -> {
            new HomePage();
            dispose();
        });

        setVisible(true);
    }
}