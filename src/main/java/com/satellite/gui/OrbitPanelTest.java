package com.satellite.gui;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;

public class OrbitPanelTest {

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Orbit Management");

            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            frame.setSize(1200, 700);

            frame.setLocationRelativeTo(null);

            frame.add(new OrbitPanel());

            frame.setVisible(true);
        });
    }
}