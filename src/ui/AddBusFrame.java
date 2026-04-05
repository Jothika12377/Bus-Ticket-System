package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddBusFrame extends JFrame {

    private final AdminDashboard parent;

    public AddBusFrame(AdminDashboard parent) {
        this.parent = parent;

        setTitle("Add Bus");
        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(10, 2, 8, 8));

        JLabel nameLabel = new JLabel("Bus Name:");
        JTextField nameField = new JTextField();

        JLabel sourceLabel = new JLabel("Source:");
        JTextField sourceField = new JTextField();

        JLabel destinationLabel = new JLabel("Destination:");
        JTextField destinationField = new JTextField();

        JLabel typeLabel = new JLabel("Bus Type:");
        JTextField typeField = new JTextField();

        JLabel departureLabel = new JLabel("Departure Time:");
        JTextField departureField = new JTextField();

        JLabel arrivalLabel = new JLabel("Arrival Time:");
        JTextField arrivalField = new JTextField();

        JLabel priceLabel = new JLabel("Price:");
        JTextField priceField = new JTextField();

        JLabel seatsLabel = new JLabel("Total Seats:");
        JTextField seatsField = new JTextField();

        JButton addButton = new JButton("Add Bus");
        JButton backButton = new JButton("Back");

        add(nameLabel);
        add(nameField);

        add(sourceLabel);
        add(sourceField);

        add(destinationLabel);
        add(destinationField);

        add(typeLabel);
        add(typeField);

        add(departureLabel);
        add(departureField);

        add(arrivalLabel);
        add(arrivalField);

        add(priceLabel);
        add(priceField);

        add(seatsLabel);
        add(seatsField);

        add(addButton);
        add(backButton);

        addButton.addActionListener(e -> {
            try {
                String busName = nameField.getText().trim();
                String source = sourceField.getText().trim();
                String destination = destinationField.getText().trim();
                String busType = typeField.getText().trim();
                String departureTime = departureField.getText().trim();
                String arrivalTime = arrivalField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                int totalSeats = Integer.parseInt(seatsField.getText().trim());

                Connection con = DBConnection.getConnection();
                String query = "INSERT INTO buses (bus_name, source, destination, bus_type, departure_time, arrival_time, price, total_seats, available_seats) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement pst = con.prepareStatement(query);

                pst.setString(1, busName);
                pst.setString(2, source);
                pst.setString(3, destination);
                pst.setString(4, busType);
                pst.setString(5, departureTime);
                pst.setString(6, arrivalTime);
                pst.setDouble(7, price);
                pst.setInt(8, totalSeats);
                pst.setInt(9, totalSeats);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Bus Added Successfully!");
                    parent.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Failed to add bus");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter valid price and seats");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        backButton.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}