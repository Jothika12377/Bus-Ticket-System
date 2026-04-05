package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UpdateBusFrame extends JFrame {

    private JFrame parent;

    public UpdateBusFrame(JFrame parent) {
        this.parent = parent;

        setTitle("Update Bus");
        setSize(600, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // MAIN PANEL
        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // TITLE
        JLabel title = new JLabel("Update Bus Details", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));

        // FORM PANEL (clean grid)
        JPanel formPanel = new JPanel(new GridLayout(10, 2, 10, 10));

        JTextField busIdField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField sourceField = new JTextField();
        JTextField destinationField = new JTextField();
        JTextField typeField = new JTextField();
        JTextField departureField = new JTextField();
        JTextField arrivalField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField totalSeatsField = new JTextField();
        JTextField availableSeatsField = new JTextField();

        formPanel.add(new JLabel("Bus ID:"));
        formPanel.add(busIdField);

        formPanel.add(new JLabel("Bus Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Source:"));
        formPanel.add(sourceField);

        formPanel.add(new JLabel("Destination:"));
        formPanel.add(destinationField);

        formPanel.add(new JLabel("Bus Type:"));
        formPanel.add(typeField);

        formPanel.add(new JLabel("Departure Time:"));
        formPanel.add(departureField);

        formPanel.add(new JLabel("Arrival Time:"));
        formPanel.add(arrivalField);

        formPanel.add(new JLabel("Price:"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Total Seats:"));
        formPanel.add(totalSeatsField);

        formPanel.add(new JLabel("Available Seats:"));
        formPanel.add(availableSeatsField);

        // BUTTON PANEL
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton loadBtn = new JButton("Load Bus");
        JButton updateBtn = new JButton("Update Bus");
        JButton backBtn = new JButton("Back");

        loadBtn.setBackground(new Color(52, 152, 219));
        updateBtn.setBackground(new Color(46, 204, 113));
        backBtn.setBackground(new Color(231, 76, 60));

        loadBtn.setForeground(Color.WHITE);
        updateBtn.setForeground(Color.WHITE);
        backBtn.setForeground(Color.WHITE);

        buttonPanel.add(loadBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(backBtn);

        // ADD TO MAIN
        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(formPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // LOAD BUS
        loadBtn.addActionListener(e -> {
            try {
                int busId = Integer.parseInt(busIdField.getText());

                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(
                        "SELECT * FROM buses WHERE bus_id=?");
                pst.setInt(1, busId);

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    nameField.setText(rs.getString("bus_name"));
                    sourceField.setText(rs.getString("source"));
                    destinationField.setText(rs.getString("destination"));
                    typeField.setText(rs.getString("bus_type"));
                    departureField.setText(rs.getString("departure_time"));
                    arrivalField.setText(rs.getString("arrival_time"));
                    priceField.setText(rs.getString("price"));
                    totalSeatsField.setText(rs.getString("total_seats"));
                    availableSeatsField.setText(rs.getString("available_seats"));
                } else {
                    JOptionPane.showMessageDialog(this, "Bus not found");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Bus ID");
            }
        });

        // UPDATE BUS
        updateBtn.addActionListener(e -> {
            try {
                int busId = Integer.parseInt(busIdField.getText());

                Connection con = DBConnection.getConnection();
                PreparedStatement pst = con.prepareStatement(
                        "UPDATE buses SET bus_name=?, source=?, destination=?, bus_type=?, departure_time=?, arrival_time=?, price=?, total_seats=?, available_seats=? WHERE bus_id=?");

                pst.setString(1, nameField.getText());
                pst.setString(2, sourceField.getText());
                pst.setString(3, destinationField.getText());
                pst.setString(4, typeField.getText());
                pst.setString(5, departureField.getText());
                pst.setString(6, arrivalField.getText());
                pst.setDouble(7, Double.parseDouble(priceField.getText()));
                pst.setInt(8, Integer.parseInt(totalSeatsField.getText()));
                pst.setInt(9, Integer.parseInt(availableSeatsField.getText()));
                pst.setInt(10, busId);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Updated Successfully");
                    parent.setVisible(true);
                    dispose();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error updating");
            }
        });

        // BACK
        backBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}