package gui;

import javax.swing.*;
import java.util.Arrays;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL;

import dao.UserDAO;
import model.User;

public class LoginFrame extends JFrame {
	private static final long serialVersionUID = 1L;

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;

    // =========================
    // COLORS
    // =========================

    private static final Color BLUE = new Color(28, 82, 130);
    private static final Color DARK_BLUE = new Color(18, 55, 90);
    private static final Color LIGHT_BACKGROUND = new Color(241, 246, 250);
    private static final Color TEXT_DARK = new Color(35, 45, 55);
    private static final Color TEXT_GRAY = new Color(105, 115, 125);

    // =========================
    // CONSTRUCTOR
    // =========================

    public LoginFrame() {

        setTitle("Emergency & Disaster Relief Management System");

        setSize(1050, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setResizable(false);

        createLoginUI();

        setVisible(true);
    }

    // =========================
    // CREATE LOGIN UI
    // =========================

    private void createLoginUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());

        mainPanel.setBackground(LIGHT_BACKGROUND);

        // =====================================================
        // LEFT IMAGE PANEL
        // =====================================================

        JPanel imagePanel = new JPanel(new BorderLayout());

        imagePanel.setPreferredSize(
                new Dimension(570, 650)
        );

        imagePanel.setBackground(DARK_BLUE);

        /*
         * The image is inside the gui package:
         *
         * src
         *  └── gui
         *       ├── LoginFrame.java
         *       └── disaster_login_background.png
         */

        URL imageURL = getClass().getResource(
                "disaster_login_background.png"
        );

        JLabel imageLabel;

