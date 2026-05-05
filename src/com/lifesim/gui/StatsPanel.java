package com.lifesim.gui;

import com.lifesim.model.Person;

import javax.swing.*;
import java.awt.*;

public class StatsPanel extends JPanel {
    private final JProgressBar healthBar;
    private final JProgressBar energyBar;
    private final JProgressBar hungerBar;
    private final JProgressBar happinessBar;
    private final JProgressBar intelligenceBar;
    private final JProgressBar fitnessBar;
    private final JProgressBar charismaBar;

    private static final Color HEALTH_COLOR = new Color(220, 50, 50);
    private static final Color ENERGY_COLOR = new Color(255, 180, 0);
    private static final Color HUNGER_COLOR = new Color(180, 120, 60);
    private static final Color HAPPINESS_COLOR = new Color(255, 105, 180);
    private static final Color INTELLIGENCE_COLOR = new Color(70, 130, 220);
    private static final Color FITNESS_COLOR = new Color(50, 180, 50);
    private static final Color CHARISMA_COLOR = new Color(180, 80, 220);

    public StatsPanel() {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100)),
                " Character Stats ",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 13),
                new Color(220, 220, 220)));
        setBackground(new Color(30, 30, 40));
        setPreferredSize(new Dimension(220, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(4, 8, 4, 8);
        gbc.weightx = 1.0;

        healthBar = createStatBar("Health", HEALTH_COLOR, gbc, 0);
        energyBar = createStatBar("Energy", ENERGY_COLOR, gbc, 1);
        hungerBar = createStatBar("Hunger", HUNGER_COLOR, gbc, 2);
        happinessBar = createStatBar("Happiness", HAPPINESS_COLOR, gbc, 3);
        intelligenceBar = createStatBar("Intelligence", INTELLIGENCE_COLOR, gbc, 4);
        fitnessBar = createStatBar("Fitness", FITNESS_COLOR, gbc, 5);
        charismaBar = createStatBar("Charisma", CHARISMA_COLOR, gbc, 6);

        gbc.gridy = 14;
        gbc.weighty = 1.0;
        add(Box.createGlue(), gbc);
    }

    private JProgressBar createStatBar(String name, Color color, GridBagConstraints gbc, int row) {
        JLabel label = new JLabel(name);
        label.setForeground(color);
        label.setFont(new Font("SansSerif", Font.BOLD, 11));
        gbc.gridy = row * 2;
        gbc.gridx = 0;
        add(label, gbc);

        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(50);
        bar.setStringPainted(true);
        bar.setFont(new Font("SansSerif", Font.BOLD, 10));
        bar.setForeground(color);
        bar.setBackground(new Color(50, 50, 60));
        bar.setBorder(BorderFactory.createEmptyBorder());
        bar.setPreferredSize(new Dimension(180, 20));

        gbc.gridy = row * 2 + 1;
        add(bar, gbc);

        return bar;
    }

    public void update(Person person) {
        if (person == null) return;

        healthBar.setValue(person.getStats().getHealth());
        healthBar.setString(person.getStats().getHealth() + "%");
        energyBar.setValue(person.getStats().getEnergy());
        energyBar.setString(person.getStats().getEnergy() + "%");
        hungerBar.setValue(person.getStats().getHunger());
        hungerBar.setString(person.getStats().getHunger() + "%");
        happinessBar.setValue(person.getStats().getHappiness());
        happinessBar.setString(person.getStats().getHappiness() + "%");
        intelligenceBar.setValue(person.getStats().getIntelligence());
        intelligenceBar.setString(person.getStats().getIntelligence() + "%");
        fitnessBar.setValue(person.getStats().getFitness());
        fitnessBar.setString(person.getStats().getFitness() + "%");
        charismaBar.setValue(person.getStats().getCharisma());
        charismaBar.setString(person.getStats().getCharisma() + "%");

        updateBarColor(healthBar, HEALTH_COLOR, person.getStats().getHealth());
        updateBarColor(energyBar, ENERGY_COLOR, person.getStats().getEnergy());
        updateBarColor(hungerBar, HUNGER_COLOR, person.getStats().getHunger());
    }

    private void updateBarColor(JProgressBar bar, Color baseColor, int value) {
        if (value < 20) {
            bar.setForeground(new Color(200, 30, 30));
        } else if (value < 40) {
            bar.setForeground(new Color(220, 120, 30));
        } else {
            bar.setForeground(baseColor);
        }
    }
}
