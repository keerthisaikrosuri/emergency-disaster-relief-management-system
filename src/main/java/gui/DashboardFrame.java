package gui;

import javax.swing.*;
import security.AccessControl;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import model.User;

public class DashboardFrame extends JFrame {
	private static final long serialVersionUID = 1L;

    private User loggedInUser;

    // Colors
    private final Color DARK_BLUE = new Color(18, 42, 66);
    private final Color BLUE = new Color(38, 91, 135);
    private final Color LIGHT_BLUE = new Color(235, 244, 250);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT_DARK = new Color(35, 45, 55);
    private final Color TEXT_GRAY = new Color(100, 110, 120);

    public DashboardFrame(User user) {

        loggedInUser = user;

        setTitle("Emergency & Disaster Relief Management System");
        setSize(1100, 720);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createDashboard();

        setVisible(true);
    }

    private void createDashboard() {

        // =====================================================
        // MAIN PANEL
        // =====================================================

        JPanel mainPanel = new JPanel(new BorderLayout());

        mainPanel.setBackground(LIGHT_BLUE);

        // =====================================================
        // HEADER
        // =====================================================

        JPanel headerPanel =
                new JPanel(new BorderLayout());

        headerPanel.setBackground(DARK_BLUE);

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        20, 30, 20, 30
                )
        );

        // Left side of header
        JPanel titlePanel =
                new JPanel();

        titlePanel.setLayout(
                new BoxLayout(
                        titlePanel,
                        BoxLayout.Y_AXIS
                )
        );

        titlePanel.setOpaque(false);

        JLabel titleLabel =
                new JLabel(
                        "EMERGENCY & DISASTER RELIEF"
                );

        titleLabel.setForeground(WHITE);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        JLabel subtitleLabel =
                new JLabel(
                        "MANAGEMENT SYSTEM"
                );

        subtitleLabel.setForeground(
                new Color(190, 215, 235)
        );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        titlePanel.add(titleLabel);
        titlePanel.add(Box.createVerticalStrut(3));
        titlePanel.add(subtitleLabel);

        headerPanel.add(
                titlePanel,
                BorderLayout.WEST
        );

        // =====================================================
        // LOGOUT BUTTON
        // =====================================================

        JButton logoutButton =
                new JButton("LOGOUT");

        logoutButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        logoutButton.setForeground(WHITE);

        logoutButton.setBackground(
                new Color(190, 55, 55)
        );

        logoutButton.setFocusPainted(false);

        logoutButton.setBorder(
                BorderFactory.createEmptyBorder(
                        10, 20, 10, 20
                )
        );

        logoutButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        logoutButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {

                for (Window window : Window.getWindows()) {
                    window.dispose();
                }

                loggedInUser = null;

                new LoginFrame();
            }
        });

        headerPanel.add(
                logoutButton,
                BorderLayout.EAST
        );

        mainPanel.add(
                headerPanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // CENTER CONTENT
        // =====================================================

        JPanel contentPanel =
                new JPanel(new BorderLayout());

        contentPanel.setBackground(LIGHT_BLUE);

        contentPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 35, 25, 35
                )
        );

        // =====================================================
        // WELCOME SECTION
        // =====================================================

        JPanel welcomePanel =
                new JPanel();

        welcomePanel.setLayout(
                new BoxLayout(
                        welcomePanel,
                        BoxLayout.Y_AXIS
                )
        );

        welcomePanel.setOpaque(false);

        String name =
                loggedInUser.getFullName();

        JLabel welcomeLabel =
                new JLabel(
                		"Welcome, " + name + "! | " + loggedInUser.getRole()
                );

        welcomeLabel.setForeground(TEXT_DARK);

        welcomeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        JLabel descriptionLabel =
                new JLabel(
                        "Manage emergencies, relief operations, "
                        + "resources and response activities."
                );

        descriptionLabel.setForeground(TEXT_GRAY);

        descriptionLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        welcomePanel.add(welcomeLabel);
        welcomePanel.add(
                Box.createVerticalStrut(5)
        );
        welcomePanel.add(descriptionLabel);

        contentPanel.add(
                welcomePanel,
                BorderLayout.NORTH
        );

        // =====================================================
        // MODULE GRID
        // =====================================================

        JPanel cardPanel =
                new JPanel(
                        new GridLayout(
                                3,
                                3,
                                18,
                                18
                        )
                );

        cardPanel.setOpaque(false);

        cardPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 0, 0, 0
                )
        );

        // =====================================================
        // MODULE CARDS
        // =====================================================

        JPanel disasterCard =
                createModuleCard(
                        "🌊",
                        "DISASTERS",
                        "Manage disaster events",
                        new Color(35, 105, 160),
                        () -> new DisasterFrame()
                );

        JPanel victimCard =
                createModuleCard(
                        "👤",
                        "VICTIMS",
                        "Manage affected victims",
                        new Color(55, 120, 95),
                        () -> new VictimFrame()
                );

        JPanel volunteerCard =
                createModuleCard(
                        "👥",
                        "VOLUNTEERS",
                        "Manage relief volunteers",
                        new Color(120, 85, 155),
                        () -> new VolunteerFrame()
                );

        JPanel shelterCard =
                createModuleCard(
                        "🏠",
                        "SHELTERS",
                        "Manage emergency shelters",
                        new Color(190, 125, 45),
                        () -> new ShelterFrame()
                );

        JPanel resourceCard =
                createModuleCard(
                        "📦",
                        "RESOURCES",
                        "Manage relief resources",
                        new Color(45, 135, 145),
                        () -> new ResourceFrame()
                );

        JPanel donationCard =
                createModuleCard(
                        "💰",
                        "DONATIONS",
                        "Manage donations",
                        new Color(55, 145, 90),
                        () -> new DonationFrame()
                );

        JPanel requestCard =
                createModuleCard(
                        "📋",
                        "RELIEF REQUESTS",
                        "Manage relief requests",
                        new Color(205, 85, 75),
                        () -> new ReliefRequestFrame()
                );

        JPanel distributionCard =
                createModuleCard(
                        "🚚",
                        "DISTRIBUTION",
                        "Process resource distribution",
                        new Color(55, 105, 155),
                        () -> new DistributionFrame()
                );

        JPanel reportsCard =
                createModuleCard(
                        "📊",
                        "REPORTS",
                        "View reports and analytics",
                        new Color(100, 80, 145),
                        () -> new ReportFrame()
                );

        if (hasAccess("DISASTERS"))
            cardPanel.add(disasterCard);

        if (hasAccess("VICTIMS"))
            cardPanel.add(victimCard);

        if (hasAccess("VOLUNTEERS"))
            cardPanel.add(volunteerCard);

        if (hasAccess("SHELTERS"))
            cardPanel.add(shelterCard);

        if (hasAccess("RESOURCES"))
            cardPanel.add(resourceCard);

        if (hasAccess("DONATIONS"))
            cardPanel.add(donationCard);

        if (hasAccess("RELIEF REQUESTS"))
            cardPanel.add(requestCard);

        if (hasAccess("DISTRIBUTION"))
            cardPanel.add(distributionCard);

        if (hasAccess("REPORTS"))
            cardPanel.add(reportsCard);

        contentPanel.add(
                cardPanel,
                BorderLayout.CENTER
        );

        mainPanel.add(
                contentPanel,
                BorderLayout.CENTER
        );

        // =====================================================
        // FOOTER
        // =====================================================

        JPanel footerPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER
                        )
                );

        footerPanel.setBackground(DARK_BLUE);

        JLabel footerLabel =
                new JLabel(
                        "Emergency Response • Relief Management • Resource Coordination"
                );

        footerLabel.setForeground(
                new Color(190, 205, 220)
        );

        footerLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        footerPanel.add(footerLabel);

        mainPanel.add(
                footerPanel,
                BorderLayout.SOUTH
        );

        add(mainPanel);
    }

    // =========================================================
    // CREATE MODULE CARD
    // =========================================================

    private boolean hasAccess(String module) {

        return loggedInUser != null &&
                AccessControl.hasAccess(
                        loggedInUser.getRole(),
                        module
                );
    }

    // =========================================
    // CREATE MODULE CARD
    // =========================================

    private JPanel createModuleCard(
            String icon,
            String title,
            String description,
            Color accentColor,
            Runnable action
    ) {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(WHITE);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(215, 225, 235),
                                1
                        ),
                        BorderFactory.createEmptyBorder(
                                15, 15, 15, 15
                        )
                )
        );

        card.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        // =====================================================
        // ICON
        // =====================================================

        JLabel iconLabel =
                new JLabel(
                        icon,
                        SwingConstants.CENTER
                );

        iconLabel.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        38
                )
        );

        iconLabel.setPreferredSize(
                new Dimension(70, 65)
        );

        // =====================================================
        // TEXT
        // =====================================================

        JPanel textPanel =
                new JPanel();

        textPanel.setLayout(
                new BoxLayout(
                        textPanel,
                        BoxLayout.Y_AXIS
                )
        );

        textPanel.setOpaque(false);

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setForeground(
                accentColor
        );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        15
                )
        );

        JLabel descriptionLabel =
                new JLabel(
                        "<html><div style='width:170px;'>"
                        + description
                        + "</div></html>"
                );

        descriptionLabel.setForeground(
                TEXT_GRAY
        );

        descriptionLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        textPanel.add(titleLabel);

        textPanel.add(
                Box.createVerticalStrut(5)
        );

        textPanel.add(descriptionLabel);

        // =====================================================
        // ACCENT STRIP
        // =====================================================

        JPanel accentPanel =
                new JPanel();

        accentPanel.setBackground(
                accentColor
        );

        accentPanel.setPreferredSize(
                new Dimension(7, 0)
        );

        // =====================================================
        // BUILD CARD
        // =====================================================

        card.add(
                accentPanel,
                BorderLayout.WEST
        );

        card.add(
                iconLabel,
                BorderLayout.CENTER
        );

        card.add(
                textPanel,
                BorderLayout.EAST
        );

        // =====================================================
        // CLICK ACTION
        // =====================================================

        MouseAdapter mouseAdapter =
                new MouseAdapter() {

                    @Override
                    public void mouseClicked(
                            MouseEvent e
                    ) {

                    	if (hasAccess(title)) {
                    	    action.run();
                    	} else {
                    	    JOptionPane.showMessageDialog(
                    	            DashboardFrame.this,
                    	            "You do not have permission to access this module.",
                    	            "Access Denied",
                    	            JOptionPane.WARNING_MESSAGE
                    	    );
                    	}
                    }

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        card.setBackground(
                                new Color(245, 249, 253)
                        );

                        card.setBorder(
                                BorderFactory.createCompoundBorder(
                                        BorderFactory.createLineBorder(
                                                accentColor,
                                                2
                                        ),
                                        BorderFactory.createEmptyBorder(
                                                14, 14, 14, 14
                                        )
                                )
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        card.setBackground(WHITE);

                        card.setBorder(
                                BorderFactory.createCompoundBorder(
                                        BorderFactory.createLineBorder(
                                                new Color(215, 225, 235),
                                                1
                                        ),
                                        BorderFactory.createEmptyBorder(
                                                15, 15, 15, 15
                                        )
                                )
                        );
                    }
                };

        card.addMouseListener(mouseAdapter);
        iconLabel.addMouseListener(mouseAdapter);
        textPanel.addMouseListener(mouseAdapter);
        titleLabel.addMouseListener(mouseAdapter);
        descriptionLabel.addMouseListener(mouseAdapter);

        return card;
    }
}