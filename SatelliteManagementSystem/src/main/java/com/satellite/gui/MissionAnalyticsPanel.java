package com.satellite.gui;

import com.satellite.model.Mission;
import com.satellite.service.MissionService;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MissionAnalyticsPanel extends JPanel {

    private MissionService service;

    public MissionAnalyticsPanel() {

        service = new MissionService();

        setLayout(new BorderLayout(20, 20));

        setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel heading = new JLabel("Mission Analytics");

        heading.setFont(new Font("Arial", Font.BOLD, 28));

        add(heading, BorderLayout.NORTH);

        loadAnalytics();
    }

    private void loadAnalytics() {

        JPanel cards = new JPanel(
                new GridLayout(1, 4, 15, 15)
        );

        try {

            List<Mission> missions = service.getAllMissions();

            int total = missions.size();
            int active = 0;
            int completed = 0;
            int planned = 0;

            for (Mission mission : missions) {

                String status = mission.getMissionStatus();

                if (status.equalsIgnoreCase("Active")) {
                    active++;
                }

                else if (status.equalsIgnoreCase("Completed")) {
                    completed++;
                }

                else if (status.equalsIgnoreCase("Planned")) {
                    planned++;
                }
            }

            cards.add(createCard("TOTAL MISSIONS", total));

            cards.add(createCard("ACTIVE MISSIONS", active));

            cards.add(createCard("COMPLETED", completed));

            cards.add(createCard("PLANNED", planned));

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Analytics error: " + e.getMessage()
            );
        }

        add(cards, BorderLayout.CENTER);
    }

    private JPanel createCard(String title, int value) {

        JPanel card = new JPanel(new BorderLayout(10, 20));

        card.setBackground(new Color(35, 45, 65));

        card.setBorder(
                BorderFactory.createEmptyBorder(25, 20, 25, 20)
        );

        JLabel heading = new JLabel(title);

        heading.setForeground(Color.LIGHT_GRAY);

        heading.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel number = new JLabel(String.valueOf(value));

        number.setForeground(Color.WHITE);

        number.setFont(new Font("Arial", Font.BOLD, 35));

        card.add(heading, BorderLayout.NORTH);

        card.add(number, BorderLayout.CENTER);

        return card;
    }
}