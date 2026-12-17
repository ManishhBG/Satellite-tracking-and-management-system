package com.satellite.gui;

import com.formdev.flatlaf.FlatDarkLaf;
import com.satellite.service.DashboardService;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    public DashboardFrame() {

        setTitle("Satellite Tracking & Orbital Management System");
        setSize(1200, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        createSidebar();
        createContent();
    }

    private void createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(new Color(20, 27, 40));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  ORBIT CONTROL");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 20));
        logo.setBorder(BorderFactory.createEmptyBorder(30, 15, 40, 10));

        sidebar.add(logo);

        String[] menuItems = {
                "Overview",
                "Satellite Registry",
                "Orbit Management",
                "Live Tracking",
                "Mission Control",
                "Analytics"
        };

        for (String item : menuItems) {

            JButton button = new JButton(item);

            button.setMaximumSize(new Dimension(220, 45));
            button.setAlignmentX(Component.CENTER_ALIGNMENT);
            button.setFocusPainted(false);
            button.setForeground(Color.WHITE);
            button.setBackground(new Color(35, 45, 65));
            button.setBorderPainted(false);

            button.addActionListener(e -> showPanel(item));

            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(8));
        }

        add(sidebar, BorderLayout.WEST);
    }

    private void createContent() {

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        contentPanel.add(createDashboard(), "Overview");

        contentPanel.add(new SatellitePanel(), "Satellite Registry");

        contentPanel.add(new OrbitPanel(), "Orbit Management");

        contentPanel.add(new TrackingPanel(), "Live Tracking");

        contentPanel.add(new MissionPanel(), "Mission Control");

        contentPanel.add(
                new MissionAnalyticsPanel(),
                "Analytics"
        );

        add(contentPanel, BorderLayout.CENTER);
    }

    private void showPanel(String name) {
        cardLayout.show(contentPanel, name);
    }

    private JPanel createDashboard() {

        DashboardService service = new DashboardService();

        JPanel panel = new JPanel(new BorderLayout(20, 20));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel heading = new JLabel("Satellite Operations Overview");
        heading.setFont(new Font("Arial", Font.BOLD, 27));

        panel.add(heading, BorderLayout.NORTH);

        JPanel statistics = new JPanel(new GridLayout(1, 4, 15, 15));

        statistics.add(createCard(
                "TOTAL SATELLITES",
                String.valueOf(service.getTotalSatellites())
        ));

        statistics.add(createCard(
                "ACTIVE SATELLITES",
                String.valueOf(service.getActiveSatellites())
        ));

        statistics.add(createCard(
                "TOTAL MISSIONS",
                String.valueOf(service.getTotalMissions())
        ));

        statistics.add(createCard(
                "ORBITAL RECORDS",
                String.valueOf(service.getTotalOrbits())
        ));

        panel.add(statistics, BorderLayout.CENTER);

        JLabel footer = new JLabel(
                "ORBIT CONTROL SYSTEM | SPACE OPERATIONS MANAGEMENT"
        );

        panel.add(footer, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createCard(String title, String value) {

        JPanel card = new JPanel(new BorderLayout(10, 15));

        card.setBackground(new Color(35, 45, 65));

        card.setBorder(
                BorderFactory.createEmptyBorder(20, 15, 20, 15)
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setForeground(Color.LIGHT_GRAY);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 12));

        JLabel valueLabel = new JLabel(value);
        valueLabel.setForeground(Color.WHITE);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 32));

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private JPanel createPlaceholder(String title) {

        JPanel panel = new JPanel(new GridBagLayout());

        JLabel label = new JLabel(title + " Module");
        label.setFont(new Font("Arial", Font.BOLD, 26));

        panel.add(label);

        return panel;
    }

    public static void main(String[] args) {

        FlatDarkLaf.setup();

        SwingUtilities.invokeLater(() -> {
            new DashboardFrame().setVisible(true);
        });
    }
}