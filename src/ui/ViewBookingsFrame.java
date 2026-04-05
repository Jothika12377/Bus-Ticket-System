package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ViewBookingsFrame extends JFrame {

    JTable table;
    DefaultTableModel model;
    private final JFrame parent;

    public ViewBookingsFrame(JFrame parent) {
        this.parent = parent;

        setTitle("All Bookings");
        setSize(1150, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Booking ID");
        model.addColumn("User ID");
        model.addColumn("Bus ID");
        model.addColumn("Passenger Name");
        model.addColumn("Seats Booked");
        model.addColumn("Seat Numbers");
        model.addColumn("Total Amount");
        model.addColumn("Payment Method");
        model.addColumn("Status");
        model.addColumn("Booking Date");

        loadBookingData();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                String status = table.getValueAt(row, 8).toString();

                if (status.equalsIgnoreCase("CANCELLED")) {
                    c.setBackground(Color.LIGHT_GRAY);
                } else {
                    c.setBackground(Color.WHITE);
                }

                return c;
            }
        });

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

    private void loadBookingData() {
        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM bookings";
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                int bookingId = rs.getInt("booking_id");
                int userId = rs.getInt("user_id");
                int busId = rs.getInt("bus_id");
                String passengerName = rs.getString("passenger_name");
                int seatsBooked = rs.getInt("seats_booked");
                double totalAmount = rs.getDouble("total_amount");
                String paymentMethod = rs.getString("payment_method");
                String status = rs.getString("status");
                java.sql.Timestamp bookingDate = rs.getTimestamp("booking_date");

                String seatNumbers = getSeatNumbers(con, busId, userId, passengerName, status);

                model.addRow(new Object[]{
                        bookingId,
                        userId,
                        busId,
                        passengerName,
                        seatsBooked,
                        seatNumbers,
                        totalAmount,
                        paymentMethod,
                        status,
                        bookingDate
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String getSeatNumbers(Connection con, int busId, int userId, String passengerName, String bookingStatus) {
        StringBuilder seats = new StringBuilder();

        try {
            String seatStatus = bookingStatus.equalsIgnoreCase("CANCELLED") ? "CANCELLED" : "BOOKED";

            String query = "SELECT seat_number FROM booked_seats WHERE bus_id=? AND user_id=? AND passenger_name=? AND status=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, busId);
            pst.setInt(2, userId);
            pst.setString(3, passengerName);
            pst.setString(4, seatStatus);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                if (seats.length() > 0) seats.append(", ");
                seats.append(rs.getString("seat_number"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return seats.toString();
    }
}