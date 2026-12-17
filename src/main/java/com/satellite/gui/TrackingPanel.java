package com.satellite.gui;

import com.satellite.model.SatellitePosition;
import com.satellite.service.TrackingSimulationService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TrackingPanel extends JPanel {

    private JTable trackingTable;
    private DefaultTableModel tableModel;

    private JLabel totalLabel;
    private JLabel activeLabel;
    private JLabel altitudeLabel;
    private JLabel velocityLabel;
    private JLabel timeLabel;

    private Timer trackingTimer;

    private final TrackingSimulationService trackingService =
            new TrackingSimulationService();

    private OrbitVisualization visualization;

    private Color background = new Color(60, 63, 65);
    private Color cardColor = new Color(35, 45, 65);
    private Color textColor = new Color(225, 225, 225);

    public TrackingPanel() {

        setLayout(new BorderLayout(15, 15));
        setBackground(background);

        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        createHeader();
        createStatistics();
        createMainContent();
        createTable();

        updateTrackingData();

        trackingTimer = new Timer(1000, e -> updateTrackingData());
        trackingTimer.start();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(background);

        JLabel title = new JLabel("Live Satellite Tracking");

        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(textColor);

        timeLabel = new JLabel("TRACKING ACTIVE");

        timeLabel.setForeground(new Color(100, 220, 140));
        timeLabel.setFont(new Font("Arial", Font.BOLD, 13));

        header.add(title, BorderLayout.WEST);
        header.add(timeLabel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    private void createStatistics() {

        JPanel stats = new JPanel(new GridLayout(1, 4, 15, 15));

        stats.setBackground(background);

        totalLabel = new JLabel("0");
        activeLabel = new JLabel("0");
        altitudeLabel = new JLabel("0 km");
        velocityLabel = new JLabel("0 km/h");

        stats.add(createCard("TOTAL SATELLITES", totalLabel));
        stats.add(createCard("ACTIVE SATELLITES", activeLabel));
        stats.add(createCard("AVERAGE ALTITUDE", altitudeLabel));
        stats.add(createCard("AVERAGE VELOCITY", velocityLabel));

        JPanel container = new JPanel(new BorderLayout());

        container.setBackground(background);
        container.add(stats, BorderLayout.CENTER);

        add(container, BorderLayout.BEFORE_FIRST_LINE);
    }

    private JPanel createCard(String title, JLabel value) {

        JPanel card = new JPanel(new BorderLayout(10, 20));

        card.setBackground(cardColor);

        card.setBorder(
                BorderFactory.createEmptyBorder(18, 18, 18, 18)
        );

        JLabel heading = new JLabel(title);

        heading.setForeground(new Color(190, 200, 215));
        heading.setFont(new Font("Arial", Font.BOLD, 12));

        value.setForeground(Color.WHITE);
        value.setFont(new Font("Arial", Font.BOLD, 25));

        card.add(heading, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    private void createMainContent() {

        JPanel content = new JPanel(new BorderLayout(15, 15));

        content.setBackground(background);

        visualization = new OrbitVisualization();

        visualization.setPreferredSize(new Dimension(400, 250));

        visualization.setBorder(
                BorderFactory.createTitledBorder(
                        BorderFactory.createLineBorder(
                                new Color(100, 110, 125)
                        ),
                        "ORBITAL VISUALIZATION"
                )
        );

        content.add(visualization, BorderLayout.NORTH);

        add(content, BorderLayout.CENTER);
    }

    private void createTable() {

        String[] columns = {
                "Satellite ID",
                "Satellite Name",
                "Latitude",
                "Longitude",
                "Altitude (km)",
                "Velocity (km/h)",
                "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        trackingTable = new JTable(tableModel);

        trackingTable.setRowHeight(30);

        trackingTable.setBackground(cardColor);
        trackingTable.setForeground(textColor);

        trackingTable.setGridColor(new Color(85, 90, 100));

        trackingTable.getTableHeader().setBackground(
                new Color(45, 55, 75)
        );

        trackingTable.getTableHeader().setForeground(Color.WHITE);

        trackingTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scrollPane = new JScrollPane(trackingTable);

        scrollPane.setPreferredSize(new Dimension(700, 230));

        JPanel bottom = new JPanel(new BorderLayout(10, 10));

        bottom.setBackground(background);

        JLabel tableTitle = new JLabel("SATELLITE TELEMETRY");

        tableTitle.setForeground(textColor);

        tableTitle.setFont(new Font("Arial", Font.BOLD, 15));

        JButton refreshButton = new JButton("Refresh");
        JButton pauseButton = new JButton("Pause Tracking");

        refreshButton.addActionListener(e -> updateTrackingData());

        pauseButton.addActionListener(e -> {

            if (trackingTimer.isRunning()) {

                trackingTimer.stop();
                pauseButton.setText("Resume Tracking");
                timeLabel.setText("TRACKING PAUSED");

            } else {

                trackingTimer.start();
                pauseButton.setText("Pause Tracking");
                timeLabel.setText("TRACKING ACTIVE");
            }
        });

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        buttons.setBackground(background);

        buttons.add(refreshButton);
        buttons.add(pauseButton);

        bottom.add(tableTitle, BorderLayout.WEST);
        bottom.add(scrollPane, BorderLayout.CENTER);
        bottom.add(buttons, BorderLayout.SOUTH);

        add(bottom, BorderLayout.SOUTH);
    }

    private void updateTrackingData() {

        List<SatellitePosition> positions =
                trackingService.getSatellitePositions();

        tableModel.setRowCount(0);

        double totalAltitude = 0;
        double totalVelocity = 0;

        for (SatellitePosition position : positions) {

            tableModel.addRow(new Object[]{

                    position.getSatelliteId(),
                    position.getSatelliteName(),

                    String.format("%.4f", position.getLatitude()),

                    String.format("%.4f", position.getLongitude()),

                    String.format("%.2f", position.getAltitude()),

                    String.format("%.2f", position.getVelocity()),

                    position.getStatus()

            });

            totalAltitude += position.getAltitude();
            totalVelocity += position.getVelocity();
        }

        int count = positions.size();

        totalLabel.setText(String.valueOf(count));

        activeLabel.setText(String.valueOf(count));

        if (count > 0) {

            altitudeLabel.setText(
                    String.format("%.0f km", totalAltitude / count)
            );

            velocityLabel.setText(
                    String.format("%.0f km/h", totalVelocity / count)
            );
        }

        visualization.repaint();
    }

    private class OrbitVisualization extends JPanel {

        public OrbitVisualization() {

            setBackground(new Color(40, 44, 50));
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            int centerX = getWidth() / 2;
            int centerY = getHeight() / 2;

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(new Color(70, 100, 145));

            g2.fillOval(
                    centerX - 55,
                    centerY - 55,
                    110,
                    110
            );

            g2.setColor(new Color(130, 170, 210));

            g2.drawOval(
                    centerX - 55,
                    centerY - 55,
                    110,
                    110
            );

            g2.setColor(Color.WHITE);

            g2.drawString("EARTH", centerX - 20, centerY + 5);

            int[] radii = {90, 125, 160};

            for (int radius : radii) {

                g2.setColor(new Color(110, 120, 135));

                g2.drawOval(
                        centerX - radius,
                        centerY - radius / 2,
                        radius * 2,
                        radius
                );
            }

            List<SatellitePosition> positions =
                    trackingService.getSatellitePositions();

            for (int i = 0; i < positions.size(); i++) {

                int radius = radii[i % radii.length];

                double angle = i * Math.PI / 4;

                int x = centerX +
                        (int) (radius * Math.cos(angle));

                int y = centerY +
                        (int) (radius * 0.5 * Math.sin(angle));

                g2.setColor(new Color(100, 230, 150));

                g2.fillOval(x - 5, y - 5, 10, 10);
            }

            g2.dispose();
        }
    }
}