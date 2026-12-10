package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.ShelterDAO;
import model.Shelter;

public class ShelterFrame extends JFrame {

    private JTextField shelterIdField;
    private JTextField disasterIdField;
    private JTextField shelterNameField;
    private JTextField locationField;
    private JTextField capacityField;
    private JTextField contactNumberField;
    private JTextField statusField;

    private JTable shelterTable;
    private DefaultTableModel tableModel;

    private ShelterDAO shelterDAO;

    public ShelterFrame() {

        shelterDAO = new ShelterDAO();

        setTitle("Shelter Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        loadShelters();

        setVisible(true);
    }

    private void createGUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // =========================
        // TITLE
        // =========================

        JLabel titleLabel = new JLabel(
                "SHELTER MANAGEMENT",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        // =========================
        // FORM
        // =========================

        JPanel formPanel = new JPanel(
                new GridLayout(4, 4, 10, 10)
        );

        shelterIdField = new JTextField();
        disasterIdField = new JTextField();
        shelterNameField = new JTextField();
        locationField = new JTextField();
        capacityField = new JTextField();
        contactNumberField = new JTextField();
        statusField = new JTextField();

        formPanel.add(new JLabel("Shelter ID:"));
        formPanel.add(shelterIdField);

        formPanel.add(new JLabel("Disaster ID:"));
        formPanel.add(disasterIdField);

        formPanel.add(new JLabel("Shelter Name:"));
        formPanel.add(shelterNameField);

        formPanel.add(new JLabel("Location:"));
        formPanel.add(locationField);

        formPanel.add(new JLabel("Capacity:"));
        formPanel.add(capacityField);

        formPanel.add(new JLabel("Contact Number:"));
        formPanel.add(contactNumberField);

        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusField);

        formPanel.add(
                new JLabel("Capacity must be a number")
        );

        mainPanel.add(
                formPanel,
                BorderLayout.NORTH
        );

        // =========================
        // TABLE
        // =========================

        String[] columns = {
                "Shelter ID",
                "Disaster ID",
                "Shelter Name",
                "Location",
                "Capacity",
                "Contact Number",
                "Status"
        };

        tableModel = new DefaultTableModel(
                columns,
                0
        ) {
            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        shelterTable = new JTable(tableModel);

        shelterTable.setRowHeight(25);

        JScrollPane tableScrollPane =
                new JScrollPane(shelterTable);

        mainPanel.add(
                tableScrollPane,
                BorderLayout.CENTER
        );

        // =========================
        // BUTTONS
        // =========================

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel(
                new FlowLayout()
        );

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(refreshButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // =========================
        // BUTTON ACTIONS
        // =========================

        addButton.addActionListener(
                e -> addShelter()
        );

        updateButton.addActionListener(
                e -> updateShelter()
        );

        deleteButton.addActionListener(
                e -> deleteShelter()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        refreshButton.addActionListener(
                e -> loadShelters()
        );

        // =========================
        // TABLE SELECTION
        // =========================

        shelterTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int row =
                                shelterTable.getSelectedRow();

                        if (row >= 0) {
                            loadSelectedShelter(row);
                        }
                    }
                });

        add(mainPanel);
    }

    // =========================
    // LOAD ALL SHELTERS
    // =========================

    private void loadShelters() {

        tableModel.setRowCount(0);

        List<Shelter> shelters =
                shelterDAO.getAllShelters();

        for (Shelter shelter : shelters) {

            tableModel.addRow(
                    new Object[] {
                            shelter.getShelterId(),
                            shelter.getDisasterId(),
                            shelter.getShelterName(),
                            shelter.getLocation(),
                            shelter.getCapacity(),
                            shelter.getContactNumber(),
                            shelter.getStatus()
                    }
            );
        }
    }

    // =========================
    // ADD SHELTER
    // =========================

    private void addShelter() {

        try {

            Shelter shelter =
                    createShelterFromFields();

            if (shelterDAO.addShelter(shelter)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Shelter added successfully!"
                );

                clearFields();
                loadShelters();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add shelter.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Capacity must be a valid number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please check the entered data.\n"
                            + ex.getMessage(),
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================
    // UPDATE SHELTER
    // =========================

    private void updateShelter() {

        try {

            if (shelterIdField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a shelter first."
                );

                return;
            }

            Shelter shelter =
                    createShelterFromFields();

            if (shelterDAO.updateShelter(shelter)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Shelter updated successfully!"
                );

                clearFields();
                loadShelters();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update shelter.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Capacity must be a valid number.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please check the entered data.\n"
                            + ex.getMessage(),
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // =========================
    // DELETE SHELTER
    // =========================

    private void deleteShelter() {

        String shelterId =
                shelterIdField.getText().trim();

        if (shelterId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a shelter first."
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete shelter "
                                + shelterId + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice == JOptionPane.YES_OPTION) {

            if (shelterDAO.deleteShelter(shelterId)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Shelter deleted successfully!"
                );

                clearFields();
                loadShelters();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete shelter.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // =========================
    // CREATE SHELTER OBJECT
    // =========================

    private Shelter createShelterFromFields() {

        Shelter shelter = new Shelter();

        shelter.setShelterId(
                shelterIdField.getText().trim()
        );

        shelter.setDisasterId(
                disasterIdField.getText().trim()
        );

        shelter.setShelterName(
                shelterNameField.getText().trim()
        );

        shelter.setLocation(
                locationField.getText().trim()
        );

        String capacityText =
                capacityField.getText().trim();

        if (capacityText.isEmpty()) {

            shelter.setCapacity(null);

        } else {

            shelter.setCapacity(
                    Integer.parseInt(capacityText)
            );
        }

        shelter.setContactNumber(
                contactNumberField.getText().trim()
        );

        shelter.setStatus(
                statusField.getText().trim()
        );

        return shelter;
    }

    // =========================
    // LOAD SELECTED SHELTER
    // =========================

    private void loadSelectedShelter(int row) {

        shelterIdField.setText(
                tableModel.getValueAt(
                        row, 0
                ).toString()
        );

        disasterIdField.setText(
                tableModel.getValueAt(
                        row, 1
                ).toString()
        );

        shelterNameField.setText(
                tableModel.getValueAt(
                        row, 2
                ).toString()
        );

        locationField.setText(
                tableModel.getValueAt(
                        row, 3
                ).toString()
        );

        Object capacity =
                tableModel.getValueAt(row, 4);

        capacityField.setText(
                capacity == null
                        ? ""
                        : capacity.toString()
        );

        contactNumberField.setText(
                tableModel.getValueAt(
                        row, 5
                ).toString()
        );

        statusField.setText(
                tableModel.getValueAt(
                        row, 6
                ).toString()
        );
    }

    // =========================
    // CLEAR FIELDS
    // =========================

    private void clearFields() {

        shelterIdField.setText("");
        disasterIdField.setText("");
        shelterNameField.setText("");
        locationField.setText("");
        capacityField.setText("");
        contactNumberField.setText("");
        statusField.setText("");

        shelterTable.clearSelection();
    }
}