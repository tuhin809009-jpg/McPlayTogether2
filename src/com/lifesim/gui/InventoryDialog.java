package com.lifesim.gui;

import com.lifesim.engine.ActionResult;
import com.lifesim.engine.GameEngine;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.Map;

public class InventoryDialog extends JDialog {
    public InventoryDialog(JFrame parent, GameEngine engine, Runnable onUpdate) {
        super(parent, "Inventory", true);
        setSize(500, 400);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(30, 30, 40));
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Your Inventory", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(255, 180, 50));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(title, BorderLayout.NORTH);

        var items = engine.getPerson().getInventory().getAllItems();

        if (items.isEmpty()) {
            JLabel empty = new JLabel("Your inventory is empty. Visit the shop!", SwingConstants.CENTER);
            empty.setFont(new Font("SansSerif", Font.ITALIC, 14));
            empty.setForeground(new Color(180, 180, 180));
            add(empty, BorderLayout.CENTER);
        } else {
            String[] columns = {"Item", "Quantity", "Effect", "Boost"};
            Object[][] data = new Object[items.size()][4];

            for (int i = 0; i < items.size(); i++) {
                Map.Entry<String, Integer> entry = items.get(i);
                var detail = engine.getPerson().getInventory().getItemDetails(entry.getKey());
                data[i][0] = entry.getKey();
                data[i][1] = entry.getValue();
                data[i][2] = detail != null ? capitalize(detail.getStatAffected()) : "?";
                data[i][3] = detail != null ? "+" + detail.getStatBoost() : "?";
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
            add(scrollPane, BorderLayout.CENTER);

            JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
            buttonPanel.setOpaque(false);

            JButton useBtn = new JButton("Use Item");
            useBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
            useBtn.setForeground(Color.WHITE);
            useBtn.setBackground(new Color(50, 100, 120));
            useBtn.setFocusPainted(false);
            useBtn.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select an item to use.", "No Selection",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String itemName = (String) model.getValueAt(row, 0);
                ActionResult result = engine.useItem(itemName);
                JOptionPane.showMessageDialog(this, result.getFullMessage(),
                        result.isSuccess() ? "Item Used" : "Error",
                        result.isSuccess() ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
                if (result.isSuccess()) {
                    onUpdate.run();
                    dispose();
                }
            });

            JButton closeBtn = new JButton("Close");
            closeBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
            closeBtn.setForeground(Color.WHITE);
            closeBtn.setBackground(new Color(100, 50, 50));
            closeBtn.setFocusPainted(false);
            closeBtn.addActionListener(e -> dispose());

            buttonPanel.add(useBtn);
            buttonPanel.add(closeBtn);
            add(buttonPanel, BorderLayout.SOUTH);
        }
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }
}
