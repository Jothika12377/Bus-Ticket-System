package ui;

import db.DBConnection;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class DeleteBusFrame extends JFrame {

    private AdminDashboard parent;

    public DeleteBusFrame(AdminDashboard parent) {
        this.parent = parent;

        setTitle("Delete Bus");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3, 2, 10, 10));

        JLabel busIdLabel = new JLabel("Enter Bus ID:");
        JTextField busIdField = new JTextField();

        JButton deleteBtn = new JButton("Delete Bus");
        JButton backBtn = new JButton("Back");

        add(busIdLabel);
        add(busIdField);
        add(deleteBtn);
        add(backBtn);

        deleteBtn.addActionListener(e -> {
            try {
                int busId = Integer.parseInt(busIdField.getText().trim());

                int confirm = JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this bus?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirm != JOptionPane.YES_OPTION) {
                    return;
                }

                Connection con = DBConnection.getConnection();
                String query = "DELETE FROM buses WHERE bus_id=?";
                PreparedStatement pst = con.prepareStatement(query);
                pst.setInt(1, busId);

                int rows = pst.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Bus Deleted Successfully");
                    parent.setVisible(true);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Bus ID not found");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid Bus ID");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        backBtn.addActionListener(e -> {
            parent.setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}