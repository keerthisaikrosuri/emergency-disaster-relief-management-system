package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

import dao.ReliefRequestDAO;
import model.ReliefRequest;

public class ReliefRequestFrame extends JFrame {

    private JTextField requestIdField;
    private JTextField disasterIdField;
    private JTextField victimIdField;
    private JTextField resourceIdField;
    private JTextField quantityField;
    private JTextField dateField;
    private JTextField priorityField;
    private JTextField statusField;

    private JTable requestTable;
    private DefaultTableModel tableModel;

    private ReliefRequestDAO requestDAO;

    public ReliefRequestFrame() {

        requestDAO = new ReliefRequestDAO();

        setTitle("Relief Request Management");
        setSize(1150, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createUI();
        loadRequests();

        setVisible(true);
    }

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15, 15, 15, 15
                )
        );

        // =========================
        // TITLE
        // =========================

        JLabel titleLabel = new JLabel(
                "RELIEF REQUEST MANAGEMENT",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );


        // =========================
        // FORM
        // =========================

        JPanel formPanel =
                new JPanel(new GridLayout(4, 4, 10, 10));

        requestIdField = new JTextField();
        disasterIdField = new JTextField();
        victimIdField = new JTextField();
        resourceIdField = new JTextField();
        quantityField = new JTextField();
        dateField = new JTextField();
        priorityField = new JTextField();
        statusField = new JTextField();

        formPanel.add(new JLabel("Request ID:"));
        formPanel.add(requestIdField);

        formPanel.add(new JLabel("Disaster ID:"));
        formPanel.add(disasterIdField);

        formPanel.add(new JLabel("Victim ID:"));
        formPanel.add(victimIdField);

        formPanel.add(new JLabel("Resource ID:"));
        formPanel.add(resourceIdField);

        formPanel.add(new JLabel("Quantity Requested:"));
        formPanel.add(quantityField);

        formPanel.add(new JLabel("Request Date:"));
        formPanel.add(dateField);

        formPanel.add(new JLabel("Priority:"));
        formPanel.add(priorityField);

        formPanel.add(new JLabel("Status:"));
        formPanel.add(statusField);


        JPanel topPanel =
                new JPanel(new BorderLayout(10, 10));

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
                "Request ID",
                "Disaster ID",
                "Victim ID",
                "Resource ID",
                "Quantity",
                "Request Date",
                "Priority",
                "Status"
        };

        tableModel =
                new DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };

        requestTable =
                new JTable(tableModel);

        requestTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(requestTable);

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

        JPanel buttonPanel =
                new JPanel();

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
                e -> addRequest()
        );

        updateButton.addActionListener(
                e -> updateRequest()
        );

        deleteButton.addActionListener(
                e -> deleteRequest()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        refreshButton.addActionListener(
                e -> loadRequests()
        );


        // =========================
        // TABLE SELECTION
        // =========================

        requestTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        loadSelectedRequest();
                    }

                });


        add(mainPanel);
    }


    // =========================
    // LOAD REQUESTS
    // =========================

    private void loadRequests() {

        tableModel.setRowCount(0);

        List<ReliefRequest> requests =
                requestDAO.getAllReliefRequests();

        for (ReliefRequest request : requests) {

            tableModel.addRow(new Object[] {

                    request.getRequestId(),

                    request.getDisasterId(),

                    request.getVictimId(),

                    request.getResourceId(),

                    request.getQuantityRequested(),

                    request.getRequestDate(),

                    request.getPriority(),

                    request.getStatus()

            });
        }
    }


    // =========================
    // ADD
    // =========================

    private void addRequest() {

        try {

            ReliefRequest request =
                    createRequestFromFields();

            boolean success =
                    requestDAO.addReliefRequest(request);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Relief request added successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadRequests();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add relief request.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Quantity must be a valid number.",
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
    // UPDATE
    // =========================

    private void updateRequest() {

        try {

            ReliefRequest request =
                    createRequestFromFields();

            boolean success =
                    requestDAO.updateReliefRequest(request);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Relief request updated successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadRequests();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update relief request.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Quantity must be a valid number.",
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
    // DELETE
    // =========================

    private void deleteRequest() {

        String requestId =
                requestIdField.getText().trim();

        if (requestId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a request first.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this relief request?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice == JOptionPane.YES_OPTION) {

            boolean success =
                    requestDAO.deleteReliefRequest(requestId);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Relief request deleted successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadRequests();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete relief request.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }


    // =========================
    // CREATE REQUEST
    // =========================

    private ReliefRequest createRequestFromFields() {

        String requestId =
                requestIdField.getText().trim();

        String disasterId =
                disasterIdField.getText().trim();

        String victimId =
                victimIdField.getText().trim();

        String resourceId =
                resourceIdField.getText().trim();

        int quantity =
                Integer.parseInt(
                        quantityField.getText().trim()
                );

        String dateText =
                dateField.getText().trim();

        LocalDate requestDate = null;

        if (!dateText.isEmpty()) {

            requestDate =
                    LocalDate.parse(dateText);
        }

        String priority =
                priorityField.getText().trim();

        String status =
                statusField.getText().trim();


        return new ReliefRequest(
                requestId,
                disasterId,
                victimId,
                resourceId,
                quantity,
                requestDate,
                priority,
                status
        );
    }


    // =========================
    // LOAD SELECTED REQUEST
    // =========================

    private void loadSelectedRequest() {

        int row =
                requestTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        requestIdField.setText(
                tableModel.getValueAt(row, 0).toString()
        );

        disasterIdField.setText(
                tableModel.getValueAt(row, 1).toString()
        );

        victimIdField.setText(
                tableModel.getValueAt(row, 2).toString()
        );

        resourceIdField.setText(
                tableModel.getValueAt(row, 3).toString()
        );

        quantityField.setText(
                tableModel.getValueAt(row, 4).toString()
        );

        dateField.setText(
                tableModel.getValueAt(row, 5).toString()
        );

        priorityField.setText(
                tableModel.getValueAt(row, 6).toString()
        );

        statusField.setText(
                tableModel.getValueAt(row, 7).toString()
        );
    }


    // =========================
    // CLEAR
    // =========================

    private void clearFields() {

        requestIdField.setText("");
        disasterIdField.setText("");
        victimIdField.setText("");
        resourceIdField.setText("");
        quantityField.setText("");
        dateField.setText("");
        priorityField.setText("");
        statusField.setText("");

        requestTable.clearSelection();
    }
}