package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UIStyles {

    public static final Color BG = new Color(245, 247, 250);
    public static final Color PANEL = Color.WHITE;
    public static final Color PRIMARY = new Color(41, 128, 185);
    public static final Color SUCCESS = new Color(39, 174, 96);
    public static final Color DANGER = new Color(192, 57, 43);
    public static final Color TEXT = new Color(44, 62, 80);

    public static Font titleFont() {
        return new Font("Arial", Font.BOLD, 24);
    }

    public static Font subTitleFont() {
        return new Font("Arial", Font.BOLD, 18);
    }

    public static Font labelFont() {
        return new Font("Arial", Font.BOLD, 14);
    }

    public static Font buttonFont() {
        return new Font("Arial", Font.BOLD, 15);
    }

    public static Font textFont() {
        return new Font("Arial", Font.PLAIN, 14);
    }

    public static JLabel createTitle(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(titleFont());
        label.setForeground(TEXT);
        return label;
    }

    public static JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(labelFont());
        label.setForeground(TEXT);
        return label;
    }

    public static JTextField createTextField() {
        JTextField field = new JTextField();
        field.setFont(textFont());
        field.setPreferredSize(new Dimension(200, 32));
        return field;
    }

    public static JPasswordField createPasswordField() {
        JPasswordField field = new JPasswordField();
        field.setFont(textFont());
        field.setPreferredSize(new Dimension(200, 32));
        return field;
    }

    public static JButton createButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(buttonFont());
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 14, 10, 14));
        return button;
    }

    public static JPanel createMainPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(BG);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));
        return panel;
    }

    public static JPanel createCardPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220)),
                new EmptyBorder(20, 20, 20, 20)
        ));
        return panel;
    }
}