        if (imageURL != null) {

            ImageIcon originalIcon =
                    new ImageIcon(imageURL);

            Image originalImage =
                    originalIcon.getImage();

            Image scaledImage =
                    originalImage.getScaledInstance(
                            570,
                            650,
                            Image.SCALE_SMOOTH
                    );

            imageLabel = new JLabel(
                    new ImageIcon(scaledImage)
            );

        } else {

            // Fallback if image cannot be found
            imageLabel = new JLabel(
                    "<html><center>"
                    + "EMERGENCY & DISASTER<br>"
                    + "RELIEF MANAGEMENT"
                    + "</center></html>",
                    SwingConstants.CENTER
            );

            imageLabel.setForeground(Color.WHITE);

            imageLabel.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            25
                    )
            );
        }

        imagePanel.add(
                imageLabel,
                BorderLayout.CENTER
        );

        // =====================================================
        // RIGHT LOGIN PANEL
        // =====================================================

        JPanel rightPanel =
                new JPanel(new GridBagLayout());

        rightPanel.setBackground(
                LIGHT_BACKGROUND
        );

        // =====================================================
        // LOGIN CARD
        // =====================================================

        JPanel loginCard = new JPanel();

        loginCard.setBackground(Color.WHITE);

        loginCard.setPreferredSize(
                new Dimension(400, 500)
        );

        loginCard.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(
                                        215,
                                        225,
                                        235
                                ),
                                1
                        ),

                        new EmptyBorder(
                                35,
                                40,
                                35,
                                40
                        )
                )
        );

        loginCard.setLayout(
                new BoxLayout(
                        loginCard,
                        BoxLayout.Y_AXIS
                )
        );

        // =====================================================
        // LOGIN ICON
        // =====================================================

        JLabel iconLabel = new JLabel("🛡");

        iconLabel.setFont(
                new Font(
                        "Segoe UI Emoji",
                        Font.PLAIN,
                        42
                )
        );

        iconLabel.setForeground(BLUE);

        iconLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginCard.add(iconLabel);

        loginCard.add(
                Box.createVerticalStrut(12)
        );

        // =====================================================
        // LOGIN TITLE
        // =====================================================

        JLabel titleLabel =
                new JLabel(
                        "ADMINISTRATOR LOGIN"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        titleLabel.setForeground(
                DARK_BLUE
        );

        titleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginCard.add(titleLabel);

        loginCard.add(
                Box.createVerticalStrut(8)
        );

        // =====================================================
        // SUBTITLE
        // =====================================================

        JLabel subtitleLabel =
                new JLabel(
                        "Secure access to the management dashboard"
                );

        subtitleLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        subtitleLabel.setForeground(
                TEXT_GRAY
        );

        subtitleLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginCard.add(subtitleLabel);

        loginCard.add(
                Box.createVerticalStrut(35)
        );

        // =====================================================
        // USERNAME LABEL
        // =====================================================

        JLabel usernameLabel =
                new JLabel("USERNAME");

        usernameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        usernameLabel.setForeground(
                TEXT_GRAY
        );

        usernameLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        loginCard.add(usernameLabel);

        loginCard.add(
                Box.createVerticalStrut(7)
        );

        // =====================================================
        // USERNAME FIELD
        // =====================================================

        usernameField =
                new JTextField();

        styleTextField(
                usernameField
        );

        loginCard.add(usernameField);

        loginCard.add(
                Box.createVerticalStrut(20)
        );

        // =====================================================
        // PASSWORD LABEL
        // =====================================================

        JLabel passwordLabel =
                new JLabel("PASSWORD");

        passwordLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        passwordLabel.setForeground(
                TEXT_GRAY
        );

        passwordLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        loginCard.add(passwordLabel);

        loginCard.add(
                Box.createVerticalStrut(7)
        );

        // =====================================================
        // PASSWORD FIELD
        // =====================================================

        passwordField =
                new JPasswordField();

        styleTextField(
                passwordField
        );

        loginCard.add(passwordField);

        loginCard.add(
                Box.createVerticalStrut(30)
        );

        // =====================================================
        // LOGIN BUTTON
        // =====================================================

        loginButton =
                new JButton(
                        "LOGIN TO DASHBOARD   →"
                );

        loginButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        loginButton.setForeground(
                Color.WHITE
        );

        loginButton.setBackground(
                BLUE
        );

        loginButton.setFocusPainted(false);

        loginButton.setBorderPainted(false);

        loginButton.setOpaque(true);

        loginButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        loginButton.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginButton.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        48
                )
        );

        // =====================================================
        // LOGIN BUTTON HOVER
        // =====================================================

        loginButton.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        loginButton.setBackground(
                                new Color(
                                        18,
                                        62,
                                        105
                                )
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        loginButton.setBackground(
                                BLUE
                        );
                    }
                }
        );

        loginCard.add(loginButton);

        loginCard.add(
                Box.createVerticalStrut(25)
        );

        // =====================================================
        // SECURITY MESSAGE
        // =====================================================

        JLabel securityLabel =
                new JLabel(
                        "Authorized personnel only"
                );

        securityLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        securityLabel.setForeground(
                new Color(
                        115,
                        125,
                        135
                )
        );

        securityLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginCard.add(securityLabel);

        loginCard.add(
                Box.createVerticalGlue()
        );

        // =====================================================
        // FOOTER
        // =====================================================

        JLabel footerLabel =
                new JLabel(
                        "Emergency Response  •  Relief Management"
                );

        footerLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        10
                )
        );

        footerLabel.setForeground(
                new Color(
                        150,
                        160,
                        170
                )
        );

        footerLabel.setAlignmentX(
                Component.CENTER_ALIGNMENT
        );

        loginCard.add(footerLabel);

        // Add login card
        rightPanel.add(loginCard);

        // =====================================================
        // ADD PANELS TO MAIN PANEL
        // =====================================================

        mainPanel.add(
                imagePanel,
                BorderLayout.WEST
        );

        mainPanel.add(
                rightPanel,
                BorderLayout.CENTER
        );

        add(mainPanel);

        // =====================================================
        // LOGIN BUTTON ACTION
        // =====================================================

        loginButton.addActionListener(
                e -> performLogin()
        );

        // Press ENTER in password field
        passwordField.addActionListener(
                e -> performLogin()
        );
    }

    // =========================================================
    // TEXT FIELD STYLING
    // =========================================================

    private void styleTextField(
            JTextField field
    ) {

        field.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        field.setForeground(
                TEXT_DARK
        );

        field.setBackground(
                Color.WHITE
        );

        field.setCaretColor(
                BLUE
        );

        field.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(
                                        205,
                                        215,
                                        225
                                ),
                                1
                        ),

                        BorderFactory.createEmptyBorder(
                                10,
                                12,
                                10,
                                12
                        )
                )
        );

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        45
                )
        );
    }

    // =========================================================
    // LOGIN FUNCTION
    // =========================================================

    private void performLogin() {

        String username =
                usernameField
                        .getText()
                        .trim();

        char[] passwordChars = passwordField.getPassword();

        String password = new String(passwordChars);

        Arrays.fill(passwordChars, '\0');

        passwordField.setText("");

        // =====================================================
        // EMPTY FIELD CHECK
        // =====================================================

        if (username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Login Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        // =====================================================
        // DATABASE LOGIN
        // =====================================================

        try {

            UserDAO userDAO =
                    new UserDAO();

            User user =
                    userDAO.login(
                            username,
                            password
                    );

            // =================================================
            // LOGIN SUCCESS
            // =================================================

            if (user != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login successful!",
                        "Welcome",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

                new DashboardFrame(user);

            }

            // =================================================
            // LOGIN FAILED
            // =================================================

            else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid username or password.",
                        "Login Failed",
                        JOptionPane.ERROR_MESSAGE
                );

                passwordField.setText("");
            }

        }

        // =====================================================
        // DATABASE ERROR
        // =====================================================

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to complete login. Please try again.",
                    "System Error",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();
        }
    }

    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(
            String[] args
    ) {

        SwingUtilities.invokeLater(
                () -> new LoginFrame()
        );
    }
}