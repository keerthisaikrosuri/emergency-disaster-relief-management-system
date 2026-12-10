package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

import dao.ReportDAO;

public class ReportFrame extends JFrame {

    private ReportDAO reportDAO;

    private JComboBox<String> reportComboBox;
    private JTable reportTable;
    private DefaultTableModel tableModel;

    public ReportFrame() {

        reportDAO = new ReportDAO();

        setTitle("Reports & Analytics");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        createUI();

        setVisible(true);
    }

    private void createUI() {

        JPanel mainPanel =
                new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 20, 20, 20
                )
        );

        // =====================================
        // TITLE
        // =====================================

        JLabel titleLabel = new JLabel(
                "REPORTS & ANALYTICS",
                SwingConstants.CENTER
        );

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 26)
        );

        mainPanel.add(
                titleLabel,
                BorderLayout.NORTH
        );

        // =====================================
        // REPORT SELECTION
        // =====================================

        JPanel selectionPanel =
                new JPanel(new FlowLayout(
                        FlowLayout.CENTER,
                        15,
                        10
                ));

        JLabel selectLabel =
                new JLabel("Select Report:");

        selectLabel.setFont(
                new Font("Arial", Font.BOLD, 15)
        );

        String[] reports = {
                "Active Disaster Overview",
                "Resource Stock Status",
                "Relief Request Report",
                "Shelter Occupancy Report",
                "Resource Inventory Report",
                "Distribution Report",
                "Overall Disaster Report",
                "High-Priority Pending Requests"
        };

        reportComboBox =
                new JComboBox<>(reports);

        reportComboBox.setPreferredSize(
                new Dimension(300, 35)
        );

        JButton generateButton =
                new JButton("Generate Report");

        generateButton.setPreferredSize(
                new Dimension(170, 35)
        );

        selectionPanel.add(selectLabel);
        selectionPanel.add(reportComboBox);
        selectionPanel.add(generateButton);

        // =====================================
        // TABLE
        // =====================================

        tableModel =
                new DefaultTableModel() {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };

        reportTable =
                new JTable(tableModel);

        reportTable.setAutoResizeMode(
                JTable.AUTO_RESIZE_ALL_COLUMNS
        );

        reportTable.setRowHeight(28);

        reportTable.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );

        reportTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane =
                new JScrollPane(reportTable);

        // =====================================
        // CENTER PANEL
        // =====================================

        JPanel centerPanel =
                new JPanel(new BorderLayout(10, 10));

        centerPanel.add(
                selectionPanel,
                BorderLayout.NORTH
        );

        centerPanel.add(
                scrollPane,
                BorderLayout.CENTER
        );

        mainPanel.add(
                centerPanel,
                BorderLayout.CENTER
        );

        // =====================================
        // STATUS
        // =====================================

        JLabel statusLabel =
                new JLabel(
                        "Select a report and click Generate Report.",
                        SwingConstants.CENTER
                );

        statusLabel.setFont(
                new Font("Arial", Font.PLAIN, 14)
        );

        mainPanel.add(
                statusLabel,
                BorderLayout.SOUTH
        );

        // =====================================
        // BUTTON ACTION
        // =====================================

        generateButton.addActionListener(e -> {

            String selectedReport =
                    (String) reportComboBox
                            .getSelectedItem();

            try {

                ResultSet resultSet = null;

                switch (selectedReport) {

                    case "Active Disaster Overview":
                        resultSet =
                                reportDAO.getActiveDisasters();
                        break;

                    case "Resource Stock Status":
                        resultSet =
                                reportDAO.getResourceStock();
                        break;

                    case "Relief Request Report":
                        resultSet =
                                reportDAO.getReliefRequests();
                        break;

                    case "Shelter Occupancy Report":
                        resultSet =
                                reportDAO.getShelterOccupancy();
                        break;

                    case "Resource Inventory Report":
                        resultSet =
                                reportDAO.getResourceInventory();
                        break;

                    case "Distribution Report":
                        resultSet =
                                reportDAO.getDistributionReport();
                        break;

                    case "Overall Disaster Report":
                        resultSet =
                                reportDAO.getOverallDisasterReport();
                        break;

                    case "High-Priority Pending Requests":
                        resultSet =
                                reportDAO.getHighPriorityRequests();
                        break;
                }

                displayResultSet(resultSet);

                statusLabel.setText(
                        "Report generated successfully."
                );

            } catch (Exception ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Error generating report:\n"
                                + ex.getMessage(),
                        "Report Error",
                        JOptionPane.ERROR_MESSAGE
                );

                ex.printStackTrace();

                statusLabel.setText(
                        "Unable to generate report."
                );
            }
        });

        add(mainPanel);
    }

    // =====================================
    // DISPLAY DATABASE RESULTS
    // =====================================

    private void displayResultSet(
            ResultSet resultSet
    ) throws Exception {

        tableModel.setRowCount(0);
        tableModel.setColumnCount(0);

        ResultSetMetaData metaData =
                resultSet.getMetaData();

        int columnCount =
                metaData.getColumnCount();

        // Add column names
        for (int i = 1; i <= columnCount; i++) {

            tableModel.addColumn(
                    metaData.getColumnName(i)
            );
        }

        // Add rows
        while (resultSet.next()) {

            Object[] row =
                    new Object[columnCount];

            for (int i = 1; i <= columnCount; i++) {

                row[i - 1] =
                        resultSet.getObject(i);
            }

            tableModel.addRow(row);
        }

        resultSet.close();
    }
}