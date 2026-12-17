package com.satellite.gui;

import com.satellite.model.Satellite;
import com.satellite.service.SatelliteService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class SatellitePanel extends JPanel {

    private JTable satelliteTable;
    private DefaultTableModel tableModel;

    private TableRowSorter<DefaultTableModel> sorter;

    private final SatelliteService satelliteService =
            new SatelliteService();

    public SatellitePanel() {

        setLayout(new BorderLayout(15, 15));

        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        createHeader();
        createTable();
        createButtons();

        loadSatelliteData();
    }

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Satellite Registry");

        title.setFont(new Font("Arial", Font.BOLD, 26));

        JTextField searchField = new JTextField(20);

        JPanel searchPanel = new JPanel();

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        header.add(title, BorderLayout.WEST);
        header.add(searchPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        searchField.getDocument().addDocumentListener(
                new javax.swing.event.DocumentListener() {

                    private void filter() {

                        String text = searchField.getText();

                        sorter.setRowFilter(
                                text.isBlank()
                                        ? null
                                        : RowFilter.regexFilter(
                                        "(?i)" +
                                                java.util.regex.Pattern.quote(text)
                                )
                        );
                    }

                    public void insertUpdate(
                            javax.swing.event.DocumentEvent e) {
                        filter();
                    }

                    public void removeUpdate(
                            javax.swing.event.DocumentEvent e) {
                        filter();
                    }

                    public void changedUpdate(
                            javax.swing.event.DocumentEvent e) {
                        filter();
                    }
                }
        );
    }

    private void createTable() {

        String[] columns = {
                "ID",
                "Satellite Code",
                "Satellite Name",
                "Type",
                "Organization ID",
                "Launch Date",
                "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        satelliteTable = new JTable(tableModel);

        satelliteTable.setRowHeight(35);

        satelliteTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        sorter = new TableRowSorter<>(tableModel);

        satelliteTable.setRowSorter(sorter);

        add(new JScrollPane(satelliteTable), BorderLayout.CENTER);
    }

    private void createButtons() {

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton addButton = new JButton(" + Add Satellite ");

        JButton updateButton = new JButton(" Update ");

        JButton deleteButton = new JButton(" Delete ");

        JButton refreshButton = new JButton(" Refresh ");

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addSatellite());

        updateButton.addActionListener(e -> updateSatellite());

        deleteButton.addActionListener(e -> deleteSatellite());

        refreshButton.addActionListener(e -> loadSatelliteData());
    }

    private void addSatellite() {

        satelliteForm(-1);
    }

    private void updateSatellite() {

        int row = satelliteTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a satellite first."
            );

            return;
        }

        int modelRow = satelliteTable.convertRowIndexToModel(row);

        int id = (int) tableModel.getValueAt(modelRow, 0);

        satelliteForm(id);
    }

    private void satelliteForm(int id) {

        JTextField codeField = new JTextField();

        JTextField nameField = new JTextField();

        JTextField organizationField = new JTextField();

        JTextField dateField = new JTextField();

        JComboBox<String> typeBox = new JComboBox<>(
                new String[]{
                        "Weather",
                        "Communication",
                        "Earth Observation"
                }
        );

        JComboBox<String> statusBox = new JComboBox<>(
                new String[]{
                        "Active",
                        "Inactive",
                        "Decommissioned"
                }
        );

        if (id != -1) {

            int row = satelliteTable.getSelectedRow();

            int modelRow =
                    satelliteTable.convertRowIndexToModel(row);

            codeField.setText(
                    String.valueOf(tableModel.getValueAt(modelRow, 1))
            );

            nameField.setText(
                    String.valueOf(tableModel.getValueAt(modelRow, 2))
            );

            typeBox.setSelectedItem(
                    tableModel.getValueAt(modelRow, 3)
            );

            organizationField.setText(
                    String.valueOf(tableModel.getValueAt(modelRow, 4))
            );

            Object date = tableModel.getValueAt(modelRow, 5);

            dateField.setText(date == null ? "" : date.toString());

            statusBox.setSelectedItem(
                    tableModel.getValueAt(modelRow, 6)
            );
        }

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

        form.add(new JLabel("Satellite Code:"));
        form.add(codeField);

        form.add(new JLabel("Satellite Name:"));
        form.add(nameField);

        form.add(new JLabel("Organization ID:"));
        form.add(organizationField);

        form.add(new JLabel("Launch Date (YYYY-MM-DD):"));
        form.add(dateField);

        form.add(new JLabel("Satellite Type:"));
        form.add(typeBox);

        form.add(new JLabel("Operational Status:"));
        form.add(statusBox);

        int result = JOptionPane.showConfirmDialog(
                this,
                form,
                id == -1 ? "Add Satellite" : "Update Satellite",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            String code = codeField.getText().trim();

            String name = nameField.getText().trim();

            if (code.isEmpty() || name.isEmpty()
                    || organizationField.getText().isBlank()) {

                throw new IllegalArgumentException(
                        "Code, name and organization ID are required."
                );
            }

            int organizationId =
                    Integer.parseInt(organizationField.getText().trim());

            String dateText = dateField.getText().trim();

            LocalDate launchDate = dateText.isEmpty()
                    ? null
                    : LocalDate.parse(dateText);

            String type = (String) typeBox.getSelectedItem();

            String status = (String) statusBox.getSelectedItem();

            boolean success;

            if (id == -1) {

                success = satelliteService.addSatellite(
                        code, name, organizationId,
                        launchDate, status, type
                );

            } else {

                success = satelliteService.updateSatellite(
                        id, code, name, organizationId,
                        launchDate, status, type
                );
            }

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Satellite saved successfully!"
                );

                loadSatelliteData();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Operation failed. Check the database error."
                );
            }

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid input: " + ex.getMessage()
            );
        }
    }

    private void deleteSatellite() {

        int row = satelliteTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a satellite to delete."
            );

            return;
        }

        int modelRow = satelliteTable.convertRowIndexToModel(row);

        int id = (int) tableModel.getValueAt(modelRow, 0);

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this satellite?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            boolean success = satelliteService.deleteSatellite(id);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Satellite deleted successfully!"
                );

                loadSatelliteData();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Delete failed. The satellite may be referenced by another record."
                );
            }
        }
    }

    public void loadSatelliteData() {

        tableModel.setRowCount(0);

        List<Satellite> satellites =
                satelliteService.getAllSatellites();

        for (Satellite satellite : satellites) {

            tableModel.addRow(new Object[]{

                    satellite.getSatelliteId(),
                    satellite.getSatelliteCode(),
                    satellite.getSatelliteName(),
                    satellite.getSatelliteType(),
                    satellite.getOrganizationId(),
                    satellite.getLaunchDate(),
                    satellite.getOperationalStatus()

            });
        }
    }
}