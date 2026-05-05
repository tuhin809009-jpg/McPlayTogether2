package com.lifesim.gui;

import com.lifesim.engine.ActionResult;
import com.lifesim.engine.GameEngine;
import com.lifesim.model.Item;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ShopDialog extends JDialog {
    private final GameEngine engine;
    private final Runnable onUpdate;

    public ShopDialog(JFrame parent, GameEngine engine, Runnable onUpdate) {
        super(parent, "Shop", true);
        this.engine = engine;
        this.onUpdate = onUpdate;

        setSize(700, 500);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(30, 30, 40));
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Welcome to the Shop!", SwingConstants.CENTER);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(new Color(255, 215, 0));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(titleLabel, BorderLayout.NORTH);

        JLabel balanceLabel = new JLabel("Balance: $" + String.format("%.0f", engine.getPerson().getMoney()),
                SwingConstants.CENTER);
        balanceLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        balanceLabel.setForeground(new Color(100, 220, 100));

        String[] columns = {"Name", "Category", "Effect", "Boost", "Price"};
        Item[] items = Item.getShopItems();
        Object[][] data = new Object[items.length][5];

        for (int i = 0; i < items.length; i++) {
            data[i][0] = items[i].getName();
            data[i][1] = items[i].getCategory().name();
            data[i][2] = capitalize(items[i].getStatAffected());
            data[i][3] = "+" + items[i].getStatBoost();
            data[i][4] = "$" + items[i].getPrice();
        }

        DefaultTableModel model = new DefaultTableModel(data, columns) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        JTable table = new JTable(model);
        table.setBackground(new Color(40, 40, 55));
        table.setForeground(new Color(210, 210, 210));
        table.setFont(new Font("SansSerif", Font.PLAIN, 12));
        table.setSelectionBackground(new Color(60, 60, 90));
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(60, 60, 75));
        table.setRowHeight(28);
        table.getTableHeader().setBackground(new Color(40, 40, 60));
        table.getTableHeader().setForeground(new Color(200, 200, 220));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 12));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 1; i < columns.length; i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        scrollPane.getViewport().setBackground(new Color(40, 40, 55));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setOpaque(false);
        centerPanel.add(balanceLabel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        buttonPanel.setOpaque(false);

        JButton buyBtn = new JButton("Buy Selected");
        buyBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        buyBtn.setForeground(Color.WHITE);
        buyBtn.setBackground(new Color(50, 120, 50));
        buyBtn.setFocusPainted(false);
        buyBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Select an item to buy.", "No Selection",
                        JOptionPane.WARNING_MESSAGE);
                return;
            }
            Item item = items[row];
            ActionResult result = engine.buyItem(item);
            if (result.isSuccess()) {
                balanceLabel.setText("Balance: $" + String.format("%.0f", engine.getPerson().getMoney()));
                onUpdate.run();
            }
            JOptionPane.showMessageDialog(this, result.getFullMessage(),
                    result.isSuccess() ? "Purchase Complete" : "Purchase Failed",
                    result.isSuccess() ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
        });

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBackground(new Color(100, 50, 50));
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(e -> dispose());

        buttonPanel.add(buyBtn);
        buttonPanel.add(closeBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
