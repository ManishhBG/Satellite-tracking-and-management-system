package com.satellite.gui;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;

public class TrackingPanelTest {

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Live Satellite Tracking");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setSize(1250, 850);

            frame.setLocationRelativeTo(null);

            frame.setContentPane(new TrackingPanel());

            frame.setVisible(true);
        });
    }
}