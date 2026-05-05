package com.lifesim.gui;

import com.lifesim.model.Person;

import javax.swing.*;
import java.awt.*;

public class StatusBar extends JPanel {
    private final JLabel nameLabel;
    private final JLabel ageLabel;
    private final JLabel moneyLabel;
    private final JLabel dayLabel;
    private final JLabel timeLabel;
    private final JLabel jobLabel;
    private final JLabel educationLabel;

    public StatusBar() {
        setLayout(new GridLayout(1, 7, 10, 0));
        setBackground(new Color(25, 25, 35));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(60, 60, 80)),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)));

        nameLabel = createLabel("Name: ---", new Color(255, 215, 0));
        ageLabel = createLabel("Age: --", new Color(150, 200, 255));
        moneyLabel = createLabel("Money: $0", new Color(100, 220, 100));
        dayLabel = createLabel("Day: 1", new Color(200, 180, 255));
        timeLabel = createLabel("Time: 8:00", new Color(255, 200, 150));
        jobLabel = createLabel("Job: ---", new Color(255, 150, 150));
        educationLabel = createLabel("Edu: ---", new Color(150, 220, 255));

        add(nameLabel);
        add(ageLabel);
        add(moneyLabel);
        add(dayLabel);
        add(timeLabel);
        add(jobLabel);
        add(educationLabel);
    }

    private JLabel createLabel(String text, Color color) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("SansSerif", Font.BOLD, 12));
        label.setForeground(color);
        return label;
    }

    public void update(Person person) {
        if (person == null) return;

        nameLabel.setText("👤 " + person.getName());
        ageLabel.setText("🎂 Age: " + person.getAge());
        moneyLabel.setText("💰 $" + String.format("%.0f", person.getMoney()));
        dayLabel.setText("📅 Day " + person.getCurrentDay());
        timeLabel.setText("🕐 " + String.format("%02d:00 %s", person.getCurrentHour(), person.getTimeOfDay()));
        jobLabel.setText("💼 " + person.getCareer().getJobTitle());
        educationLabel.setText("🎓 " + person.getEducation().getLevelName());
    }
}
