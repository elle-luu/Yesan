
package ui;

import components.SidebarPanel;

import javax.swing.*;
import java.awt.*;

public class BudgetPanel extends JPanel {

    public BudgetPanel() {

        setLayout(new BorderLayout());

        // Sidebar
        add(new SidebarPanel(), BorderLayout.WEST);

        // Main content
        JScrollPane scrollPane = new JScrollPane(createMainContent());
        scrollPane.setBorder(null);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        add(scrollPane, BorderLayout.CENTER);
    }


    // HEADER
    private JPanel createHeader() {

        JPanel header = new JPanel();

        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = new JLabel("My Budgets");
        title.setFont(new Font("Fredoka", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Budget wisely, spend wisely");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 15));

        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);

        return header;
    }


    // MAIN CONTENT
    private JPanel createMainContent() {

        JPanel mainPanel = new JPanel();

        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        // Header
        mainPanel.add(createHeader());

        mainPanel.add(Box.createVerticalStrut(30));

        // Monthly summary
        mainPanel.add(createMonthlySummary());

        mainPanel.add(Box.createVerticalStrut(30));

        // Budget categories heading
        JLabel categoryTitle = new JLabel("Your Budget Categories");
        categoryTitle.setFont(new Font("Fredoka", Font.BOLD, 20));

        mainPanel.add(categoryTitle);

        mainPanel.add(Box.createVerticalStrut(15));

        // Individual budget cards
        JPanel budgetCards = new JPanel(new GridLayout(0, 2, 15, 15));

        budgetCards.add(createBudgetCard("Food", 300, 500));
        budgetCards.add(createBudgetCard("Transport", 100, 300));
        budgetCards.add(createBudgetCard("Entertainment", 200, 400));
        budgetCards.add(createBudgetCard("Education", 250, 800));

        mainPanel.add(budgetCards);

        mainPanel.add(Box.createVerticalStrut(25));

        // Create Budget button
        JButton createButton = new JButton("+ Create Budget");

        createButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        createButton.setFocusPainted(false);

        createButton.addActionListener(e -> showBudgetForm());

        createButton.setAlignmentX(Component.LEFT_ALIGNMENT);

        mainPanel.add(createButton);

        return mainPanel;
    }


    // MONTHLY SUMMARY
    private JPanel createMonthlySummary() {

        JPanel summary = new JPanel();

        summary.setLayout(new BoxLayout(summary, BoxLayout.Y_AXIS));
        summary.setOpaque(false);

        JLabel sectionTitle = new JLabel("Monthly Overview");
        sectionTitle.setFont(new Font("Fredoka", Font.BOLD, 20));

        summary.add(sectionTitle);
        summary.add(Box.createVerticalStrut(15));

        JPanel cards = new JPanel(new GridLayout(1, 3, 15, 0));

        cards.add(createSummaryCard("Total Budget", "GHS 2,000"));
        cards.add(createSummaryCard("Total Spent", "GHS 850"));
        cards.add(createSummaryCard("Remaining", "GHS 1,150"));

        summary.add(cards);

        return summary;
    }


    // REUSABLE SUMMARY CARD
    private JPanel createSummaryCard(String title, String amount) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                        BorderFactory.createEmptyBorder(15, 15, 15, 15)
                )
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(new Font("SansSerif", Font.BOLD, 20));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(10));
        card.add(amountLabel);

        return card;
    }


    // INDIVIDUAL BUDGET CARD
    private JPanel createBudgetCard(String category, double spent, double budget) {

        JPanel card = new JPanel();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                        BorderFactory.createEmptyBorder(15, 15, 15, 15)
                )
        );

        // Calculate remaining amount and percentage
        double remaining = budget - spent;

        int percentage = (int) ((spent / budget) * 100);

        // Category name
        JLabel categoryLabel = new JLabel(category);
        categoryLabel.setFont(new Font("Fredoka", Font.BOLD, 18));

        // Spending information
        JLabel spentLabel = new JLabel(
                String.format("GHS %.2f spent of GHS %.2f", spent, budget)
        );

        spentLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));

        // Progress bar
        JProgressBar progressBar = new JProgressBar(0, 100);

        progressBar.setValue(percentage);
        progressBar.setStringPainted(true);
        progressBar.setString(percentage + "%");

        // Remaining amount
        JLabel remainingLabel = new JLabel(
                String.format("GHS %.2f remaining", remaining)
        );

        remainingLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        // Add components to card
        card.add(categoryLabel);
        card.add(Box.createVerticalStrut(12));

        card.add(spentLabel);
        card.add(Box.createVerticalStrut(10));

        card.add(progressBar);
        card.add(Box.createVerticalStrut(10));

        card.add(remainingLabel);

        return card;
    }


    // CREATE BUDGET FORM
    private void showBudgetForm() {

        JTextField budgetAmountField = new JTextField(10);

        String[] categories = {
                "Food",
                "Transport",
                "Entertainment",
                "Education",
                "Other"
        };

        JComboBox<String> categoryBox = new JComboBox<>(categories);

        JTextField descriptionField = new JTextField(10);

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

        form.add(new JLabel("Category:"));
        form.add(categoryBox);

        form.add(new JLabel("Budget Amount:"));
        form.add(budgetAmountField);

        form.add(new JLabel("Description:"));
        form.add(descriptionField);

        int result = JOptionPane.showConfirmDialog(
                this,
                form,
                "Create New Budget",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result == JOptionPane.OK_OPTION) {

            JOptionPane.showMessageDialog(
                    this,
                    "Budget form submitted! Saving functionality will be added later."
            );

        }
    }

}
