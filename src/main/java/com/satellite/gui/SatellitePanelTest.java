package com.satellite.gui;

import com.formdev.flatlaf.FlatDarkLaf;

import javax.swing.*;

public class SatellitePanelTest {

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        SwingUtilities.invokeLater(() -> {

            JFrame frame = new JFrame("Satellite Registry");

            frame.setDefaultCloseOperation(
                    JFrame.EXIT_ON_CLOSE
            );

            frame.setSize(1100, 650);

            frame.setLocationRelativeTo(null);

            frame.add(new SatellitePanel());

            frame.setVisible(true);

        });
    }
}