package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import dao.DisasterDAO;
import model.Disaster;

public class DisasterFrame extends JFrame {

    private JTextField idField;
    private JTextField nameField;
    private JTextField typeField;
    private JTextField locationField;
    private JTextField startDateField;
    private JTextField endDateField;
    private JTextField severityField;
    private JTextField statusField;
    private JTextArea descriptionArea;

    private JTable disasterTable;
    private DefaultTableModel tableModel;

    private DisasterDAO disasterDAO;

    public DisasterFrame() {

        disasterDAO = new DisasterDAO();

        setTitle("Disaster Management");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        loadDisasters();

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
                "DISASTER MANAGEMENT",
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
                new GridLayout(5, 4, 10, 10)
        );

        idField = new JTextField();
        nameField = new JTextField();
        typeField = new JTextField();
        locationField = new JTextField();
        startDateField = new JTextField();
        endDateField = new JTextField();
        severityField = new JTextField();
        statusField = new JTextField();

        formPanel.add(new JLabel("Disaster ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Disaster Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Disaster Type:"));
        formPanel.add(typeField);

        formPanel.add(new JLabel("Location:"));
        formPanel.add(locationField);

        formPanel.add(new JLabel("Start Date:"));
        formPanel.add(startDateField);

        formPanel.add(new JLabel("End Date:"));
        formPanel.add(endDateField);

        formPanel.add(new JLabel("Severity:"));
        formPanel.add(severityField);

        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusField);

        formPanel.add(new JLabel("Date Format:"));
        formPanel.add(new JLabel("YYYY-MM-DD"));

        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        // =========================
        // DESCRIPTION
        // =========================

        JPanel descriptionPanel = new JPanel(
                new BorderLayout(5, 5)
        );

        descriptionPanel.add(
                new JLabel("Description:"),
                BorderLayout.NORTH
        );

        descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        descriptionPanel.add(
                new JScrollPane(descriptionArea),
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

        JPanel bottomPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        bottomPanel.add(
                descriptionPanel,
                BorderLayout.CENTER
        );

        bottomPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        mainPanel.add(
                bottomPanel,
                BorderLayout.SOUTH
        );

        // =========================
        // TABLE
        // =========================

        String[] columns = {
                "ID",
                "Name",
                "Type",
                "Location",
                "Start Date",
                "End Date",
                "Severity",
                "Status",
                "Description"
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

        disasterTable = new JTable(tableModel);

        disasterTable.setRowHeight(25);

        JScrollPane tableScrollPane =
                new JScrollPane(disasterTable);

        mainPanel.add(
                tableScrollPane,
                BorderLayout.EAST
        );

        // =========================
        // BUTTON ACTIONS
        // =========================

        addButton.addActionListener(e -> addDisaster());

        updateButton.addActionListener(e -> updateDisaster());

        deleteButton.addActionListener(e -> deleteDisaster());

        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> loadDisasters());

        // =========================
        // TABLE ROW SELECTION
        // =========================

        disasterTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int row =
                                disasterTable.getSelectedRow();

                        if (row >= 0) {
                            loadSelectedDisaster(row);
                        }
                    }
                });

        add(mainPanel);
    }

    // =========================
    // LOAD DISASTERS
    // =========================

    private void loadDisasters() {

        tableModel.setRowCount(0);

        List<Disaster> disasters =
                disasterDAO.getAllDisasters();

        for (Disaster disaster : disasters) {

            tableModel.addRow(
                    new Object[] {
                            disaster.getDisasterId(),
                            disaster.getDisasterName(),
                            disaster.getDisasterType(),
                            disaster.getLocation(),
                            disaster.getStartDate(),
                            disaster.getEndDate(),
                            disaster.getSeverity(),
                            disaster.getStatus(),
                            disaster.getDescription()
                    }
            );
        }
    }

    // =========================
    // ADD DISASTER
    // =========================

    private void addDisaster() {

        try {

            Disaster disaster =
                    createDisasterFromFields();

            if (disasterDAO.addDisaster(disaster)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Disaster added successfully!"
                );

                clearFields();
                loadDisasters();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add disaster.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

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
    // UPDATE DISASTER
    // =========================

    private void updateDisaster() {

        try {

            if (idField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a disaster first."
                );

                return;
            }

            Disaster disaster =
                    createDisasterFromFields();

            if (disasterDAO.updateDisaster(disaster)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Disaster updated successfully!"
                );

                clearFields();
                loadDisasters();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update disaster.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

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
    // DELETE DISASTER
    // =========================

    private void deleteDisaster() {

        String id =
                idField.getText().trim();

        if (id.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a disaster first."
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete disaster "
                                + id + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice == JOptionPane.YES_OPTION) {

            if (disasterDAO.deleteDisaster(id)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Disaster deleted successfully!"
                );

                clearFields();
                loadDisasters();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete disaster.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // =========================
    // CREATE DISASTER OBJECT
    // =========================

    private Disaster createDisasterFromFields()
            throws DateTimeParseException {

        Disaster disaster =
                new Disaster();

        disaster.setDisasterId(
                idField.getText().trim()
        );

        disaster.setDisasterName(
                nameField.getText().trim()
        );

        disaster.setDisasterType(
                typeField.getText().trim()
        );

        disaster.setLocation(
                locationField.getText().trim()
        );

        disaster.setStartDate(
                LocalDate.parse(
                        startDateField.getText().trim()
                )
        );

        String endDate =
                endDateField.getText().trim();

        if (endDate.isEmpty()) {

            disaster.setEndDate(null);

        } else {

            disaster.setEndDate(
                    LocalDate.parse(endDate)
            );
        }

        disaster.setSeverity(
                severityField.getText().trim()
        );

        disaster.setStatus(
                statusField.getText().trim()
        );

        disaster.setDescription(
                descriptionArea.getText().trim()
        );

        return disaster;
    }

    // =========================
    // LOAD SELECTED DISASTER
    // =========================

    private void loadSelectedDisaster(
            int row
    ) {

        idField.setText(
                tableModel.getValueAt(
                        row, 0
                ).toString()
        );

        nameField.setText(
                tableModel.getValueAt(
                        row, 1
                ).toString()
        );

        typeField.setText(
                tableModel.getValueAt(
                        row, 2
                ).toString()
        );

        locationField.setText(
                tableModel.getValueAt(
                        row, 3
                ).toString()
        );

        startDateField.setText(
                tableModel.getValueAt(
                        row, 4
                ).toString()
        );

        Object endDate =
                tableModel.getValueAt(
                        row, 5
                );

        endDateField.setText(
                endDate == null
                        ? ""
                        : endDate.toString()
        );

        severityField.setText(
                tableModel.getValueAt(
                        row, 6
                ).toString()
        );

        statusField.setText(
                tableModel.getValueAt(
                        row, 7
                ).toString()
        );

        Object description =
                tableModel.getValueAt(
                        row, 8
                );

        descriptionArea.setText(
                description == null
                        ? ""
                        : description.toString()
        );
    }

    // =========================
    // CLEAR FIELDS
    // =========================

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        typeField.setText("");
        locationField.setText("");
        startDateField.setText("");
        endDateField.setText("");
        severityField.setText("");
        statusField.setText("");
        descriptionArea.setText("");

        disasterTable.clearSelection();
    }
}