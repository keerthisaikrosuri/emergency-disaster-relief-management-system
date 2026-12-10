package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import dao.DonationDAO;
import model.Donation;

public class DonationFrame extends JFrame {

    private JTextField donationIdField;
    private JTextField disasterIdField;
    private JTextField donorNameField;
    private JTextField donorTypeField;
    private JTextField phoneField;
    private JTextField donationTypeField;
    private JTextField amountField;
    private JTextField dateField;

    private JTable donationTable;
    private DefaultTableModel tableModel;

    private DonationDAO donationDAO;

    public DonationFrame() {

        donationDAO = new DonationDAO();

        setTitle("Donation Management");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createUI();
        loadDonations();

        setVisible(true);
    }

    private void createUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );


        // =========================
        // TITLE
        // =========================

        JLabel titleLabel = new JLabel(
                "DONATION MANAGEMENT",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );


        // =========================
        // FORM
        // =========================

        JPanel formPanel = new JPanel(
                new GridLayout(4, 4, 10, 10)
        );

        donationIdField = new JTextField();
        disasterIdField = new JTextField();
        donorNameField = new JTextField();
        donorTypeField = new JTextField();
        phoneField = new JTextField();
        donationTypeField = new JTextField();
        amountField = new JTextField();
        dateField = new JTextField();

        formPanel.add(new JLabel("Donation ID:"));
        formPanel.add(donationIdField);

        formPanel.add(new JLabel("Disaster ID:"));
        formPanel.add(disasterIdField);

        formPanel.add(new JLabel("Donor Name:"));
        formPanel.add(donorNameField);

        formPanel.add(new JLabel("Donor Type:"));
        formPanel.add(donorTypeField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Donation Type:"));
        formPanel.add(donationTypeField);

        formPanel.add(new JLabel("Amount:"));
        formPanel.add(amountField);

        formPanel.add(new JLabel("Donation Date:"));
        formPanel.add(dateField);


        JPanel topPanel = new JPanel(
                new BorderLayout(10, 10)
        );

        topPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        topPanel.add(
                formPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                topPanel,
                BorderLayout.NORTH
        );


        // =========================
        // TABLE
        // =========================

        String[] columns = {
                "Donation ID",
                "Disaster ID",
                "Donor Name",
                "Donor Type",
                "Phone",
                "Donation Type",
                "Amount",
                "Donation Date"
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

        donationTable = new JTable(tableModel);

        donationTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(donationTable);

        mainPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );


        // =========================
        // BUTTONS
        // =========================

        JButton addButton =
                new JButton("Add");

        JButton updateButton =
                new JButton("Update");

        JButton deleteButton =
                new JButton("Delete");

        JButton clearButton =
                new JButton("Clear");

        JButton refreshButton =
                new JButton("Refresh");

        JPanel buttonPanel = new JPanel();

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
                e -> addDonation()
        );

        updateButton.addActionListener(
                e -> updateDonation()
        );

        deleteButton.addActionListener(
                e -> deleteDonation()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        refreshButton.addActionListener(
                e -> loadDonations()
        );


        // =========================
        // TABLE ROW SELECTION
        // =========================

        donationTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        loadSelectedDonation();
                    }

                });


        add(mainPanel);
    }


    // =========================
    // LOAD DONATIONS
    // =========================

    private void loadDonations() {

        tableModel.setRowCount(0);

        List<Donation> donations =
                donationDAO.getAllDonations();

        for (Donation donation : donations) {

            tableModel.addRow(new Object[] {

                    donation.getDonationId(),

                    donation.getDisasterId(),

                    donation.getDonorName(),

                    donation.getDonorType(),

                    donation.getPhone(),

                    donation.getDonationType(),

                    donation.getAmount(),

                    donation.getDonationDate()

            });
        }
    }


    // =========================
    // ADD DONATION
    // =========================

    private void addDonation() {

        try {

            Donation donation =
                    createDonationFromFields();

            boolean success =
                    donationDAO.addDonation(donation);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Donation added successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadDonations();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add donation.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Amount must be a valid number.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Date must be in YYYY-MM-DD format.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================
    // UPDATE DONATION
    // =========================

    private void updateDonation() {

        try {

            Donation donation =
                    createDonationFromFields();

            boolean success =
                    donationDAO.updateDonation(donation);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Donation updated successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadDonations();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update donation.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Amount must be a valid number.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Date must be in YYYY-MM-DD format.",
                    "Input Error",
                    JOptionPane.WARNING_MESSAGE
            );

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }


    // =========================
    // DELETE DONATION
    // =========================

    private void deleteDonation() {

        String donationId =
                donationIdField.getText().trim();

        if (donationId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a donation first.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this donation?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice == JOptionPane.YES_OPTION) {

            boolean success =
                    donationDAO.deleteDonation(donationId);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Donation deleted successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadDonations();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete donation.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }


    // =========================
    // CREATE DONATION
    // =========================

    private Donation createDonationFromFields() {

        String donationId =
                donationIdField.getText().trim();

        String disasterId =
                disasterIdField.getText().trim();

        String donorName =
                donorNameField.getText().trim();

        String donorType =
                donorTypeField.getText().trim();

        String phone =
                phoneField.getText().trim();

        String donationType =
                donationTypeField.getText().trim();

        String amountText =
                amountField.getText().trim();

        String dateText =
                dateField.getText().trim();


        BigDecimal amount = null;

        if (!amountText.isEmpty()) {

            amount = new BigDecimal(amountText);
        }


        LocalDate donationDate = null;

        if (!dateText.isEmpty()) {

            donationDate =
                    LocalDate.parse(dateText);
        }


        return new Donation(
                donationId,
                disasterId,
                donorName,
                donorType,
                phone,
                donationType,
                amount,
                donationDate
        );
    }


    // =========================
    // LOAD SELECTED DONATION
    // =========================

    private void loadSelectedDonation() {

        int row =
                donationTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        donationIdField.setText(
                tableModel.getValueAt(row, 0).toString()
        );

        disasterIdField.setText(
                tableModel.getValueAt(row, 1).toString()
        );

        donorNameField.setText(
                tableModel.getValueAt(row, 2).toString()
        );

        donorTypeField.setText(
                tableModel.getValueAt(row, 3).toString()
        );

        phoneField.setText(
                tableModel.getValueAt(row, 4).toString()
        );

        donationTypeField.setText(
                tableModel.getValueAt(row, 5).toString()
        );

        amountField.setText(
                tableModel.getValueAt(row, 6).toString()
        );

        dateField.setText(
                tableModel.getValueAt(row, 7).toString()
        );
    }


    // =========================
    // CLEAR
    // =========================

    private void clearFields() {

        donationIdField.setText("");
        disasterIdField.setText("");
        donorNameField.setText("");
        donorTypeField.setText("");
        phoneField.setText("");
        donationTypeField.setText("");
        amountField.setText("");
        dateField.setText("");

        donationTable.clearSelection();
    }
}