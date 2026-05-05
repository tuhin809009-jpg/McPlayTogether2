package com.lifesim;

import com.lifesim.gui.MainFrame;

import javax.swing.*;

public class LifeSimGame {
    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.startGame();
        });
    }
}
