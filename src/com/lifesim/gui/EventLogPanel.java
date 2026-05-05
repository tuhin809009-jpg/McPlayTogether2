package com.lifesim.gui;

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.util.List;

public class EventLogPanel extends JPanel {
    private final JTextPane logArea;
    private final StyledDocument doc;
    private final Style normalStyle;
    private final Style successStyle;
    private final Style failureStyle;
    private final Style headerStyle;
    private final Style eventStyle;

    public EventLogPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(100, 100, 100)),
                " Event Log ",
                javax.swing.border.TitledBorder.CENTER,
                javax.swing.border.TitledBorder.TOP,
                new Font("SansSerif", Font.BOLD, 13),
                new Color(220, 220, 220)));
        setBackground(new Color(30, 30, 40));

        logArea = new JTextPane();
        logArea.setEditable(false);
        logArea.setBackground(new Color(20, 20, 30));
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));

        doc = logArea.getStyledDocument();

        normalStyle = doc.addStyle("normal", null);
        StyleConstants.setForeground(normalStyle, new Color(200, 200, 200));
        StyleConstants.setFontFamily(normalStyle, "Monospaced");
        StyleConstants.setFontSize(normalStyle, 12);

        successStyle = doc.addStyle("success", null);
        StyleConstants.setForeground(successStyle, new Color(100, 220, 100));
        StyleConstants.setFontFamily(successStyle, "Monospaced");
        StyleConstants.setFontSize(successStyle, 12);

        failureStyle = doc.addStyle("failure", null);
        StyleConstants.setForeground(failureStyle, new Color(255, 100, 100));
        StyleConstants.setFontFamily(failureStyle, "Monospaced");
        StyleConstants.setFontSize(failureStyle, 12);

        headerStyle = doc.addStyle("header", null);
        StyleConstants.setForeground(headerStyle, new Color(255, 215, 0));
        StyleConstants.setFontFamily(headerStyle, "Monospaced");
        StyleConstants.setFontSize(headerStyle, 12);
        StyleConstants.setBold(headerStyle, true);

        eventStyle = doc.addStyle("event", null);
        StyleConstants.setForeground(eventStyle, new Color(180, 150, 255));
        StyleConstants.setFontFamily(eventStyle, "Monospaced");
        StyleConstants.setFontSize(eventStyle, 12);
        StyleConstants.setItalic(eventStyle, true);

        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scrollPane.getViewport().setBackground(new Color(20, 20, 30));

        add(scrollPane, BorderLayout.CENTER);
    }

    public void updateLog(List<String> messages) {
        try {
            doc.remove(0, doc.getLength());
            for (String msg : messages) {
                Style style = getStyleForMessage(msg);
                doc.insertString(doc.getLength(), msg + "\n", style);
            }
            logArea.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            // ignore
        }
    }

    public void appendMessage(String message) {
        try {
            Style style = getStyleForMessage(message);
            doc.insertString(doc.getLength(), message + "\n", style);
            logArea.setCaretPosition(doc.getLength());
        } catch (BadLocationException e) {
            // ignore
        }
    }

    private Style getStyleForMessage(String msg) {
        if (msg.contains("RANDOM EVENT") || msg.contains("═")) return headerStyle;
        if (msg.contains("GAME OVER") || msg.contains("💀")) return failureStyle;
        if (msg.startsWith("🎉") || msg.startsWith("🎰") || msg.startsWith("💰") ||
            msg.startsWith("🍀") || msg.startsWith("📈") || msg.startsWith("🎂") ||
            msg.startsWith("👋") || msg.startsWith("🤝") || msg.startsWith("💡") ||
            msg.startsWith("💵") || msg.startsWith("🍕") || msg.startsWith("🏠") ||
            msg.startsWith("📦") || msg.startsWith("📰") || msg.startsWith("🐕") ||
            msg.startsWith("🎓")) return eventStyle;
        if (msg.startsWith("😢") || msg.startsWith("🤒") || msg.startsWith("🚗") ||
            msg.startsWith("🤮") || msg.startsWith("😱") || msg.startsWith("🤕") ||
            msg.startsWith("🌧") || msg.startsWith("🔫") || msg.startsWith("😰") ||
            msg.startsWith("📮") || msg.startsWith("🐝")) return failureStyle;
        if (msg.contains("→")) return normalStyle;
        if (msg.contains("─")) return headerStyle;
        return successStyle;
    }

    public void clear() {
        try {
            doc.remove(0, doc.getLength());
        } catch (BadLocationException e) {
            // ignore
        }
    }
}
