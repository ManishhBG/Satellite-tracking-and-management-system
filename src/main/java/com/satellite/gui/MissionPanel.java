package com.satellite.gui;

import com.satellite.model.Mission;
import com.satellite.model.Satellite;
import com.satellite.service.MissionService;
import com.satellite.service.SatelliteService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class MissionPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;

    private JTextField searchField;
    private JComboBox<String> satelliteFilter;

    private JComboBox<Satellite> satelliteDropdown;

    private MissionService service;
    private SatelliteService satelliteService;

    private List<Satellite> satellites = new ArrayList<>();

    public MissionPanel() {

        service = new MissionService();
        satelliteService = new SatelliteService();

        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(60, 63, 65));

        setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        createHeader();
        createTable();
        createButtons();

        loadSatellites();
        loadMissions();
    }

    // HEADER

    private void createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("Mission Control");

        title.setFont(new Font("Arial", Font.BOLD, 28));

        JPanel searchPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        searchPanel.setOpaque(false);

        satelliteFilter = new JComboBox<>();

        satelliteFilter.addItem("All Satellites");

        searchField = new JTextField(18);

        searchPanel.add(new JLabel("Satellite:"));
        searchPanel.add(satelliteFilter);

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);

        header.add(title, BorderLayout.WEST);
        header.add(searchPanel, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);

        searchField.getDocument().addDocumentListener(
                new DocumentListener() {

                    public void insertUpdate(DocumentEvent e) {
                        filterTable();
                    }

                    public void removeUpdate(DocumentEvent e) {
                        filterTable();
                    }

                    public void changedUpdate(DocumentEvent e) {
                        filterTable();
                    }
                }
        );

        satelliteFilter.addActionListener(
                e -> filterTable()
        );
    }

    // TABLE

    private void createTable() {

        String[] columns = {
                "Mission ID",
                "Mission Name",
                "Mission Type",
                "Start Date",
                "End Date",
                "Mission Status",
                "Satellite Name"
        };

        model = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setRowHeight(38);

        table.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        table.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        table.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);
    }

    // BUTTONS

    private void createButtons() {

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttons.setOpaque(false);

        JButton addButton = new JButton("+ Add Mission");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton refreshButton = new JButton("Refresh");

        addButton.addActionListener(e -> addMission());

        updateButton.addActionListener(e -> updateMission());

        deleteButton.addActionListener(e -> deleteMission());

        refreshButton.addActionListener(e -> {
            loadSatellites();
            loadMissions();
        });

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(refreshButton);

        add(buttons, BorderLayout.SOUTH);
    }

    // LOAD SATELLITES

    private void loadSatellites() {

        try {

            satellites = satelliteService.getAllSatellites();

            satelliteFilter.removeAllItems();
            satelliteFilter.addItem("All Satellites");

            for (Satellite satellite : satellites) {

                satelliteFilter.addItem(
                        satellite.getSatelliteName()
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load satellites: " + e.getMessage()
            );
        }
    }

    // LOAD MISSIONS

    private void loadMissions() {

        try {

            model.setRowCount(0);

            List<Mission> missions = service.getAllMissions();

            for (Mission m : missions) {

                model.addRow(new Object[]{

                        m.getMissionId(),

                        m.getMissionName(),

                        m.getMissionType(),

                        m.getStartDate(),

                        m.getEndDate(),

                        m.getMissionStatus(),

                        m.getSatelliteName() == null
                                ? "Unassigned"
                                : m.getSatelliteName()
                });
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to load missions: " + e.getMessage()
            );
        }
    }

    // SEARCH AND FILTER

    private void filterTable() {

        TableRowSorter<DefaultTableModel> sorter =
                new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        List<RowFilter<Object, Object>> filters =
                new ArrayList<>();

        String text = searchField.getText().trim();

        if (!text.isEmpty()) {

            filters.add(
                    RowFilter.regexFilter(
                            "(?i)" + Pattern.quote(text)
                    )
            );
        }

        String selected =
                (String) satelliteFilter.getSelectedItem();

        if (selected != null &&
                !selected.equals("All Satellites")) {

            filters.add(
                    RowFilter.regexFilter(
                            "^" + Pattern.quote(selected) + "$",
                            6
                    )
            );
        }

        sorter.setRowFilter(
                filters.isEmpty()
                        ? null
                        : RowFilter.andFilter(filters)
        );
    }

    // SATELLITE DROPDOWN

    private JComboBox<Satellite> createSatelliteDropdown(
            String currentName) {

        JComboBox<Satellite> dropdown = new JComboBox<>();

        dropdown.setRenderer(new DefaultListCellRenderer() {

            @Override
            public Component getListCellRendererComponent(
                    JList<?> list,
                    Object value,
                    int index,
                    boolean isSelected,
                    boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index,
                        isSelected, cellHasFocus
                );

                if (value instanceof Satellite) {

                    setText(
                            ((Satellite) value).getSatelliteName()
                    );
                }

                return this;
            }
        });

        dropdown.addItem(null);

        for (Satellite satellite : satellites) {

            dropdown.addItem(satellite);

            if (currentName != null &&
                    currentName.equals(
                            satellite.getSatelliteName())) {

                dropdown.setSelectedItem(satellite);
            }
        }

        return dropdown;
    }

    // ADD MISSION

    private void addMission() {

        JTextField name = new JTextField(20);
        JTextField type = new JTextField(20);

        JTextField start = new JTextField(20);
        JTextField end = new JTextField(20);

        JComboBox<String> status = new JComboBox<>(
                new String[]{
                        "Active",
                        "Planned",
                        "Completed",
                        "Cancelled"
                }
        );

        satelliteDropdown = createSatelliteDropdown(null);

        Object[] fields = {

                "Mission Name:", name,

                "Mission Type:", type,

                "Start Date (yyyy-mm-dd):", start,

                "End Date (yyyy-mm-dd):", end,

                "Mission Status:", status,

                "Assign Satellite:", satelliteDropdown
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Add New Mission",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            if (name.getText().trim().isEmpty()
                    || type.getText().trim().isEmpty()
                    || start.getText().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Please fill all required fields."
                );
            }

            Date startDate = Date.valueOf(
                    start.getText().trim()
            );

            Date endDate = end.getText().trim().isEmpty()
                    ? null
                    : Date.valueOf(end.getText().trim());

            validateDates(startDate, endDate);

            Satellite selected =
                    (Satellite) satelliteDropdown.getSelectedItem();

            Integer satelliteId = selected == null
                    ? null
                    : selected.getSatelliteId();

            Mission mission = new Mission(
                    0,
                    satelliteId,
                    name.getText().trim(),
                    type.getText().trim(),
                    startDate,
                    endDate,
                    status.getSelectedItem().toString()
            );

            service.addMission(mission);

            loadMissions();

            JOptionPane.showMessageDialog(
                    this,
                    "Mission added successfully!"
            );

        } catch (IllegalArgumentException | SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    // UPDATE MISSION

    private void updateMission() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a mission first."
            );

            return;
        }

        int modelRow = table.convertRowIndexToModel(row);

        int id = (int) model.getValueAt(modelRow, 0);

        JTextField name = new JTextField(
                model.getValueAt(modelRow, 1).toString()
        );

        JTextField type = new JTextField(
                model.getValueAt(modelRow, 2).toString()
        );

        JTextField start = new JTextField(
                model.getValueAt(modelRow, 3).toString()
        );

        Object endValue = model.getValueAt(modelRow, 4);

        JTextField end = new JTextField(
                endValue == null ? "" : endValue.toString()
        );

        JComboBox<String> status = new JComboBox<>(
                new String[]{
                        "Active",
                        "Planned",
                        "Completed",
                        "Cancelled"
                }
        );

        status.setSelectedItem(
                model.getValueAt(modelRow, 5).toString()
        );

        String currentSatellite =
                model.getValueAt(modelRow, 6).toString();

        satelliteDropdown = createSatelliteDropdown(
                currentSatellite.equals("Unassigned")
                        ? null
                        : currentSatellite
        );

        Object[] fields = {

                "Mission Name:", name,

                "Mission Type:", type,

                "Start Date:", start,

                "End Date:", end,

                "Mission Status:", status,

                "Assign Satellite:", satelliteDropdown
        };

        int result = JOptionPane.showConfirmDialog(
                this,
                fields,
                "Update Mission",
                JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        try {

            if (name.getText().trim().isEmpty()
                    || type.getText().trim().isEmpty()
                    || start.getText().trim().isEmpty()) {

                throw new IllegalArgumentException(
                        "Required fields cannot be empty."
                );
            }

            Date startDate = Date.valueOf(
                    start.getText().trim()
            );

            Date endDate = end.getText().trim().isEmpty()
                    ? null
                    : Date.valueOf(end.getText().trim());

            validateDates(startDate, endDate);

            Satellite selected =
                    (Satellite) satelliteDropdown.getSelectedItem();

            Integer satelliteId = selected == null
                    ? null
                    : selected.getSatelliteId();

            Mission mission = new Mission(
                    id,
                    satelliteId,
                    name.getText().trim(),
                    type.getText().trim(),
                    startDate,
                    endDate,
                    status.getSelectedItem().toString()
            );

            service.updateMission(mission);

            loadMissions();

            JOptionPane.showMessageDialog(
                    this,
                    "Mission updated successfully!"
            );

        } catch (IllegalArgumentException | SQLException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + e.getMessage()
            );
        }
    }

    // DELETE MISSION

    private void deleteMission() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a mission first."
            );

            return;
        }

        int modelRow = table.convertRowIndexToModel(row);

        int id = (int) model.getValueAt(modelRow, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this mission?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            try {

                service.deleteMission(id);

                loadMissions();

                JOptionPane.showMessageDialog(
                        this,
                        "Mission deleted successfully!"
                );

            } catch (SQLException e) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error: " + e.getMessage()
                );
            }
        }
    }

    // DATE VALIDATION

    private void validateDates(Date start, Date end) {

        if (end != null && end.before(start)) {

            throw new IllegalArgumentException(
                    "End date cannot be before start date."
            );
        }
    }
}