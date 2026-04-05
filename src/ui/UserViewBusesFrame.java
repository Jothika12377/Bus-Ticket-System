package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserViewBusesFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public UserViewBusesFrame() {
        setTitle("Available Buses");
        setSize(900, 400);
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
        model.addColumn("Available Seats");

        loadBusData();

        add(new JScrollPane(table), BorderLayout.CENTER);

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
                        rs.getInt("available_seats")
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}