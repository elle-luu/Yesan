
package ui;

import components.SidebarPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SavingsPanel extends JPanel {

    // Colours
    private final Color CARD = Color.WHITE;
    private final Color SAGE = new Color(117, 150, 125);
    private final Color TEXT = new Color(55, 65, 55);
    private final Color MUTED = new Color(130, 140, 130);
    private final Color BORDER = new Color(225, 230, 225);

    public SavingsPanel() {

        setLayout(new BorderLayout(20, 20));
        setBackground(ColorPalette.BACKGROUND);

        // Add the existing sidebar
        add(new SidebarPanel(), BorderLayout.WEST);

        // Add the scrollable main content
        add(createMainContent(), BorderLayout.CENTER);
    }


    // ==========================================
    // MAIN CONTENT
    // ==========================================

    private JScrollPane createMainContent() {

        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(ColorPalette.BACKGROUND);
        mainPanel.setBorder(
                new EmptyBorder(30, 30, 30, 30)
        );

        // Add sections
        mainPanel.add(createHeader());
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(createSavingsOverview());
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(createGoalsSection());

        JScrollPane scrollPane = new JScrollPane(mainPanel);

        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        return scrollPane;
    }


    // ==========================================
    // HEADER
    // ==========================================

    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());

        header.setOpaque(false);

        JPanel titlePanel = new JPanel();
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.setOpaque(false);

        JLabel heading = new JLabel("My Savings");
        heading.setFont(new Font("Fredoka", Font.BOLD, 28));
        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel("Small steps, big goals.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 15));
        subtitle.setForeground(MUTED);

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitle);

        JButton addButton = new JButton("+ Add Savings Goal");

        addButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        addButton.setBackground(SAGE);
        addButton.setForeground(Color.WHITE);
        addButton.setFocusPainted(false);
        addButton.setBorderPainted(false);
        addButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        addButton.setPreferredSize(new Dimension(175, 42));

        addButton.addActionListener(e -> showSavingsForm());

        header.add(titlePanel, BorderLayout.WEST);
        header.add(addButton, BorderLayout.EAST);

        return header;
    }


    // ==========================================
    // SAVINGS OVERVIEW
    // ==========================================

    private JPanel createSavingsOverview() {

        JPanel section = new JPanel();

        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setOpaque(false);

        JLabel sectionTitle = new JLabel("Savings Overview");

        sectionTitle.setFont(new Font("Fredoka", Font.BOLD, 20));
        sectionTitle.setForeground(TEXT);

        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel summaryPanel = new JPanel(
                new GridLayout(1, 3, 15, 0)
        );

        summaryPanel.setOpaque(false);

        summaryPanel.add(
                createSummaryCard("Total Savings", "GH₵2,350")
        );

        summaryPanel.add(
                createSummaryCard("Active Goals", "4")
        );

        summaryPanel.add(
                createSummaryCard("Total Target", "GH₵7,000")
        );

        summaryPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 115)
        );

        summaryPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(sectionTitle);
        section.add(Box.createVerticalStrut(15));
        section.add(summaryPanel);

        return section;
    }


    // ==========================================
    // SUMMARY CARD
    // ==========================================

    private JPanel createSummaryCard(String title, String value) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(18, 20, 18, 20)
                )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        titleLabel.setForeground(MUTED);

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(
                new Font("Fredoka", Font.BOLD, 22)
        );

        valueLabel.setForeground(SAGE);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(valueLabel);

        return card;
    }


    // ==========================================
    // SAVINGS GOALS SECTION
    // ==========================================

    private JPanel createGoalsSection() {

        JPanel section = new JPanel();

        section.setLayout(new BoxLayout(section, BoxLayout.Y_AXIS));
        section.setOpaque(false);

        JLabel sectionTitle = new JLabel("My Savings Goals");

        sectionTitle.setFont(
                new Font("Fredoka", Font.BOLD, 20)
        );

        sectionTitle.setForeground(TEXT);

        sectionTitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        // Grid for the four savings cards
        JPanel goalsGrid = new JPanel(
                new GridLayout(2, 2, 15, 15)
        );

        goalsGrid.setOpaque(false);

        goalsGrid.add(
                createSavingsCard("New Laptop", 3000, 1500)
        );

        goalsGrid.add(
                createSavingsCard("Emergency Fund", 2000, 500)
        );

        goalsGrid.add(
                createSavingsCard("Holiday Fund", 1000, 200)
        );

        goalsGrid.add(
                createSavingsCard("New Phone", 1000, 150)
        );

        goalsGrid.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(sectionTitle);
        section.add(Box.createVerticalStrut(15));
        section.add(goalsGrid);

        return section;
    }


    // ==========================================
    // INDIVIDUAL SAVINGS CARD
    // ==========================================

    private JPanel createSavingsCard(
            String goalName,
            double target,
            double saved
    ) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        // Calculate remaining amount
        double remaining = target - saved;

        // Calculate percentage completed
        int percentage = (int) ((saved / target) * 100);

        // Goal name
        JLabel nameLabel = new JLabel(goalName);

        nameLabel.setFont(
                new Font("Fredoka", Font.BOLD, 18)
        );

        nameLabel.setForeground(TEXT);

        // Amount saved
        JLabel savedLabel = new JLabel(
                String.format("GH₵%,.2f saved", saved)
        );

        savedLabel.setFont(
                new Font("SansSerif", Font.BOLD, 15)
        );

        savedLabel.setForeground(SAGE);

        // Target amount
        JLabel targetLabel = new JLabel(
                String.format("Target: GH₵%,.2f", target)
        );

        targetLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        targetLabel.setForeground(MUTED);

        // Progress bar
        JProgressBar progressBar = new JProgressBar(0, 100);

        progressBar.setValue(percentage);
        progressBar.setStringPainted(true);
        progressBar.setString(percentage + "%");
        progressBar.setForeground(SAGE);
        progressBar.setBackground(new Color(235, 240, 235));
        progressBar.setBorderPainted(false);

        progressBar.setPreferredSize(
                new Dimension(200, 15)
        );

        progressBar.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 18)
        );

        // Remaining amount
        JLabel remainingLabel = new JLabel(
                String.format("GH₵%,.2f remaining", remaining)
        );

        remainingLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        remainingLabel.setForeground(MUTED);

        // Add everything to the card
        card.add(nameLabel);
        card.add(Box.createVerticalStrut(15));

        card.add(savedLabel);
        card.add(Box.createVerticalStrut(5));

        card.add(targetLabel);
        card.add(Box.createVerticalStrut(15));

        card.add(progressBar);
        card.add(Box.createVerticalStrut(10));

        card.add(remainingLabel);

        return card;
    }


    // ==========================================
    // ADD SAVINGS GOAL FORM
    // ==========================================

    private void showSavingsForm() {

        // Input fields
        JTextField goalNameField = new JTextField(15);
        JTextField targetAmountField = new JTextField(15);
        JTextField savedAmountField = new JTextField(15);

        // Form panel
        JPanel formPanel = new JPanel(
                new GridLayout(0, 2, 10, 12)
        );

        formPanel.add(new JLabel("Goal Name:"));
        formPanel.add(goalNameField);

        formPanel.add(new JLabel("Target Amount (GH₵):"));
        formPanel.add(targetAmountField);

        formPanel.add(new JLabel("Amount Already Saved (GH₵):"));
        formPanel.add(savedAmountField);

        // Display form
        int result = JOptionPane.showConfirmDialog(
                this,
                formPanel,
                "Create Savings Goal",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            String goalName = goalNameField.getText().trim();

            try {

                double target = Double.parseDouble(
                        targetAmountField.getText().trim()
                );

                double saved = Double.parseDouble(
                        savedAmountField.getText().trim()
                );

                if (goalName.isEmpty()) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter a goal name."
                    );

                    return;
                }

                if (target <= 0 || saved < 0 || saved > target) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Please enter valid savings amounts."
                    );

                    return;
                }

                JOptionPane.showMessageDialog(
                        this,
                        "Savings goal details entered successfully!\n\n" +
                                "Goal: " + goalName +
                                "\nTarget: GH₵" + target +
                                "\nSaved: GH₵" + saved +
                                "\n\nThis is a front-end placeholder. " +
                                "The goal has not been saved yet."
                );

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter valid numbers for the amounts."
                );
            }
        }
    }
}
