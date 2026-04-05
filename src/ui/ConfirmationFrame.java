package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class ConfirmationFrame extends JFrame {

    public ConfirmationFrame(int userId, int busId, String passengerName,
                             int seatsCount, double totalAmount,
                             String seats, String paymentMethod,
                             SeatSelectionFrame parent) {

        setTitle("Booking Confirmation");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(6, 1, 10, 10));

        add(new JLabel("Booking Successful!", SwingConstants.CENTER));
        add(new JLabel("Passenger: " + passengerName));
        add(new JLabel("Seats: " + seats));
        add(new JLabel("Amount Paid: ₹" + totalAmount));
        add(new JLabel("Payment: " + paymentMethod));

        JButton doneBtn = new JButton("Done");
        add(doneBtn);

        doneBtn.addActionListener(e -> {
            parent.parent.refreshAndReturn(); // go back to bus list
            dispose();
        });

        // ===== DATABASE INSERT =====
        try {
            Connection con = DBConnection.getConnection();

            // 1. INSERT BOOKING
            String bookingQuery = "INSERT INTO bookings (user_id, bus_id, passenger_name, seats_booked, total_amount, payment_method, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
            
            PreparedStatement bookingPst = con.prepareStatement(
                    bookingQuery, Statement.RETURN_GENERATED_KEYS);

            bookingPst.setInt(1, userId);
            bookingPst.setInt(2, busId);
            bookingPst.setString(3, passengerName);
            bookingPst.setInt(4, seatsCount);
            bookingPst.setDouble(5, totalAmount);
            bookingPst.setString(6, paymentMethod);
            bookingPst.setString(7, "CONFIRMED");

            bookingPst.executeUpdate();

            // 2. GET booking_id
            int bookingId = 0;
            ResultSet rs = bookingPst.getGeneratedKeys();
            if (rs.next()) {
                bookingId = rs.getInt(1);
            }

            // 3. INSERT SEATS (VERY IMPORTANT FIX)
            String seatInsert = "INSERT INTO booked_seats (booking_id, user_id, bus_id, seat_number, passenger_name, status) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement pstSeat = con.prepareStatement(seatInsert);

            for (String seat : seats.split(",")) {
                pstSeat.setInt(1, bookingId);   // ✅ KEY FIX
                pstSeat.setInt(2, userId);
                pstSeat.setInt(3, busId);
                pstSeat.setString(4, seat.trim());
                pstSeat.setString(5, passengerName);
                pstSeat.setString(6, "BOOKED");

                pstSeat.addBatch();
            }

            pstSeat.executeBatch();

            // 4. UPDATE BUS SEATS
            String updateSeats = "UPDATE buses SET available_seats = available_seats - ? WHERE bus_id=?";
            PreparedStatement pstUpdate = con.prepareStatement(updateSeats);
            pstUpdate.setInt(1, seatsCount);
            pstUpdate.setInt(2, busId);
            pstUpdate.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }
}