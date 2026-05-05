package com.lifesim.gui;

import javax.swing.*;
import java.awt.*;

public class CharacterCreationDialog extends JDialog {
    private String playerName;
    private boolean confirmed;

    public CharacterCreationDialog(JFrame parent) {
        super(parent, "Create Your Character", true);
        setSize(450, 350);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        getContentPane().setBackground(new Color(25, 25, 35));
        setLayout(new BorderLayout(10, 10));

        JPanel headerPanel = new JPanel();
        headerPanel.setOpaque(false);
        headerPanel.setLayout(new BoxLayout(headerPanel, BoxLayout.Y_AXIS));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JLabel titleLabel = new JLabel("Life Simulator");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(new Color(255, 215, 0));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitleLabel = new JLabel("Create Your Character");
        subtitleLabel.setFont(new Font("SansSerif", Font.ITALIC, 14));
        subtitleLabel.setForeground(new Color(180, 180, 200));
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        headerPanel.add(titleLabel);
        headerPanel.add(Box.createVerticalStrut(8));
        headerPanel.add(subtitleLabel);
        add(headerPanel, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 15, 8, 15);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel nameLabel = new JLabel("Your Name:");
        nameLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        nameLabel.setForeground(new Color(200, 200, 220));
        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(nameLabel, gbc);

        JTextField nameField = new JTextField(20);
        nameField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        nameField.setBackground(new Color(45, 45, 60));
        nameField.setForeground(Color.WHITE);
        nameField.setCaretColor(Color.WHITE);
        nameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 80, 100)),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        gbc.gridx = 1;
        formPanel.add(nameField, gbc);

        JLabel infoLabel = new JLabel("<html><center>You start at age 18 with $100.<br>" +
                "Make choices to live your best life!<br>" +
                "Work, study, socialize, and more.</center></html>");
        infoLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(160, 160, 180));
        infoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(15, 15, 8, 15);
        formPanel.add(infoLabel, gbc);

        add(formPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        buttonPanel.setOpaque(false);

        JButton startBtn = new JButton("Start Life!");
        startBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        startBtn.setForeground(Color.WHITE);
        startBtn.setBackground(new Color(50, 140, 50));
        startBtn.setFocusPainted(false);
        startBtn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        startBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        startBtn.addActionListener(e -> {
            String name = nameField.getText().trim();
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter a name!", "Error",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            playerName = name;
            confirmed = true;
            dispose();
        });

        JButton quitBtn = new JButton("Quit");
        quitBtn.setFont(new Font("SansSerif", Font.BOLD, 15));
        quitBtn.setForeground(Color.WHITE);
        quitBtn.setBackground(new Color(140, 50, 50));
        quitBtn.setFocusPainted(false);
        quitBtn.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        quitBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        quitBtn.addActionListener(e -> {
            confirmed = false;
            dispose();
        });

        nameField.addActionListener(e -> startBtn.doClick());

        buttonPanel.add(startBtn);
        buttonPanel.add(quitBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    public String getPlayerName() { return playerName; }
    public boolean isConfirmed() { return confirmed; }
}
