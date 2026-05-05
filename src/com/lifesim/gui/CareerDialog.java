package com.lifesim.gui;

import com.lifesim.engine.ActionResult;
import com.lifesim.engine.GameEngine;
import com.lifesim.model.Career;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class CareerDialog extends JDialog {
    public CareerDialog(JFrame parent, GameEngine engine, Runnable onUpdate) {
        super(parent, "Career Center", true);
        setSize(650, 450);
        setLocationRelativeTo(parent);
        getContentPane().setBackground(new Color(30, 30, 40));
        setLayout(new BorderLayout(10, 10));

        JPanel headerPanel = new JPanel(new GridLayout(3, 1));
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

        JLabel title = new JLabel("Career Center", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(new Color(100, 220, 100));

        JLabel currentJob = new JLabel("Current: " + engine.getPerson().getCareer().getJobTitle() +
                " ($" + engine.getPerson().getCareer().getSalary() + "/day)", SwingConstants.CENTER);
        currentJob.setFont(new Font("SansSerif", Font.PLAIN, 13));
        currentJob.setForeground(new Color(200, 200, 200));

        JLabel stats = new JLabel("Intelligence: " + engine.getPerson().getStats().getIntelligence() +
                " | Charisma: " + engine.getPerson().getStats().getCharisma() +
                " | Education: " + engine.getPerson().getEducation().getLevelName(), SwingConstants.CENTER);
        stats.setFont(new Font("SansSerif", Font.PLAIN, 11));
        stats.setForeground(new Color(180, 180, 180));

        headerPanel.add(title);
        headerPanel.add(currentJob);
        headerPanel.add(stats);
        add(headerPanel, BorderLayout.NORTH);

        List<Career.Job> available = engine.getPerson().getCareer().getAvailableJobs(
                engine.getPerson().getStats().getIntelligence(),
                engine.getPerson().getStats().getCharisma(),
                engine.getPerson().getEducation().getCurrentLevel());

        if (available.isEmpty()) {
            JLabel noJobs = new JLabel("No jobs available. Improve your stats or education!", SwingConstants.CENTER);
            noJobs.setFont(new Font("SansSerif", Font.ITALIC, 14));
            noJobs.setForeground(new Color(255, 150, 150));
            add(noJobs, BorderLayout.CENTER);
        } else {
            String[] columns = {"Job Title", "Salary/Day", "Req. Intelligence", "Req. Charisma", "Req. Education"};
            Object[][] data = new Object[available.size()][5];

            for (int i = 0; i < available.size(); i++) {
                Career.Job job = available.get(i);
                data[i][0] = job.getTitle();
                data[i][1] = "$" + job.getBaseSalary();
                data[i][2] = job.getRequiredIntelligence();
                data[i][3] = job.getRequiredCharisma();
                data[i][4] = job.getRequiredEducation().getName();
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

            JButton applyBtn = new JButton("Apply for Job");
            applyBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
            applyBtn.setForeground(Color.WHITE);
            applyBtn.setBackground(new Color(50, 120, 50));
            applyBtn.setFocusPainted(false);
            applyBtn.addActionListener(e -> {
                int row = table.getSelectedRow();
                if (row < 0) {
                    JOptionPane.showMessageDialog(this, "Select a job to apply for.", "No Selection",
                            JOptionPane.WARNING_MESSAGE);
                    return;
                }
                Career.Job job = available.get(row);
                ActionResult result = engine.applyForJob(job);
                JOptionPane.showMessageDialog(this, result.getFullMessage(),
                        result.isSuccess() ? "Hired!" : "Application Failed",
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

            buttonPanel.add(applyBtn);
            buttonPanel.add(closeBtn);
            add(buttonPanel, BorderLayout.SOUTH);
        }
    }
}
