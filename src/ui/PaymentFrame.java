package ui;

import javax.swing.*;
import java.awt.*;

public class PaymentFrame extends JFrame {

    int userId, busId;
    String passengerName;
    int seatsCount;
    double totalAmount;
    String seats;
    SeatSelectionFrame parent;

    public PaymentFrame(int userId, int busId, String passengerName,
                        int seatsCount, double totalAmount, String seats,
                        SeatSelectionFrame parent) {

        this.userId = userId;
        this.busId = busId;
        this.passengerName = passengerName;
        this.seatsCount = seatsCount;
        this.totalAmount = totalAmount;
        this.seats = seats;
        this.parent = parent;

        setTitle("Payment Page");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(8, 1, 10, 10));

        add(new JLabel("Passenger: " + passengerName));
        add(new JLabel("Bus ID: " + busId));
        add(new JLabel("Seats: " + seats));
        add(new JLabel("Total Amount: ₹" + totalAmount));

        String[] methods = {"UPI", "Card", "Cash"};
        JComboBox<String> paymentBox = new JComboBox<>(methods);

        JButton payBtn = new JButton("Pay Now");
        JButton backBtn = new JButton("Back");

        add(new JLabel("Select Payment Method:"));
        add(paymentBox);
        add(payBtn);
        add(backBtn);

        payBtn.addActionListener(e -> {
            payBtn.setEnabled(false);

            String paymentMethod = paymentBox.getSelectedItem().toString();

            new ConfirmationFrame(
                    userId,
                    busId,
                    passengerName,
                    seatsCount,
                    totalAmount,
                    seats,
                    paymentMethod,
                    parent
            );

            dispose();
        });

        backBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}