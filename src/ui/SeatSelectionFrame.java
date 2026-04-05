package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class SeatSelectionFrame extends JFrame {

    int userId;
    int busId;
    String passengerName;
    UserBusBookingFrame parent;

    int totalSeats = 0;   // ✅ NEW

    ArrayList<JButton> seatButtons = new ArrayList<>();
    Set<String> selectedSeats = new HashSet<>();
    Set<String> bookedSeats = new HashSet<>();

    JLabel selectedLabel;
    JLabel totalLabel;

    double seatPrice = 0.0;

    public SeatSelectionFrame(int userId, int busId, String passengerName, UserBusBookingFrame parent) {
        this.userId = userId;
        this.busId = busId;
        this.passengerName = passengerName;
        this.parent = parent;

        setTitle("Seat Selection - Bus " + busId);
        setSize(700, 650);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        loadBusDetails();   // ✅ load price + total seats
        loadBookedSeats();

        JLabel title = new JLabel("Select Seats", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel seatPanel = new JPanel(new GridLayout(0, 4, 15, 15));

        // ✅ DYNAMIC LOOP
        for (int i = 1; i <= totalSeats; i++) {
            String seatNo = "S" + i;
            JButton seatBtn = new JButton(seatNo);
            seatBtn.setFocusPainted(false);

            if (bookedSeats.contains(seatNo)) {
                seatBtn.setBackground(Color.RED);
                seatBtn.setEnabled(false);
            } else {
                seatBtn.setBackground(Color.GREEN);
                seatBtn.addActionListener(e -> toggleSeat(seatBtn, seatNo));
            }

            seatButtons.add(seatBtn);
            seatPanel.add(seatBtn);
        }

        add(seatPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new GridLayout(5, 1, 10, 10));

        selectedLabel = new JLabel("Selected Seats: None");
        totalLabel = new JLabel("Total Amount: 0.0");

        JPanel legendPanel = new JPanel();
        legendPanel.add(makeLegend("Available", Color.GREEN));
        legendPanel.add(makeLegend("Booked", Color.RED));
        legendPanel.add(makeLegend("Selected", Color.YELLOW));

        JButton proceedBtn = new JButton("Proceed to Payment");
        JButton backBtn = new JButton("Back");

        bottomPanel.add(selectedLabel);
        bottomPanel.add(totalLabel);
        bottomPanel.add(legendPanel);

        JPanel btnPanel = new JPanel();
        btnPanel.add(proceedBtn);
        btnPanel.add(backBtn);

        bottomPanel.add(new JLabel());
        bottomPanel.add(btnPanel);

        add(bottomPanel, BorderLayout.SOUTH);

        proceedBtn.addActionListener(e -> proceedToPayment());

        backBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }

    private JPanel makeLegend(String text, Color color) {
        JPanel panel = new JPanel();
        JButton box = new JButton();
        box.setEnabled(false);
        box.setBackground(color);
        box.setPreferredSize(new Dimension(20, 20));
        panel.add(box);
        panel.add(new JLabel(text));
        return panel;
    }

    private void toggleSeat(JButton seatBtn, String seatNo) {
        if (selectedSeats.contains(seatNo)) {
            selectedSeats.remove(seatNo);
            seatBtn.setBackground(Color.GREEN);
        } else {
            selectedSeats.add(seatNo);
            seatBtn.setBackground(Color.YELLOW);
        }

        updateSelectionInfo();
    }

    private void updateSelectionInfo() {
        if (selectedSeats.isEmpty()) {
            selectedLabel.setText("Selected Seats: None");
            totalLabel.setText("Total Amount: 0.0");
        } else {
            selectedLabel.setText("Selected Seats: " + selectedSeats);
            totalLabel.setText("Total Amount: " + (selectedSeats.size() * seatPrice));
        }
    }

    // ✅ NEW METHOD
    private void loadBusDetails() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "SELECT price, total_seats FROM buses WHERE bus_id=?");
            pst.setInt(1, busId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                seatPrice = rs.getDouble("price");
                totalSeats = rs.getInt("total_seats");   // ✅ IMPORTANT
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadBookedSeats() {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(
                    "SELECT seat_number FROM booked_seats WHERE bus_id=? AND status='BOOKED'");
            pst.setInt(1, busId);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                bookedSeats.add(rs.getString("seat_number"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void proceedToPayment() {
        if (selectedSeats.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select seats");
            return;
        }

        double totalAmount = selectedSeats.size() * seatPrice;
        String seatList = String.join(",", selectedSeats);

        new PaymentFrame(
                userId,
                busId,
                passengerName,
                selectedSeats.size(),
                totalAmount,
                seatList,
                this
        );

        setVisible(false);
    }
}