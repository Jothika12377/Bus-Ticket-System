package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewBusesFrame extends JFrame {

    JTable table;
    DefaultTableModel model;
    private final JFrame parent;

    public ViewBusesFrame(JFrame parent) {
        this.parent = parent;

        setTitle("View Buses");
        setSize(950, 420);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Bus ID");
        model.addColumn("Bus Name");
        model.addColumn("Source");
        model.addColumn("Destination");
        model.addColumn("Bus Type");
        model.addColumn("Departure");
        model.addColumn("Arrival");
        model.addColumn("Price");
        model.addColumn("Total Seats");
        model.addColumn("Available Seats");

        loadBusData();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        JButton backBtn = new JButton("Back");
        bottomPanel.add(backBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        backBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    private void loadBusData() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM buses";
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
                        rs.getInt("total_seats"),
                        rs.getInt("available_seats")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}