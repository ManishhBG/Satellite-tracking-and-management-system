package com.satellite.gui;

import com.satellite.model.Orbit;
import com.satellite.service.OrbitService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.List;

public class OrbitPanel extends JPanel {

    private JTable orbitTable;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    private final OrbitService orbitService = new OrbitService();

    public OrbitPanel() {

        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        createHeader();
        createTable();
        createButtons();

        loadOrbitData();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Orbit Management");

        title.setFont(new Font("Arial", Font.BOLD, 26));

        JTextField searchField = new JTextField(20);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        header.add(title, BorderLayout.WEST);
        header.add(searchPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    private void filter() {

                        String text = searchField.getText();

                        if (text.isBlank()) {
                            sorter.setRowFilter(null);
                        } else {
                            sorter.setRowFilter(
                                    RowFilter.regexFilter(
                                            "(?i)" + java.util.regex.Pattern.quote(text)
                                    )
                            );
                        }
                    }

                    public void insertUpdate(javax.swing.event.DocumentEvent e) {
                        filter();
                    }

                    public void removeUpdate(javax.swing.event.DocumentEvent e) {
                        filter();
                    }

                    public void changedUpdate(javax.swing.event.DocumentEvent e) {
                        filter();
                    }
                }
        );
    }

    private void createTable() {

        String[] columns = {
                "Orbit ID",
                "Satellite ID",
                "Orbit Type",
                "Altitude (km)",
                "Inclination",
                "Period (min)",
                "Eccentricity"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        orbitTable = new JTable(tableModel);

        orbitTable.setRowHeight(35);

        orbitTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        sorter = new TableRowSorter<>(tableModel);

        orbitTable.setRowSorter(sorter);

        add(new JScrollPane(orbitTable), BorderLayout.CENTER);
    }

    private void createButtons() {

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton addButton = new JButton("+ Add Orbit");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addOrbit());
        updateButton.addActionListener(e -> updateOrbit());
        deleteButton.addActionListener(e -> deleteOrbit());
        refreshButton.addActionListener(e -> loadOrbitData());
    }

    public void loadOrbitData() {

        tableModel.setRowCount(0);

        List<Orbit> orbits = orbitService.getAllOrbits();

        for (Orbit orbit : orbits) {

            tableModel.addRow(new Object[]{

                    orbit.getOrbitId(),
                    orbit.getSatelliteId(),
                    orbit.getOrbitType(),
                    orbit.getAltitude(),
                    orbit.getInclination(),
                    orbit.getOrbitalPeriod(),
                    orbit.getEccentricity()

            });
        }
    }

    private void addOrbit() {

        JTextField satelliteIdField = new JTextField();
        JTextField altitudeField = new JTextField();
        JTextField inclinationField = new JTextField();
        JTextField periodField = new JTextField();
        JTextField eccentricityField = new JTextField();

        JComboBox<String> typeBox = new JComboBox<>(
                new String[]{"LEO", "MEO", "GEO", "HEO", "SSO"}
        );

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

        form.add(new JLabel("Satellite ID:"));
        form.add(satelliteIdField);

        form.add(new JLabel("Orbit Type:"));
        form.add(typeBox);

        form.add(new JLabel("Altitude (km):"));
        form.add(altitudeField);

        form.add(new JLabel("Inclination:"));
        form.add(inclinationField);

        form.add(new JLabel("Orbital Period (minutes):"));
        form.add(periodField);

        form.add(new JLabel("Eccentricity:"));
        form.add(eccentricityField);

        int result = JOptionPane.showConfirmDialog(
                this, form, "Add New Orbit",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            int satelliteId = Integer.parseInt(satelliteIdField.getText().trim());

            double altitude = Double.parseDouble(altitudeField.getText().trim());
            double inclination = Double.parseDouble(inclinationField.getText().trim());
            double period = Double.parseDouble(periodField.getText().trim());
            double eccentricity = Double.parseDouble(eccentricityField.getText().trim());

            if (altitude <= 0 || period <= 0 ||
                    inclination < 0 || inclination > 180 ||
                    eccentricity < 0 || eccentricity >= 1) {
                throw new IllegalArgumentException("Enter valid orbital values.");
            }

            Orbit orbit = new Orbit(
                    0, satelliteId,
                    (String) typeBox.getSelectedItem(),
                    altitude, inclination, period, eccentricity
            );

            boolean success = orbitService.addOrbit(orbit);

            if (success) {
                JOptionPane.showMessageDialog(this, "Orbit added successfully!");
                loadOrbitData();
            } else {
                JOptionPane.showMessageDialog(this, "Unable to add orbit.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric values.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void updateOrbit() {

        int selectedRow = orbitTable.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Select an orbit first.");
            return;
        }

        int row = orbitTable.convertRowIndexToModel(selectedRow);

        int orbitId = (int) tableModel.getValueAt(row, 0);

        int satelliteId = (int) tableModel.getValueAt(row, 1);

        JTextField satelliteField = new JTextField(String.valueOf(satelliteId));
        JTextField altitudeField = new JTextField(
                String.valueOf(tableModel.getValueAt(row, 3)));
        JTextField inclinationField = new JTextField(
                String.valueOf(tableModel.getValueAt(row, 4)));
        JTextField periodField = new JTextField(
                String.valueOf(tableModel.getValueAt(row, 5)));
        JTextField eccentricityField = new JTextField(
                String.valueOf(tableModel.getValueAt(row, 6)));

        JComboBox<String> typeBox = new JComboBox<>(
                new String[]{"LEO", "MEO", "GEO", "HEO", "SSO"}
        );

        typeBox.setSelectedItem(tableModel.getValueAt(row, 2));

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

        form.add(new JLabel("Satellite ID:"));
        form.add(satelliteField);

        form.add(new JLabel("Orbit Type:"));
        form.add(typeBox);

        form.add(new JLabel("Altitude (km):"));
        form.add(altitudeField);

        form.add(new JLabel("Inclination:"));
        form.add(inclinationField);

        form.add(new JLabel("Orbital Period:"));
        form.add(periodField);

        form.add(new JLabel("Eccentricity:"));
        form.add(eccentricityField);

        int result = JOptionPane.showConfirmDialog(
                this, form, "Update Orbit",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            Orbit orbit = new Orbit(
                    orbitId,
                    Integer.parseInt(satelliteField.getText().trim()),
                    (String) typeBox.getSelectedItem(),
                    Double.parseDouble(altitudeField.getText().trim()),
                    Double.parseDouble(inclinationField.getText().trim()),
                    Double.parseDouble(periodField.getText().trim()),
                    Double.parseDouble(eccentricityField.getText().trim())
            );

            if (orbit.getAltitude() <= 0 ||
                    orbit.getInclination() < 0 ||
                    orbit.getInclination() > 180 ||
                    orbit.getOrbitalPeriod() <= 0 ||
                    orbit.getEccentricity() < 0 ||
                    orbit.getEccentricity() >= 1) {

                throw new IllegalArgumentException("Invalid orbital values.");
            }

            boolean success = orbitService.updateOrbit(orbit);

            if (success) {
                JOptionPane.showMessageDialog(this, "Orbit updated successfully!");
                loadOrbitData();
            } else {
                JOptionPane.showMessageDialog(this, "Unable to update orbit.");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid numeric values.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void deleteOrbit() {

        int row = orbitTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select an orbit first.");
            return;
        }

        int modelRow = orbitTable.convertRowIndexToModel(row);

        int orbitId = (int) tableModel.getValueAt(modelRow, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Delete this orbit?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            boolean success = orbitService.deleteOrbit(orbitId);

            if (success) {
                JOptionPane.showMessageDialog(this, "Orbit deleted successfully!");
                loadOrbitData();
            } else {
                JOptionPane.showMessageDialog(this, "Unable to delete orbit.");
            }
        }
    }
}