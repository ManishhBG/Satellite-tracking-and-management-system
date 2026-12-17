package com.satellite.gui;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;

public class MissionPanelTest {

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Mission Control");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setSize(1100, 700);

            frame.setLocationRelativeTo(null);

            frame.setContentPane(new MissionPanel());

            frame.setVisible(true);
        });
    }
}