package gui;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import dao.DistributionDAO;
import model.Distribution;

public class DistributionFrame extends JFrame {

    private JTextField distributionIdField;
    private JTextField requestIdField;
    private JTextField resourceIdField;
    private JTextField quantityField;
    private JTextField dateField;
    private JTextField statusField;

    private DistributionDAO distributionDAO;

    public DistributionFrame() {

        distributionDAO = new DistributionDAO();

        setTitle("Distribution Management");
        setSize(800, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createUI();

        setVisible(true);
    }

    private void createUI() {

        // =========================
        // MAIN PANEL
        // =========================

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        // =========================
        // TITLE
        // =========================

        JLabel titleLabel = new JLabel(
                "DISTRIBUTION MANAGEMENT",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        // =========================
        // FORM PANEL
        // =========================

        JPanel formPanel = new JPanel(
                new GridLayout(6, 2, 12, 12)
        );

        JLabel distributionIdLabel =
                new JLabel("Distribution ID:");

        JLabel requestIdLabel =
                new JLabel("Request ID:");

        JLabel resourceIdLabel =
                new JLabel("Resource ID:");

        JLabel quantityLabel =
                new JLabel("Quantity Distributed:");

        JLabel dateLabel =
                new JLabel("Distribution Date:");

        JLabel statusLabel =
                new JLabel("Status:");

        Font labelFont =
                new Font("Arial", Font.BOLD, 14);

        distributionIdLabel.setFont(labelFont);
        requestIdLabel.setFont(labelFont);
        resourceIdLabel.setFont(labelFont);
        quantityLabel.setFont(labelFont);
        dateLabel.setFont(labelFont);
        statusLabel.setFont(labelFont);

        distributionIdField = new JTextField();
        requestIdField = new JTextField();
        resourceIdField = new JTextField();
        quantityField = new JTextField();
        dateField = new JTextField();
        statusField = new JTextField("Completed");

        // Make fields comfortable to use
        Dimension fieldSize =
                new Dimension(300, 32);

        distributionIdField.setPreferredSize(fieldSize);
        requestIdField.setPreferredSize(fieldSize);
        resourceIdField.setPreferredSize(fieldSize);
        quantityField.setPreferredSize(fieldSize);
        dateField.setPreferredSize(fieldSize);
        statusField.setPreferredSize(fieldSize);

        // Add components
        formPanel.add(distributionIdLabel);
        formPanel.add(distributionIdField);

        formPanel.add(requestIdLabel);
        formPanel.add(requestIdField);

        formPanel.add(resourceIdLabel);
        formPanel.add(resourceIdField);

        formPanel.add(quantityLabel);
        formPanel.add(quantityField);

        formPanel.add(dateLabel);
        formPanel.add(dateField);

        formPanel.add(statusLabel);
        formPanel.add(statusField);

        // =========================
        // INFORMATION PANEL
        // =========================

        JTextArea infoArea = new JTextArea();

        infoArea.setEditable(false);
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);

        infoArea.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        infoArea.setText(
                "Distribution Process\n\n"
                + "1. Enter a valid Relief Request ID.\n"
                + "2. Enter the Resource ID requested.\n"
                + "3. Enter the quantity to distribute.\n"
                + "4. Enter the distribution date (YYYY-MM-DD).\n"
                + "5. Click Process Distribution.\n\n"
                + "The system will automatically:\n"
                + "• Check the relief request\n"
                + "• Check available resource stock\n"
                + "• Record the distribution\n"
                + "• Reduce resource inventory\n"
                + "• Update the request status"
        );

        infoArea.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.GRAY),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)
                )
        );

        JScrollPane infoScrollPane =
                new JScrollPane(infoArea);

        infoScrollPane.setPreferredSize(
                new Dimension(700, 180)
        );

        // =========================
        // CENTER PANEL
        // =========================

        JPanel centerPanel = new JPanel(
                new BorderLayout(15, 15)
        );

        centerPanel.add(
                formPanel,
                BorderLayout.NORTH
        );

        centerPanel.add(
                infoScrollPane,
                BorderLayout.CENTER
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        // =========================
        // BUTTONS
        // =========================

        JButton processButton =
                new JButton("Process Distribution");

        JButton clearButton =
                new JButton("Clear");

        processButton.setPreferredSize(
                new Dimension(180, 40)
        );

        clearButton.setPreferredSize(
                new Dimension(100, 40)
        );

        JPanel buttonPanel =
                new JPanel(new FlowLayout(
                        FlowLayout.CENTER,
                        15,
                        5
                ));

        buttonPanel.add(processButton);
        buttonPanel.add(clearButton);

        mainPanel.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        // =========================
        // BUTTON ACTIONS
        // =========================

        processButton.addActionListener(
                e -> processDistribution()
        );

        clearButton.addActionListener(
                e -> clearFields()
        );

        // =========================
        // ADD MAIN PANEL
        // =========================

        add(mainPanel);
    }

    // =========================
    // PROCESS DISTRIBUTION
    // =========================

    private void processDistribution() {

        try {

            String distributionId =
                    distributionIdField.getText().trim();

            String requestId =
                    requestIdField.getText().trim();

            String resourceId =
                    resourceIdField.getText().trim();

            String quantityText =
                    quantityField.getText().trim();

            String dateText =
                    dateField.getText().trim();

            String status =
                    statusField.getText().trim();

            // =========================
            // BASIC VALIDATION
            // =========================

            if (distributionId.isEmpty()
                    || requestId.isEmpty()
                    || resourceId.isEmpty()
                    || quantityText.isEmpty()
                    || dateText.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please fill in all required fields.",
                        "Input Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            int quantity =
                    Integer.parseInt(quantityText);

            if (quantity <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Quantity must be greater than 0.",
                        "Input Error",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            LocalDate date =
                    LocalDate.parse(dateText);

            Distribution distribution =
                    new Distribution(
                            distributionId,
                            requestId,
                            resourceId,
                            quantity,
                            date,
                            status
                    );

            // =========================
            // PROCESS
            // =========================

            boolean success =
                    distributionDAO.processDistribution(
                            distribution
                    );

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Distribution processed successfully!\n\n"
                        + "Resource stock has been updated.\n"
                        + "Relief request status has been updated.",
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Distribution failed.\n\n"
                        + "Check the Eclipse console for details.",
                        "Distribution Failed",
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
    // CLEAR
    // =========================

    private void clearFields() {

        distributionIdField.setText("");
        requestIdField.setText("");
        resourceIdField.setText("");
        quantityField.setText("");
        dateField.setText("");
        statusField.setText("Completed");
    }
}