package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.VolunteerDAO;
import model.Volunteer;

public class VolunteerFrame extends JFrame {

    private JTextField volunteerIdField;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField skillField;
    private JTextField availabilityField;
    private JTextField statusField;

    private JTable volunteerTable;
    private DefaultTableModel tableModel;

    private VolunteerDAO volunteerDAO;

    public VolunteerFrame() {

        volunteerDAO = new VolunteerDAO();

        setTitle("Volunteer Management");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
        loadVolunteers();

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
                "VOLUNTEER MANAGEMENT",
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

        volunteerIdField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        skillField = new JTextField();
        availabilityField = new JTextField();
        statusField = new JTextField();

        formPanel.add(new JLabel("Volunteer ID:"));
        formPanel.add(volunteerIdField);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Skill:"));
        formPanel.add(skillField);

        formPanel.add(new JLabel("Availability:"));
        formPanel.add(availabilityField);

        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusField);

        mainPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        // =========================
        // TABLE
        // =========================

        String[] columns = {
                "Volunteer ID",
                "Name",
                "Age",
                "Phone",
                "Email",
                "Skill",
                "Availability",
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

        volunteerTable = new JTable(tableModel);

        volunteerTable.setRowHeight(25);

        JScrollPane tableScrollPane =
                new JScrollPane(volunteerTable);

        mainPanel.add(
                tableScrollPane,
                BorderLayout.SOUTH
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
                BorderLayout.PAGE_END
        );

        // =========================
        // BUTTON ACTIONS
        // =========================

        addButton.addActionListener(
                e -> addVolunteer()
        );

        updateButton.addActionListener(
                e -> updateVolunteer()
        );

        deleteButton.addActionListener(
                e -> deleteVolunteer()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        refreshButton.addActionListener(
                e -> loadVolunteers()
        );

        // =========================
        // TABLE SELECTION
        // =========================

        volunteerTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {

                        int row =
                                volunteerTable.getSelectedRow();

                        if (row >= 0) {
                            loadSelectedVolunteer(row);
                        }
                    }
                });

        add(mainPanel);
    }

    // =========================
    // LOAD ALL VOLUNTEERS
    // =========================

    private void loadVolunteers() {

        tableModel.setRowCount(0);

        List<Volunteer> volunteers =
                volunteerDAO.getAllVolunteers();

        for (Volunteer volunteer : volunteers) {

            tableModel.addRow(
                    new Object[] {
                            volunteer.getVolunteerId(),
                            volunteer.getName(),
                            volunteer.getAge(),
                            volunteer.getPhone(),
                            volunteer.getEmail(),
                            volunteer.getSkill(),
                            volunteer.getAvailability(),
                            volunteer.getStatus()
                    }
            );
        }
    }

    // =========================
    // ADD VOLUNTEER
    // =========================

    private void addVolunteer() {

        try {

            Volunteer volunteer =
                    createVolunteerFromFields();

            if (volunteerDAO.addVolunteer(volunteer)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Volunteer added successfully!"
                );

                clearFields();
                loadVolunteers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add volunteer.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Age must be a valid number.",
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
    // UPDATE VOLUNTEER
    // =========================

    private void updateVolunteer() {

        try {

            if (volunteerIdField.getText().trim().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Select a volunteer first."
                );

                return;
            }

            Volunteer volunteer =
                    createVolunteerFromFields();

            if (volunteerDAO.updateVolunteer(volunteer)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Volunteer updated successfully!"
                );

                clearFields();
                loadVolunteers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update volunteer.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Age must be a valid number.",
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
    // DELETE VOLUNTEER
    // =========================

    private void deleteVolunteer() {

        String volunteerId =
                volunteerIdField.getText().trim();

        if (volunteerId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Select a volunteer first."
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete volunteer "
                                + volunteerId + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice == JOptionPane.YES_OPTION) {

            if (volunteerDAO.deleteVolunteer(volunteerId)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Volunteer deleted successfully!"
                );

                clearFields();
                loadVolunteers();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete volunteer.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    // =========================
    // CREATE VOLUNTEER OBJECT
    // =========================

    private Volunteer createVolunteerFromFields() {

        Volunteer volunteer =
                new Volunteer();

        volunteer.setVolunteerId(
                volunteerIdField.getText().trim()
        );

        volunteer.setName(
                nameField.getText().trim()
        );

        String ageText =
                ageField.getText().trim();

        if (ageText.isEmpty()) {

            volunteer.setAge(null);

        } else {

            volunteer.setAge(
                    Integer.parseInt(ageText)
            );
        }

        volunteer.setPhone(
                phoneField.getText().trim()
        );

        volunteer.setEmail(
                emailField.getText().trim()
        );

        volunteer.setSkill(
                skillField.getText().trim()
        );

        volunteer.setAvailability(
                availabilityField.getText().trim()
        );

        volunteer.setStatus(
                statusField.getText().trim()
        );

        return volunteer;
    }

    // =========================
    // LOAD SELECTED VOLUNTEER
    // =========================

    private void loadSelectedVolunteer(int row) {

        volunteerIdField.setText(
                tableModel.getValueAt(
                        row, 0
                ).toString()
        );

        nameField.setText(
                tableModel.getValueAt(
                        row, 1
                ).toString()
        );

        Object age =
                tableModel.getValueAt(row, 2);

        ageField.setText(
                age == null
                        ? ""
                        : age.toString()
        );

        phoneField.setText(
                tableModel.getValueAt(
                        row, 3
                ).toString()
        );

        emailField.setText(
                tableModel.getValueAt(
                        row, 4
                ).toString()
        );

        skillField.setText(
                tableModel.getValueAt(
                        row, 5
                ).toString()
        );

        availabilityField.setText(
                tableModel.getValueAt(
                        row, 6
                ).toString()
        );

        statusField.setText(
                tableModel.getValueAt(
                        row, 7
                ).toString()
        );
    }

    // =========================
    // CLEAR FIELDS
    // =========================

    private void clearFields() {

        volunteerIdField.setText("");
        nameField.setText("");
        ageField.setText("");
        phoneField.setText("");
        emailField.setText("");
        skillField.setText("");
        availabilityField.setText("");
        statusField.setText("");

        volunteerTable.clearSelection();
    }
}