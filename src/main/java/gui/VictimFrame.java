package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.VictimDAO;
import model.Victim;

public class VictimFrame extends JFrame {

    private JTextField victimIdField;
    private JTextField disasterIdField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField genderField;
    private JTextField phoneField;
    private JTextField addressField;
    private JTextField medicalStatusField;
    private JTextField needsField;

    private JTable victimTable;
    private DefaultTableModel tableModel;

    private VictimDAO victimDAO;

    public VictimFrame() {

        victimDAO = new VictimDAO();

        setTitle("Victim Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        loadVictims();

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
                "VICTIM MANAGEMENT",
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

        victimIdField = new JTextField();
        disasterIdField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        genderField = new JTextField();
        phoneField = new JTextField();
        addressField = new JTextField();
        medicalStatusField = new JTextField();
        needsField = new JTextField();

        formPanel.add(new JLabel("Victim ID:"));
        formPanel.add(victimIdField);

        formPanel.add(new JLabel("Disaster ID:"));
        formPanel.add(disasterIdField);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);

        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        formPanel.add(new JLabel("Medical Status:"));
        formPanel.add(medicalStatusField);

        formPanel.add(new JLabel("Needs:"));
        formPanel.add(needsField);

        mainPanel.add(
                formPanel,
                BorderLayout.NORTH
        );

        // =========================
        // TABLE
        // =========================

        String[] columns = {
                "Victim ID",
                "Disaster ID",
                "Name",
                "Age",
                "Gender",
                "Phone",
                "Address",
                "Medical Status",
                "Needs"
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

        victimTable = new JTable(tableModel);

        victimTable.setRowHeight(25);

        JScrollPane tableScrollPane =
                new JScrollPane(victimTable);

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
                e -> addVictim()
        );

        updateButton.addActionListener(
                e -> updateVictim()
        );

        deleteButton.addActionListener(
                e -> deleteVictim()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        refreshButton.addActionListener(
                e -> loadVictims()
        );

        // =========================
        // TABLE SELECTION
        // =========================

        victimTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int row =
                                victimTable.getSelectedRow();

                        if (row >= 0) {
                            loadSelectedVictim(row);
                        }
                    }
                });

        add(mainPanel);
    }

    // =========================
    // LOAD ALL VICTIMS
    // =========================

    private void loadVictims() {

        tableModel.setRowCount(0);

        List<Victim> victims =
                victimDAO.getAllVictims();

        for (Victim victim : victims) {

            tableModel.addRow(
                    new Object[] {
                            victim.getVictimId(),
                            victim.getDisasterId(),
                            victim.getName(),
                            victim.getAge(),
                            victim.getGender(),
                            victim.getPhone(),
                            victim.getAddress(),
                            victim.getMedicalStatus(),
                            victim.getNeeds()
                    }
            );
        }
    }

    // =========================
    // ADD VICTIM
    // =========================

    private void addVictim() {

        try {

            Victim victim =
                    createVictimFromFields();

            if (victimDAO.addVictim(victim)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Victim added successfully!"
                );

                clearFields();
                loadVictims();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add victim.",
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
    // UPDATE VICTIM
    // =========================

    private void updateVictim() {

        try {

            if (victimIdField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a victim first."
                );

                return;
            }

            Victim victim =
                    createVictimFromFields();

            if (victimDAO.updateVictim(victim)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Victim updated successfully!"
                );

                clearFields();
                loadVictims();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update victim.",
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
    // DELETE VICTIM
    // =========================

    private void deleteVictim() {

        String victimId =
                victimIdField.getText().trim();

        if (victimId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a victim first."
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete victim "
                                + victimId + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice == JOptionPane.YES_OPTION) {

            if (victimDAO.deleteVictim(victimId)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Victim deleted successfully!"
                );

                clearFields();
                loadVictims();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete victim.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // =========================
    // CREATE VICTIM OBJECT
    // =========================

    private Victim createVictimFromFields() {

        Victim victim = new Victim();

        victim.setVictimId(
                victimIdField.getText().trim()
        );

        victim.setDisasterId(
                disasterIdField.getText().trim()
        );

        victim.setName(
                nameField.getText().trim()
        );

        String ageText =
                ageField.getText().trim();

        if (ageText.isEmpty()) {
            victim.setAge(null);
        } else {
            victim.setAge(
                    Integer.parseInt(ageText)
            );
        }

        victim.setGender(
                genderField.getText().trim()
        );

        victim.setPhone(
                phoneField.getText().trim()
        );

        victim.setAddress(
                addressField.getText().trim()
        );

        victim.setMedicalStatus(
                medicalStatusField.getText().trim()
        );

        victim.setNeeds(
                needsField.getText().trim()
        );

        return victim;
    }

    // =========================
    // LOAD SELECTED VICTIM
    // =========================

    private void loadSelectedVictim(int row) {

        victimIdField.setText(
                tableModel.getValueAt(
                        row, 0
                ).toString()
        );

        disasterIdField.setText(
                tableModel.getValueAt(
                        row, 1
                ).toString()
        );

        nameField.setText(
                tableModel.getValueAt(
                        row, 2
                ).toString()
        );

        Object age =
                tableModel.getValueAt(row, 3);

        ageField.setText(
                age == null ? "" : age.toString()
        );

        genderField.setText(
                tableModel.getValueAt(
                        row, 4
                ).toString()
        );

        phoneField.setText(
                tableModel.getValueAt(
                        row, 5
                ).toString()
        );

        addressField.setText(
                tableModel.getValueAt(
                        row, 6
                ).toString()
        );

        medicalStatusField.setText(
                tableModel.getValueAt(
                        row, 7
                ).toString()
        );

        needsField.setText(
                tableModel.getValueAt(
                        row, 8
                ).toString()
        );
    }

    // =========================
    // CLEAR FIELDS
    // =========================

    private void clearFields() {

        victimIdField.setText("");
        disasterIdField.setText("");
        nameField.setText("");
        ageField.setText("");
        genderField.setText("");
        phoneField.setText("");
        addressField.setText("");
        medicalStatusField.setText("");
        needsField.setText("");

        victimTable.clearSelection();
    }
}