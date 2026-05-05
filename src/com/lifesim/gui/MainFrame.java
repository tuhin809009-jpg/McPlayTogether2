package com.lifesim.gui;

import com.lifesim.engine.ActionResult;
import com.lifesim.engine.GameEngine;
import com.lifesim.model.Education;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame implements ActionListener {
    private final GameEngine engine;
    private final StatsPanel statsPanel;
    private final ActionPanel actionPanel;
    private final EventLogPanel eventLogPanel;
    private final StatusBar statusBar;

    public MainFrame() {
        super("Life Simulator - Pure Java Edition");
        this.engine = new GameEngine();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 600));
        setLocationRelativeTo(null);

        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            // fallback
        }

        getContentPane().setBackground(new Color(30, 30, 40));
        setLayout(new BorderLayout(5, 5));

        statusBar = new StatusBar();
        add(statusBar, BorderLayout.NORTH);

        statsPanel = new StatsPanel();
        add(statsPanel, BorderLayout.WEST);

        eventLogPanel = new EventLogPanel();
        add(eventLogPanel, BorderLayout.CENTER);

        actionPanel = new ActionPanel(this);
        add(actionPanel, BorderLayout.SOUTH);

        JMenuBar menuBar = createMenuBar();
        setJMenuBar(menuBar);

        actionPanel.setActionsEnabled(false);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(35, 35, 50));
        menuBar.setBorderPainted(false);

        JMenu gameMenu = createMenu("Game");
        gameMenu.add(createMenuItem("New Game", "new_game"));
        gameMenu.addSeparator();
        gameMenu.add(createMenuItem("Exit", "exit"));

        JMenu viewMenu = createMenu("View");
        viewMenu.add(createMenuItem("Relationships", "relationships"));
        viewMenu.add(createMenuItem("Full Log", "full_log"));

        JMenu helpMenu = createMenu("Help");
        helpMenu.add(createMenuItem("How to Play", "help"));
        helpMenu.add(createMenuItem("About", "about"));

        menuBar.add(gameMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);

        return menuBar;
    }

    private JMenu createMenu(String name) {
        JMenu menu = new JMenu(name);
        menu.setForeground(new Color(200, 200, 220));
        menu.setFont(new Font("SansSerif", Font.BOLD, 12));
        return menu;
    }

    private JMenuItem createMenuItem(String name, String command) {
        JMenuItem item = new JMenuItem(name);
        item.setActionCommand(command);
        item.addActionListener(this);
        item.setBackground(new Color(40, 40, 55));
        item.setForeground(new Color(200, 200, 220));
        return item;
    }

    public void startGame() {
        setVisible(true);

        CharacterCreationDialog dialog = new CharacterCreationDialog(this);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            engine.startNewGame(dialog.getPlayerName());
            actionPanel.setActionsEnabled(true);
            updateUI();
        }
    }

    private void updateUI() {
        if (engine.getPerson() == null) return;

        statsPanel.update(engine.getPerson());
        statusBar.update(engine.getPerson());
        eventLogPanel.updateLog(engine.getEventLog());

        if (engine.isGameOver()) {
            actionPanel.setActionsEnabled(false);
            showGameOverDialog();
        }
    }

    private void showGameOverDialog() {
        var person = engine.getPerson();
        String msg = String.format("""
                GAME OVER
                
                %s lived to age %d
                
                Days Survived: %d
                Final Money: $%.0f
                Career: %s
                Education: %s
                
                Would you like to play again?""",
                person.getName(), person.getAge(),
                person.getTotalDaysLived(), person.getMoney(),
                person.getCareer().getJobTitle(),
                person.getEducation().getLevelName());

        int choice = JOptionPane.showConfirmDialog(this, msg, "Game Over",
                JOptionPane.YES_NO_OPTION, JOptionPane.INFORMATION_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            startNewGame();
        }
    }

    private void startNewGame() {
        CharacterCreationDialog dialog = new CharacterCreationDialog(this);
        dialog.setVisible(true);

        if (dialog.isConfirmed()) {
            engine.startNewGame(dialog.getPlayerName());
            actionPanel.setActionsEnabled(true);
            eventLogPanel.clear();
            updateUI();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String command = e.getActionCommand();

        switch (command) {
            case "new_game" -> startNewGame();
            case "exit" -> System.exit(0);
            case "relationships" -> showRelationships();
            case "full_log" -> showFullLog();
            case "help" -> showHelp();
            case "about" -> showAbout();
            case "shop" -> showShop();
            case "career" -> showCareer();
            case "education" -> handleEducation();
            case "inventory" -> showInventory();
            default -> {
                if (engine.getPerson() != null && !engine.isGameOver()) {
                    engine.performAction(command);
                    updateUI();
                }
            }
        }
    }

    private void showShop() {
        if (engine.getPerson() == null) return;
        ShopDialog dialog = new ShopDialog(this, engine, this::updateUI);
        dialog.setVisible(true);
        updateUI();
    }

    private void showCareer() {
        if (engine.getPerson() == null) return;
        CareerDialog dialog = new CareerDialog(this, engine, this::updateUI);
        dialog.setVisible(true);
        updateUI();
    }

    private void showInventory() {
        if (engine.getPerson() == null) return;
        InventoryDialog dialog = new InventoryDialog(this, engine, this::updateUI);
        dialog.setVisible(true);
        updateUI();
    }

    private void showRelationships() {
        if (engine.getPerson() == null) return;
        RelationshipsDialog dialog = new RelationshipsDialog(this, engine);
        dialog.setVisible(true);
    }

    private void handleEducation() {
        if (engine.getPerson() == null) return;

        Education edu = engine.getPerson().getEducation();

        if (edu.isStudying()) {
            JOptionPane.showMessageDialog(this,
                    "You're currently studying for: " + edu.getNextLevel().getName() +
                    "\nProgress: " + edu.getStudyProgress() + "%\n\nKeep using 'Study' to progress!",
                    "Education", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        Education.Level next = edu.getNextLevel();
        if (next == null) {
            JOptionPane.showMessageDialog(this,
                    "You've achieved the highest education level! (PhD)",
                    "Education", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        String msg = String.format("""
                Current Education: %s
                
                Next Level: %s
                Cost: $%d
                Required Intelligence: %d
                Your Intelligence: %d
                Your Money: $%.0f
                
                Enroll now?""",
                edu.getLevelName(),
                next.getName(),
                next.getCost(),
                next.getRequiredIntelligence(),
                engine.getPerson().getStats().getIntelligence(),
                engine.getPerson().getMoney());

        int choice = JOptionPane.showConfirmDialog(this, msg, "Education Center",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

        if (choice == JOptionPane.YES_OPTION) {
            ActionResult result = engine.enrollEducation();
            JOptionPane.showMessageDialog(this, result.getFullMessage(),
                    result.isSuccess() ? "Enrolled!" : "Can't Enroll",
                    result.isSuccess() ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
            updateUI();
        }
    }

    private void showFullLog() {
        JTextArea logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(20, 20, 30));
        logArea.setForeground(new Color(200, 200, 200));

        StringBuilder sb = new StringBuilder();
        for (String line : engine.getEventLog()) {
            sb.append(line).append("\n");
        }
        logArea.setText(sb.toString());

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setPreferredSize(new Dimension(600, 400));

        JOptionPane.showMessageDialog(this, scrollPane, "Full Event Log",
                JOptionPane.PLAIN_MESSAGE);
    }

    private void showHelp() {
        String help = """
                HOW TO PLAY
                ════════════════════════════
                
                GOAL: Live your best life! Make choices to survive
                and thrive in this life simulation.
                
                STATS:
                • Health - Your physical well-being. Reaches 0 = death
                • Energy - Required for most activities. Sleep to restore
                • Hunger - Eat to keep it up. Starving damages health
                • Happiness - Your mood. Affected by many activities
                • Intelligence - Improve by studying. Unlocks careers
                • Fitness - Improve by exercising. Boosts work earnings
                • Charisma - Improve by socializing. Unlocks careers
                
                ACTIONS:
                • Eat - Restore hunger ($10 or free scrounge)
                • Sleep - Restore energy (8 hours)
                • Work - Earn money (need a job first!)
                • Exercise - Boost fitness and health
                • Study - Boost intelligence, progress education
                • Socialize - Boost charisma and happiness
                • Doctor - Restore health ($50)
                • Relax - Small boost to happiness and energy
                • Meditate - Boost happiness, energy, intelligence
                
                TIPS:
                • Get a job as soon as possible!
                • Study to unlock better careers
                • Keep all your stats balanced
                • Visit the shop for items that boost stats
                • Random events can help or hurt you
                • Watch out for low hunger - it damages health!
                """;

        JTextArea helpArea = new JTextArea(help);
        helpArea.setEditable(false);
        helpArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        helpArea.setBackground(new Color(20, 20, 30));
        helpArea.setForeground(new Color(200, 200, 220));

        JScrollPane scrollPane = new JScrollPane(helpArea);
        scrollPane.setPreferredSize(new Dimension(500, 450));

        JOptionPane.showMessageDialog(this, scrollPane, "How to Play",
                JOptionPane.PLAIN_MESSAGE);
    }

    private void showAbout() {
        JOptionPane.showMessageDialog(this,
                """
                Life Simulator v1.0
                
                A pure Java life simulation game.
                No external dependencies required!
                
                Built with Java Swing.
                """,
                "About", JOptionPane.INFORMATION_MESSAGE);
    }
}
