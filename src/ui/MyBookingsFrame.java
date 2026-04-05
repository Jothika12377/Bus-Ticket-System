package ui;

import db.DBConnection;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MyBookingsFrame extends JFrame {

    int userId;
    JTable table;
    DefaultTableModel model;
    private final JFrame parent;

    public MyBookingsFrame(int userId, JFrame parent) {
        this.userId = userId;
        this.parent = parent;

        setTitle("My Bookings");
        setSize(1100, 450);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();
        table = new JTable(model);

        model.addColumn("Booking ID");
        model.addColumn("Bus ID");
        model.addColumn("Passenger Name");
        model.addColumn("Seats Booked");
        model.addColumn("Seat Numbers");
        model.addColumn("Total Amount");
        model.addColumn("Payment Method");
        model.addColumn("Status");
        model.addColumn("Booking Date");

        loadMyBookings();

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Highlight cancelled bookings
        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable table, Object value, boolean isSelected,
                    boolean hasFocus, int row, int column) {

                Component c = super.getTableCellRendererComponent(
                        table, value, isSelected, hasFocus, row, column);

                String status = table.getValueAt(row, 7).toString();

                if (status.equalsIgnoreCase("CANCELLED")) {
                    c.setBackground(Color.LIGHT_GRAY);
                } else {
                    c.setBackground(Color.WHITE);
                }

                return c;
            }
        });

        JPanel bottomPanel = new JPanel();

        JButton cancelBtn = new JButton("Cancel Selected Booking");
        JButton refreshBtn = new JButton("Refresh");
        JButton backBtn = new JButton("Back");

        bottomPanel.add(cancelBtn);
        bottomPanel.add(refreshBtn);
        bottomPanel.add(backBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        cancelBtn.addActionListener(e -> cancelBooking());
        refreshBtn.addActionListener(e -> refreshTable());
        backBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    private void loadMyBookings() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM bookings WHERE user_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, userId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                int bookingId = rs.getInt("booking_id");
                int busId = rs.getInt("bus_id");
                String passengerName = rs.getString("passenger_name");
                int seatsBooked = rs.getInt("seats_booked");
                double totalAmount = rs.getDouble("total_amount");
                String paymentMethod = rs.getString("payment_method");
                String status = rs.getString("status");
                java.sql.Timestamp bookingDate = rs.getTimestamp("booking_date");

                String seatNumbers = getSeatNumbers(con, bookingId, status);

                model.addRow(new Object[]{
                        bookingId,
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
            JOptionPane.showMessageDialog(this, "Error loading bookings");
        }
    }

    // ✅ FIXED METHOD (uses booking_id)
    private String getSeatNumbers(Connection con, int bookingId, String bookingStatus) {
        StringBuilder seats = new StringBuilder();

        try {
            String query = "SELECT seat_number FROM booked_seats WHERE booking_id=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1, bookingId);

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

    private void refreshTable() {
        model.setRowCount(0);
        loadMyBookings();
    }

    private void cancelBooking() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a booking");
            return;
        }

        int bookingId = (int) model.getValueAt(selectedRow, 0);
        int busId = (int) model.getValueAt(selectedRow, 1);
        int seatsBooked = (int) model.getValueAt(selectedRow, 3);
        String status = model.getValueAt(selectedRow, 7).toString();

        if (status.equalsIgnoreCase("CANCELLED")) {
            JOptionPane.showMessageDialog(this, "Already Cancelled");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure to cancel this booking?",
                "Confirm",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            Connection con = DBConnection.getConnection();

            // Update booking status
            PreparedStatement pst1 = con.prepareStatement(
                    "UPDATE bookings SET status='CANCELLED' WHERE booking_id=?");
            pst1.setInt(1, bookingId);
            pst1.executeUpdate();

            // Return seats
            PreparedStatement pst2 = con.prepareStatement(
                    "UPDATE buses SET available_seats = available_seats + ? WHERE bus_id=?");
            pst2.setInt(1, seatsBooked);
            pst2.setInt(2, busId);
            pst2.executeUpdate();

            // Update seat status
            PreparedStatement pst3 = con.prepareStatement(
                    "UPDATE booked_seats SET status='CANCELLED' WHERE booking_id=?");
            pst3.setInt(1, bookingId);
            pst3.executeUpdate();

            JOptionPane.showMessageDialog(this, "Booking Cancelled Successfully");
            refreshTable();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error cancelling booking");
        }
    }
}