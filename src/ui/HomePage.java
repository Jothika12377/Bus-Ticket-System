package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class HomePage extends JFrame {

    public HomePage() {
        setTitle("Bus Ticket Booking System");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        BackgroundPanel mainPanel = new BackgroundPanel("src/images/bus.png");
        mainPanel.setLayout(new BorderLayout());

        JLabel title = new JLabel("Bus Ticket Booking System", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 30));
        title.setForeground(Color.WHITE);
        title.setBorder(new EmptyBorder(25, 10, 10, 10));

        JLabel subtitle = new JLabel("Admin and User Portal", SwingConstants.CENTER);
        subtitle.setFont(new Font("Arial", Font.BOLD, 18));
        subtitle.setForeground(Color.WHITE);
        subtitle.setBorder(new EmptyBorder(0, 10, 20, 10));

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.setOpaque(false);
        topPanel.add(title);
        topPanel.add(subtitle);

        JPanel cardPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        cardPanel.setOpaque(true);
        cardPanel.setBackground(new Color(0, 0, 0, 140));
        cardPanel.setBorder(new EmptyBorder(25, 25, 25, 25));

        JButton adminBtn = new JButton("Admin Login");
        JButton userBtn = new JButton("User Login");
        JButton registerBtn = new JButton("User Register");

        Font btnFont = new Font("Arial", Font.BOLD, 16);
        adminBtn.setFont(btnFont);
        userBtn.setFont(btnFont);
        registerBtn.setFont(btnFont);

        adminBtn.setFocusPainted(false);
        userBtn.setFocusPainted(false);
        registerBtn.setFocusPainted(false);

        cardPanel.add(adminBtn);
        cardPanel.add(userBtn);
        cardPanel.add(registerBtn);

        JPanel centerWrap = new JPanel(new GridBagLayout());
        centerWrap.setOpaque(false);
        cardPanel.setPreferredSize(new Dimension(340, 220));
        centerWrap.add(cardPanel);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerWrap, BorderLayout.CENTER);

        adminBtn.addActionListener(e -> {
            new AdminLoginFrame();
            dispose();
        });

        userBtn.addActionListener(e -> {
            new UserLoginFrame();
            dispose();
        });

        registerBtn.addActionListener(e -> {
            setVisible(false);
            new UserRegisterFrame(this);
        });

        add(mainPanel);
        setVisible(true);
    }

    static class BackgroundPanel extends JPanel {
        private final Image backgroundImage;

        public BackgroundPanel(String path) {
            backgroundImage = new ImageIcon(path).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
            g.setColor(new Color(0, 0, 0, 110));
            g.fillRect(0, 0, getWidth(), getHeight());
        }
    }
}