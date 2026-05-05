package com.lifesim.gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.LinkedHashMap;
import java.util.Map;

public class ActionPanel extends JPanel {
    private final Map<String, JButton> actionButtons;

    private static final Color BTN_BG = new Color(50, 55, 70);
    private static final Color BTN_HOVER = new Color(70, 75, 95);
    private static final Color BTN_FG = new Color(230, 230, 230);

    public ActionPanel(ActionListener listener) {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100)),
                " Actions ",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 13),
                new Color(220, 220, 220)));
        setBackground(new Color(30, 30, 40));

        actionButtons = new LinkedHashMap<>();

        String[][] actions = {
            {"eat", "Eat", "Have a meal to restore hunger"},
            {"sleep", "Sleep", "Rest to restore energy"},
            {"work", "Work", "Go to work and earn money"},
            {"exercise", "Exercise", "Work out to improve fitness"},
            {"study", "Study", "Study to improve intelligence"},
            {"socialize", "Socialize", "Hang out and improve charisma"},
            {"doctor", "Doctor", "Visit the doctor to restore health"},
            {"relax", "Relax", "Take it easy and recover"},
            {"meditate", "Meditate", "Find inner peace"},
        };

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(3, 6, 3, 6);
        gbc.weightx = 1.0;

        int col = 0;
        int row = 0;
        for (String[] action : actions) {
            JButton btn = createStyledButton(action[1], action[2]);
            btn.setActionCommand(action[0]);
            btn.addActionListener(listener);
            actionButtons.put(action[0], btn);

            gbc.gridx = col;
            gbc.gridy = row;
            add(btn, gbc);

            col++;
            if (col >= 3) {
                col = 0;
                row++;
            }
        }

        gbc.gridy = row + 1;
        gbc.gridx = 0;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(8, 6, 3, 6);

        JPanel specialPanel = new JPanel(new GridLayout(1, 3, 6, 0));
        specialPanel.setOpaque(false);

        JButton shopBtn = createStyledButton("Shop", "Buy items from the shop");
        shopBtn.setActionCommand("shop");
        shopBtn.addActionListener(listener);
        shopBtn.setBackground(new Color(60, 50, 80));

        JButton careerBtn = createStyledButton("Career", "Apply for jobs");
        careerBtn.setActionCommand("career");
        careerBtn.addActionListener(listener);
        careerBtn.setBackground(new Color(50, 70, 60));

        JButton educationBtn = createStyledButton("Education", "Enroll in education");
        educationBtn.setActionCommand("education");
        educationBtn.addActionListener(listener);
        educationBtn.setBackground(new Color(50, 60, 80));

        JButton inventoryBtn = createStyledButton("Inventory", "Use items you own");
        inventoryBtn.setActionCommand("inventory");
        inventoryBtn.addActionListener(listener);
        inventoryBtn.setBackground(new Color(70, 60, 50));

        specialPanel.add(shopBtn);
        specialPanel.add(careerBtn);
        specialPanel.add(educationBtn);

        add(specialPanel, gbc);

        gbc.gridy = row + 2;
        gbc.insets = new Insets(3, 6, 3, 6);
        JPanel extraPanel = new JPanel(new GridLayout(1, 1, 6, 0));
        extraPanel.setOpaque(false);
        extraPanel.add(inventoryBtn);
        add(extraPanel, gbc);

        actionButtons.put("shop", shopBtn);
        actionButtons.put("career", careerBtn);
        actionButtons.put("education", educationBtn);
        actionButtons.put("inventory", inventoryBtn);
    }

    private JButton createStyledButton(String text, String tooltip) {
        JButton btn = new JButton(text);
        btn.setToolTipText(tooltip);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setForeground(BTN_FG);
        btn.setBackground(BTN_BG);
        btn.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(80, 80, 100), 1),
                BorderFactory.createEmptyBorder(8, 12, 8, 12)));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(BTN_HOVER);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                if (btn.isEnabled()) btn.setBackground(BTN_BG);
            }
        });

        return btn;
    }

    public void setActionsEnabled(boolean enabled) {
        for (JButton btn : actionButtons.values()) {
            btn.setEnabled(enabled);
        }
    }
}
