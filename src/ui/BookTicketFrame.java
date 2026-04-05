package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BookTicketFrame extends JFrame {

    int userId;

    public BookTicketFrame(int userId) {
        this.userId = userId;

        setTitle("Book Ticket");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 10, 10));

        JLabel busIdLabel = new JLabel("Bus ID:");
        JTextField busIdField = new JTextField();

        JLabel passengerLabel = new JLabel("Passenger Name:");
        JTextField passengerField = new JTextField();

        JLabel seatsLabel = new JLabel("Seats to Book:");
        JTextField seatsField = new JTextField();

        JLabel paymentLabel = new JLabel("Payment Method:");
        String[] methods = {"UPI", "Card", "Cash"};
        JComboBox<String> paymentBox = new JComboBox<>(methods);

        JButton bookBtn = new JButton("Book Now");

        add(busIdLabel);
        add(busIdField);
        add(passengerLabel);
        add(passengerField);
        add(seatsLabel);
        add(seatsField);
        add(paymentLabel);
        add(paymentBox);
        add(new JLabel());
        add(bookBtn);

        bookBtn.addActionListener(e -> {
            try {
                int busId = Integer.parseInt(busIdField.getText());
                String passengerName = passengerField.getText();
                int seatsBooked = Integer.parseInt(seatsField.getText());
                String paymentMethod = paymentBox.getSelectedItem().toString();

                Connection con = DBConnection.getConnection();

                String busQuery = "SELECT price, available_seats FROM buses WHERE bus_id=?";
                PreparedStatement busPst = con.prepareStatement(busQuery);
                busPst.setInt(1, busId);
                ResultSet rs = busPst.executeQuery();

                if (rs.next()) {
                    double price = rs.getDouble("price");
                    int availableSeats = rs.getInt("available_seats");

                    if (seatsBooked <= availableSeats) {
                        double totalAmount = price * seatsBooked;

                        String bookingQuery = "INSERT INTO bookings (user_id, bus_id, passenger_name, seats_booked, total_amount, payment_method, status) VALUES (?, ?, ?, ?, ?, ?, ?)";
                        PreparedStatement bookingPst = con.prepareStatement(bookingQuery);
                        bookingPst.setInt(1, userId);
                        bookingPst.setInt(2, busId);
                        bookingPst.setString(3, passengerName);
                        bookingPst.setInt(4, seatsBooked);
                        bookingPst.setDouble(5, totalAmount);
                        bookingPst.setString(6, paymentMethod);
                        bookingPst.setString(7, "Confirmed");

                        int bookingRows = bookingPst.executeUpdate();

                        if (bookingRows > 0) {
                            String updateSeatsQuery = "UPDATE buses SET available_seats = available_seats - ? WHERE bus_id=?";
                            PreparedStatement updatePst = con.prepareStatement(updateSeatsQuery);
                            updatePst.setInt(1, seatsBooked);
                            updatePst.setInt(2, busId);
                            updatePst.executeUpdate();

                            JOptionPane.showMessageDialog(this, "Booking Confirmed!\nTotal Amount: " + totalAmount);
                            dispose();
                        }

                    } else {
                        JOptionPane.showMessageDialog(this, "Not enough seats available");
                    }
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Bus ID");
                }

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        setVisible(true);
    }
}