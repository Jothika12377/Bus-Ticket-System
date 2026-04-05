package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class UserBusBookingFrame extends JFrame {

    int userId;
    JTable table;
    DefaultTableModel model;
    private final JFrame parent;

    public UserBusBookingFrame(int userId, JFrame parent) {
        this.userId = userId;
        this.parent = parent;

        setTitle("Bus Booking");
        setSize(1100, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        // ===== TITLE =====
        JLabel title = new JLabel("Available Buses", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        // ===== TABLE =====
        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Bus ID");
        model.addColumn("Bus Name");
        model.addColumn("Source");
        model.addColumn("Destination");
        model.addColumn("Type");
        model.addColumn("Departure");
        model.addColumn("Arrival");
        model.addColumn("Price");
        model.addColumn("Seats");

        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // ===== SEARCH PANEL =====
        JPanel searchPanel = new JPanel(new GridLayout(2, 4, 10, 10));

JTextField sourceField = new JTextField();
JTextField destinationField = new JTextField();

JButton searchBtn = new JButton("Search");
JButton showAllBtn = new JButton("Show All");

searchPanel.setBorder(BorderFactory.createTitledBorder("Search Buses"));

searchPanel.add(new JLabel("Source:"));
searchPanel.add(sourceField);
searchPanel.add(new JLabel("Destination:"));
searchPanel.add(destinationField);
searchPanel.add(new JLabel());  // empty space
searchPanel.add(searchBtn);
searchPanel.add(new JLabel());  // empty space
searchPanel.add(showAllBtn);

        // ===== BOTTOM PANEL =====
        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JTextField busIdField = new JTextField(8);
        JTextField passengerField = new JTextField(12);

        inputPanel.add(new JLabel("Bus ID:"));
        inputPanel.add(busIdField);
        inputPanel.add(new JLabel("Passenger:"));
        inputPanel.add(passengerField);

        bottomPanel.add(inputPanel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton selectSeatsBtn = new JButton("Select Seats");
        JButton backBtn = new JButton("Back");

        selectSeatsBtn.setBackground(new Color(0, 153, 76));
        selectSeatsBtn.setForeground(Color.WHITE);

        backBtn.setBackground(Color.RED);
        backBtn.setForeground(Color.WHITE);

        buttonPanel.add(selectSeatsBtn);
        buttonPanel.add(backBtn);

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // ===== LOAD DATA =====
        loadBusData("");

        // ===== ACTIONS =====
        searchBtn.addActionListener(e -> {
            String source = sourceField.getText().trim();
            String destination = destinationField.getText().trim();

            String query = "WHERE source LIKE '%" + source + "%' AND destination LIKE '%" + destination + "%'";
            loadBusData(query);
        });

        showAllBtn.addActionListener(e -> loadBusData(""));

        selectSeatsBtn.addActionListener(e -> {
            try {
                int busId = Integer.parseInt(busIdField.getText().trim());
                String passengerName = passengerField.getText().trim();

                if (passengerName.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Enter Passenger Name");
                    return;
                }

                new SeatSelectionFrame(userId, busId, passengerName, this);
                setVisible(false);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Enter valid Bus ID");
            }
        });

        backBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    public void refreshAndReturn() {
        loadBusData("");
        setVisible(true);
    }

    private void loadBusData(String condition) {
        model.setRowCount(0);

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM buses " + condition;

            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("bus_id"),
                        rs.getString("bus_name"),
                        rs.getString("source"),
                        rs.getString("destination"),
                        rs.getString("bus_type"),
                        rs.getString("departure_time"),
                        rs.getString("arrival_time"),
                        rs.getDouble("price"),
                        rs.getInt("available_seats")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}