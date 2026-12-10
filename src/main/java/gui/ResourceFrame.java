package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import dao.ResourceDAO;
import model.Resource;

public class ResourceFrame extends JFrame {

    private JTextField resourceIdField;
    private JTextField resourceNameField;
    private JTextField resourceTypeField;
    private JTextField unitField;
    private JTextField quantityField;
    private JTextField minimumField;

    private JTable resourceTable;
    private DefaultTableModel tableModel;

    private ResourceDAO resourceDAO;

    public ResourceFrame() {

        resourceDAO = new ResourceDAO();

        setTitle("Resource Management");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createUI();
        loadResources();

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
                "RESOURCE MANAGEMENT",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        mainPanel.add(titleLabel, BorderLayout.NORTH);


        // =========================
        // FORM
        // =========================

        JPanel formPanel = new JPanel(
                new GridLayout(3, 4, 10, 10)
        );

        resourceIdField = new JTextField();
        resourceNameField = new JTextField();
        resourceTypeField = new JTextField();
        unitField = new JTextField();
        quantityField = new JTextField();
        minimumField = new JTextField();

        formPanel.add(new JLabel("Resource ID:"));
        formPanel.add(resourceIdField);

        formPanel.add(new JLabel("Resource Name:"));
        formPanel.add(resourceNameField);

        formPanel.add(new JLabel("Resource Type:"));
        formPanel.add(resourceTypeField);

        formPanel.add(new JLabel("Unit:"));
        formPanel.add(unitField);

        formPanel.add(new JLabel("Quantity Available:"));
        formPanel.add(quantityField);

        formPanel.add(new JLabel("Minimum Required:"));
        formPanel.add(minimumField);


        // Put title + form together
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
                "Resource ID",
                "Resource Name",
                "Resource Type",
                "Unit",
                "Quantity Available",
                "Minimum Required"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(
                    int row,
                    int column
            ) {
                return false;
            }
        };

        resourceTable = new JTable(tableModel);

        resourceTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(resourceTable);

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

        addButton.addActionListener(e -> addResource());

        updateButton.addActionListener(e -> updateResource());

        deleteButton.addActionListener(e -> deleteResource());

        clearButton.addActionListener(e -> clearFields());

        refreshButton.addActionListener(e -> loadResources());


        // =========================
        // TABLE ROW SELECTION
        // =========================

        resourceTable.getSelectionModel()
                .addListSelectionListener(e -> {

                    if (!e.getValueIsAdjusting()) {
                        loadSelectedResource();
                    }

                });


        add(mainPanel);
    }


    // =========================
    // LOAD RESOURCES
    // =========================

    private void loadResources() {

        tableModel.setRowCount(0);

        List<Resource> resources =
                resourceDAO.getAllResources();

        for (Resource resource : resources) {

            tableModel.addRow(new Object[] {

                    resource.getResourceId(),

                    resource.getResourceName(),

                    resource.getResourceType(),

                    resource.getUnit(),

                    resource.getQuantityAvailable(),

                    resource.getMinimumRequired()

            });
        }
    }


    // =========================
    // ADD RESOURCE
    // =========================

    private void addResource() {

        try {

            Resource resource =
                    createResourceFromFields();

            boolean success =
                    resourceDAO.addResource(resource);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Resource added successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadResources();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to add resource.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Quantity and Minimum Required must be numbers.",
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
    // UPDATE RESOURCE
    // =========================

    private void updateResource() {

        try {

            Resource resource =
                    createResourceFromFields();

            boolean success =
                    resourceDAO.updateResource(resource);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Resource updated successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadResources();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to update resource.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Quantity and Minimum Required must be numbers.",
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
    // DELETE RESOURCE
    // =========================

    private void deleteResource() {

        String resourceId =
                resourceIdField.getText().trim();

        if (resourceId.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a resource first.",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int choice =
                JOptionPane.showConfirmDialog(
                        this,
                        "Are you sure you want to delete this resource?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );

        if (choice == JOptionPane.YES_OPTION) {

            boolean success =
                    resourceDAO.deleteResource(resourceId);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Resource deleted successfully.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                loadResources();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete resource.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }


    // =========================
    // CREATE RESOURCE FROM FIELDS
    // =========================

    private Resource createResourceFromFields() {

        String resourceId =
                resourceIdField.getText().trim();

        String resourceName =
                resourceNameField.getText().trim();

        String resourceType =
                resourceTypeField.getText().trim();

        String unit =
                unitField.getText().trim();

        String quantityText =
                quantityField.getText().trim();

        String minimumText =
                minimumField.getText().trim();


        Integer quantity = null;

        if (!quantityText.isEmpty()) {
            quantity = Integer.parseInt(quantityText);
        }


        Integer minimum = null;

        if (!minimumText.isEmpty()) {
            minimum = Integer.parseInt(minimumText);
        }


        return new Resource(
                resourceId,
                resourceName,
                resourceType,
                unit,
                quantity,
                minimum
        );
    }


    // =========================
    // LOAD SELECTED RESOURCE
    // =========================

    private void loadSelectedResource() {

        int row =
                resourceTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        resourceIdField.setText(
                tableModel.getValueAt(row, 0).toString()
        );

        resourceNameField.setText(
                tableModel.getValueAt(row, 1).toString()
        );

        resourceTypeField.setText(
                tableModel.getValueAt(row, 2).toString()
        );

        unitField.setText(
                tableModel.getValueAt(row, 3).toString()
        );

        quantityField.setText(
                tableModel.getValueAt(row, 4).toString()
        );

        minimumField.setText(
                tableModel.getValueAt(row, 5).toString()
        );
    }


    // =========================
    // CLEAR
    // =========================

    private void clearFields() {

        resourceIdField.setText("");
        resourceNameField.setText("");
        resourceTypeField.setText("");
        unitField.setText("");
        quantityField.setText("");
        minimumField.setText("");

        resourceTable.clearSelection();
    }
}