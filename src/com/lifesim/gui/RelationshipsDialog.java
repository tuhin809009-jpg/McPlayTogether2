package com.lifesim.gui;

import com.lifesim.engine.GameEngine;
import com.lifesim.model.Relationship;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class RelationshipsDialog extends JDialog {
    public RelationshipsDialog(JFrame parent, GameEngine engine) {
        super(parent, "Relationships", true);
        setSize(450, 350);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(30, 30, 40));
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Your Relationships", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(255, 105, 180));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(title, BorderLayout.NORTH);

        List<Relationship> relationships = engine.getPerson().getRelationships();

        if (relationships.isEmpty()) {
            JLabel empty = new JLabel("You haven't met anyone yet. Try socializing!", SwingConstants.CENTER);
            empty.setFont(new Font("SansSerif", Font.ITALIC, 14));
            empty.setForeground(new Color(180, 180, 180));
            add(empty, BorderLayout.CENTER);
        } else {
            String[] columns = {"Name", "Type", "Affection"};
            Object[][] data = new Object[relationships.size()][3];

            for (int i = 0; i < relationships.size(); i++) {
                Relationship r = relationships.get(i);
                data[i][0] = r.getName();
                data[i][1] = r.getType().getLabel();
                data[i][2] = r.getAffection() + "%";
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
            for (int i = 0; i < columns.length; i++) {
                table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
            }

            JScrollPane scrollPane = new JScrollPane(table);
            scrollPane.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            scrollPane.getViewport().setBackground(new Color(40, 40, 55));
            add(scrollPane, BorderLayout.CENTER);
        }

        JButton closeBtn = new JButton("Close");
        closeBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setBackground(new Color(100, 50, 50));
        closeBtn.setFocusPainted(false);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setOpaque(false);
        btnPanel.add(closeBtn);
        closeBtn.addActionListener(e -> dispose());
        add(btnPanel, BorderLayout.SOUTH);
    }
}
