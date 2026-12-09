
package ui;

import components.SidebarPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SettingsPanel extends JPanel {

    private final Color CARD = Color.WHITE;
    private final Color SAGE = new Color(117, 150, 125);
    private final Color TEXT = new Color(55, 65, 55);
    private final Color MUTED = new Color(130, 140, 130);
    private final Color BORDER = new Color(225, 230, 225);

    public SettingsPanel() {
        ImageIcon icon = new ImageIcon("");
        setLayout(new BorderLayout(20, 20));
        setBackground(ColorPalette.BACKGROUND);

        add(new SidebarPanel(), BorderLayout.WEST);
        add(createMainContent(), BorderLayout.CENTER);
    }


    // ==========================================
    // MAIN CONTENT
    // ==========================================

    private JScrollPane createMainContent() {

        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(
                new BoxLayout(mainPanel, BoxLayout.Y_AXIS)
        );

        mainPanel.setBackground(ColorPalette.BACKGROUND);

        mainPanel.setBorder(
                new EmptyBorder(30, 30, 30, 30)
        );

        mainPanel.add(createHeader());
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(createProfileSection());
        mainPanel.add(Box.createVerticalStrut(25));

        mainPanel.add(createPreferencesSection());
        mainPanel.add(Box.createVerticalStrut(25));

        mainPanel.add(createSecuritySection());
        mainPanel.add(Box.createVerticalStrut(25));

        mainPanel.add(createAccountSection());

        JScrollPane scrollPane = new JScrollPane(mainPanel);

        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        return scrollPane;
    }


    // ==========================================
    // HEADER
    // ==========================================

    private JPanel createHeader() {

        JPanel header = new JPanel();

        header.setLayout(
                new BoxLayout(header, BoxLayout.Y_AXIS)
        );

        header.setOpaque(false);

        JLabel heading = new JLabel("Settings");

        heading.setFont(
                new Font("Fredoka", Font.BOLD, 28)
        );

        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "Manage your PocketWise experience."
        );

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 15)
        );

        subtitle.setForeground(MUTED);

        header.add(heading);
        header.add(Box.createVerticalStrut(8));
        header.add(subtitle);

        return header;
    }


    // ==========================================
    // PROFILE SECTION
    // ==========================================

    private JPanel createProfileSection() {

        JPanel section = createSectionPanel();

        section.add(createSectionTitle("Profile Information"));

        section.add(Box.createVerticalStrut(20));

        JTextField nameField = new JTextField("Student User");

        JTextField emailField = new JTextField(
                "student@example.com"
        );

        section.add(createInputRow("Full Name", nameField));

        section.add(Box.createVerticalStrut(15));

        section.add(createInputRow("Email Address", emailField));

        section.add(Box.createVerticalStrut(20));

        JButton saveButton = createButton("Save Changes");

        saveButton.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Profile changes entered successfully!\n" +
                                "This is a front-end placeholder."
                )
        );

        saveButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(saveButton);

        return section;
    }


    // ==========================================
    // PREFERENCES SECTION
    // ==========================================

    private JPanel createPreferencesSection() {

        JPanel section = createSectionPanel();

        section.add(createSectionTitle("Preferences"));

        section.add(Box.createVerticalStrut(20));

        // Currency selection
        String[] currencies = {
                "Ghanaian Cedi (GH₵)",
                "US Dollar ($)",
                "British Pound (£)",
                "Euro (€)"
        };

        JComboBox<String> currencyBox =
                new JComboBox<>(currencies);

        currencyBox.setSelectedIndex(0);

        section.add(
                createInputRow("Currency", currencyBox)
        );

        section.add(Box.createVerticalStrut(20));

        // Theme selection
        String[] themes = {
                "Light",
                "Dark",
                "System Default"
        };

        JComboBox<String> themeBox =
                new JComboBox<>(themes);

        section.add(
                createInputRow("Appearance", themeBox)
        );

        section.add(Box.createVerticalStrut(20));

        // Notification preferences
        JLabel notificationTitle = new JLabel(
                "Notifications"
        );

        notificationTitle.setFont(
                new Font("SansSerif", Font.BOLD, 14)
        );

        notificationTitle.setForeground(TEXT);

        JCheckBox budgetReminder = new JCheckBox(
                "Budget reminders"
        );

        JCheckBox savingsReminder = new JCheckBox(
                "Savings goal reminders"
        );

        JCheckBox weeklySummary = new JCheckBox(
                "Weekly spending summaries"
        );

        JCheckBox allNotifications[] = {
                budgetReminder,
                savingsReminder,
                weeklySummary
        };

        for (JCheckBox checkbox : allNotifications) {

            checkbox.setSelected(true);
            checkbox.setFont(
                    new Font("SansSerif", Font.PLAIN, 13)
            );

            checkbox.setBackground(CARD);
            checkbox.setForeground(TEXT);
            checkbox.setAlignmentX(Component.LEFT_ALIGNMENT);

            section.add(checkbox);
        }

        section.add(Box.createVerticalStrut(15));

        JButton savePreferences = createButton(
                "Save Preferences"
        );

        savePreferences.addActionListener(e ->
                JOptionPane.showMessageDialog(
                        this,
                        "Preferences updated!\n" +
                                "Changes are temporary for now."
                )
        );

        savePreferences.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(savePreferences);

        return section;
    }


    // ==========================================
    // SECURITY SECTION
    // ==========================================

    private JPanel createSecuritySection() {

        JPanel section = createSectionPanel();

        section.add(
                createSectionTitle("Privacy & Security")
        );

        section.add(Box.createVerticalStrut(20));

        JLabel passwordLabel = new JLabel(
                "Password"
        );

        passwordLabel.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        passwordLabel.setForeground(TEXT);

        JButton changePassword = createButton(
                "Change Password"
        );

        changePassword.addActionListener(e ->
                showPasswordForm()
        );

        section.add(passwordLabel);

        section.add(Box.createVerticalStrut(10));

        changePassword.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(changePassword);

        return section;
    }


    // ==========================================
    // PASSWORD FORM
    // ==========================================

    private void showPasswordForm() {

        JPasswordField currentPassword = new JPasswordField(15);

        JPasswordField newPassword = new JPasswordField(15);

        JPasswordField confirmPassword = new JPasswordField(15);

        JPanel form = new JPanel(
                new GridLayout(3, 2, 10, 12)
        );

        form.add(new JLabel("Current Password:"));
        form.add(currentPassword);

        form.add(new JLabel("New Password:"));
        form.add(newPassword);

        form.add(new JLabel("Confirm Password:"));
        form.add(confirmPassword);

        int result = JOptionPane.showConfirmDialog(
                this,
                form,
                "Change Password",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            String newPass = new String(
                    newPassword.getPassword()
            );

            String confirmPass = new String(
                    confirmPassword.getPassword()
            );

            if (newPass.isEmpty() || confirmPass.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please complete the password fields."
                );

                return;
            }

            if (!newPass.equals(confirmPass)) {

                JOptionPane.showMessageDialog(
                        this,
                        "The new passwords do not match."
                );

                return;
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Password form validated!\n" +
                            "No password has actually been changed."
            );
        }
    }


    // ==========================================
    // ACCOUNT SECTION
    // ==========================================

    private JPanel createAccountSection() {

        JPanel section = createSectionPanel();

        section.add(createSectionTitle("Account"));

        section.add(Box.createVerticalStrut(20));

        JButton logoutButton = new JButton("Log Out");

        logoutButton.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        logoutButton.setForeground(Color.WHITE);

        logoutButton.setBackground(
                new Color(190, 105, 105)
        );

        logoutButton.setFocusPainted(false);

        logoutButton.setBorderPainted(false);

        logoutButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        logoutButton.setPreferredSize(
                new Dimension(130, 40)
        );

        logoutButton.setMaximumSize(
                new Dimension(130, 40)
        );

        logoutButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        logoutButton.addActionListener(e -> {

            JOptionPane.showMessageDialog(
                    this,
                    "Logout functionality will be connected later."
            );

        });

        section.add(logoutButton);

        return section;
    }


    // ==========================================
    // REUSABLE SECTION PANEL
    // ==========================================

    private JPanel createSectionPanel() {

        JPanel section = new JPanel();

        section.setLayout(
                new BoxLayout(section, BoxLayout.Y_AXIS)
        );

        section.setBackground(CARD);

        section.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(22, 22, 22, 22)
                )
        );

        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        return section;
    }


    // ==========================================
    // SECTION TITLE
    // ==========================================

    private JLabel createSectionTitle(String title) {

        JLabel label = new JLabel(title);

        label.setFont(
                new Font("Fredoka", Font.BOLD, 19)
        );

        label.setForeground(TEXT);

        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }


    // ==========================================
    // REUSABLE INPUT ROW
    // ==========================================

    private JPanel createInputRow(
            String labelText,
            JComponent input
    ) {

        JPanel row = new JPanel();

        row.setLayout(
                new BoxLayout(row, BoxLayout.Y_AXIS)
        );

        row.setOpaque(false);

        JLabel label = new JLabel(labelText);

        label.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        label.setForeground(TEXT);

        input.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 38)
        );

        input.setAlignmentX(Component.LEFT_ALIGNMENT);

        row.add(label);

        row.add(Box.createVerticalStrut(8));

        row.add(input);

        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        return row;
    }


    // ==========================================
    // REUSABLE BUTTON
    // ==========================================

    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        button.setBackground(SAGE);

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        button.setPreferredSize(
                new Dimension(150, 40)
        );

        button.setMaximumSize(
                new Dimension(150, 40)
        );

        return button;
    }
}
