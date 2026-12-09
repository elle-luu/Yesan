
package ui;

import components.SidebarPanel;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ReportsPanel extends JPanel {

    // Colours
    private final Color CARD = Color.WHITE;
    private final Color SAGE = new Color(117, 150, 125);
    private final Color TEXT = new Color(55, 65, 55);
    private final Color MUTED = new Color(130, 140, 130);
    private final Color BORDER = new Color(225, 230, 225);

    public ReportsPanel() {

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

        mainPanel.add(createOverview());
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(createComparisonSection());
        mainPanel.add(Box.createVerticalStrut(30));

        mainPanel.add(createSpendingSection());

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

        titlePanel.setLayout(
                new BoxLayout(titlePanel, BoxLayout.Y_AXIS)
        );

        titlePanel.setOpaque(false);

        JLabel heading = new JLabel("Financial Reports");

        heading.setFont(
                new Font("Fredoka", Font.BOLD, 28)
        );

        heading.setForeground(TEXT);

        JLabel subtitle = new JLabel(
                "Understand where your money goes."
        );

        subtitle.setFont(
                new Font("SansSerif", Font.PLAIN, 15)
        );

        subtitle.setForeground(MUTED);

        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(8));
        titlePanel.add(subtitle);

        // Month selection
        String[] months = {
                "January", "February", "March",
                "April", "May", "June",
                "July", "August", "September",
                "October", "November", "December"
        };

        JComboBox<String> monthSelector =
                new JComboBox<>(months);

        monthSelector.setSelectedItem("December");

        monthSelector.setFont(
                new Font("SansSerif", Font.PLAIN, 13)
        );

        monthSelector.setPreferredSize(
                new Dimension(140, 38)
        );

        header.add(titlePanel, BorderLayout.WEST);
        header.add(monthSelector, BorderLayout.EAST);

        return header;
    }


    // ==========================================
    // OVERVIEW SECTION
    // ==========================================

    private JPanel createOverview() {

        JPanel section = new JPanel();

        section.setLayout(
                new BoxLayout(section, BoxLayout.Y_AXIS)
        );

        section.setOpaque(false);

        JLabel title = new JLabel("Monthly Overview");

        title.setFont(
                new Font("Fredoka", Font.BOLD, 20)
        );

        title.setForeground(TEXT);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel cards = new JPanel(
                new GridLayout(1, 4, 12, 0)
        );

        cards.setOpaque(false);

        cards.add(
                createSummaryCard("Total Income", "GH₵4,500")
        );

        cards.add(
                createSummaryCard("Total Expenses", "GH₵2,150")
        );

        cards.add(
                createSummaryCard("Net Savings", "GH₵2,350")
        );

        cards.add(
                createSummaryCard("Budget Used", "65%")
        );

        cards.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 120)
        );

        cards.setAlignmentX(Component.LEFT_ALIGNMENT);

        section.add(title);
        section.add(Box.createVerticalStrut(15));
        section.add(cards);

        return section;
    }


    // ==========================================
    // SUMMARY CARD
    // ==========================================

    private JPanel createSummaryCard(
            String title,
            String value
    ) {

        JPanel card = new JPanel();

        card.setLayout(
                new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(CARD);

        card.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(15, 12, 15, 12)
                )
        );

        JLabel titleLabel = new JLabel(title);

        titleLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        titleLabel.setForeground(MUTED);

        JLabel valueLabel = new JLabel(value);

        valueLabel.setFont(
                new Font("Fredoka", Font.BOLD, 19)
        );

        valueLabel.setForeground(SAGE);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(valueLabel);

        return card;
    }


    // ==========================================
    // INCOME VS EXPENSES
    // ==========================================

    private JPanel createComparisonSection() {

        JPanel section = new JPanel();

        section.setLayout(
                new BoxLayout(section, BoxLayout.Y_AXIS)
        );

        section.setOpaque(false);

        JLabel title = new JLabel(
                "Income vs Expenses"
        );

        title.setFont(
                new Font("Fredoka", Font.BOLD, 20)
        );

        title.setForeground(TEXT);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel chartCard = new JPanel();

        chartCard.setLayout(
                new BorderLayout()
        );

        chartCard.setBackground(CARD);

        chartCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        // Our custom chart
        JPanel chart = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int width = getWidth();
                int height = getHeight();

                int baseY = height - 35;

                // Baseline
                g2.setColor(BORDER);

                g2.drawLine(
                        30, baseY,
                        width - 20, baseY
                );

                // Income bar
                int barWidth = 100;
                int incomeHeight = 170;

                g2.setColor(SAGE);

                g2.fillRoundRect(
                        100,
                        baseY - incomeHeight,
                        barWidth,
                        incomeHeight,
                        15, 15
                );

                // Expenses bar
                int expenseHeight = 82;

                g2.setColor(
                        new Color(215, 170, 125)
                );

                g2.fillRoundRect(
                        260,
                        baseY - expenseHeight,
                        barWidth,
                        expenseHeight,
                        15, 15
                );

                // Labels
                g2.setColor(TEXT);

                g2.setFont(
                        new Font("SansSerif", Font.BOLD, 13)
                );

                g2.drawString(
                        "GH₵4,500",
                        105,
                        baseY - incomeHeight - 10
                );

                g2.drawString(
                        "GH₵2,150",
                        265,
                        baseY - expenseHeight - 10
                );

                g2.setFont(
                        new Font("SansSerif", Font.PLAIN, 13)
                );

                g2.drawString(
                        "Income",
                        125,
                        baseY + 22
                );

                g2.drawString(
                        "Expenses",
                        275,
                        baseY + 22
                );

                g2.dispose();
            }
        };

        chart.setBackground(CARD);

        chart.setPreferredSize(
                new Dimension(450, 260)
        );

        chartCard.add(chart, BorderLayout.CENTER);

        section.add(title);
        section.add(Box.createVerticalStrut(15));
        section.add(chartCard);

        return section;
    }


    // ==========================================
    // SPENDING BREAKDOWN
    // ==========================================

    private JPanel createSpendingSection() {

        JPanel section = new JPanel();

        section.setLayout(
                new BoxLayout(section, BoxLayout.Y_AXIS)
        );

        section.setOpaque(false);

        JLabel title = new JLabel(
                "Spending Breakdown"
        );

        title.setFont(
                new Font("Fredoka", Font.BOLD, 20)
        );

        title.setForeground(TEXT);

        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel breakdownCard = new JPanel();

        breakdownCard.setLayout(
                new BoxLayout(breakdownCard, BoxLayout.Y_AXIS)
        );

        breakdownCard.setBackground(CARD);

        breakdownCard.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDER),
                        new EmptyBorder(20, 20, 20, 20)
                )
        );

        breakdownCard.add(
                createCategoryRow("Food", 600, 2150)
        );

        breakdownCard.add(Box.createVerticalStrut(20));

        breakdownCard.add(
                createCategoryRow("Transport", 300, 2150)
        );

        breakdownCard.add(Box.createVerticalStrut(20));

        breakdownCard.add(
                createCategoryRow("Entertainment", 250, 2150)
        );

        breakdownCard.add(Box.createVerticalStrut(20));

        breakdownCard.add(
                createCategoryRow("Education", 500, 2150)
        );

        breakdownCard.add(Box.createVerticalStrut(20));

        breakdownCard.add(
                createCategoryRow("Other", 500, 2150)
        );

        section.add(title);
        section.add(Box.createVerticalStrut(15));
        section.add(breakdownCard);

        return section;
    }


    // ==========================================
    // CATEGORY ROW
    // ==========================================

    private JPanel createCategoryRow(
            String category,
            double amount,
            double totalExpenses
    ) {

        JPanel row = new JPanel();

        row.setLayout(
                new BoxLayout(row, BoxLayout.Y_AXIS)
        );

        row.setOpaque(false);

        // Calculate spending percentage
        int percentage = (int) (
                (amount / totalExpenses) * 100
        );

        JPanel details = new JPanel(
                new BorderLayout()
        );

        details.setOpaque(false);

        JLabel nameLabel = new JLabel(category);

        nameLabel.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        nameLabel.setForeground(TEXT);

        JLabel amountLabel = new JLabel(
                String.format("GH₵%,.2f", amount)
        );

        amountLabel.setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        amountLabel.setForeground(SAGE);

        details.add(nameLabel, BorderLayout.WEST);
        details.add(amountLabel, BorderLayout.EAST);

        // Progress bar
        JProgressBar progress = new JProgressBar(0, 100);

        progress.setValue(percentage);

        progress.setStringPainted(true);

        progress.setString(percentage + "%");

        progress.setForeground(SAGE);

        progress.setBackground(
                new Color(235, 240, 235)
        );

        progress.setBorderPainted(false);

        progress.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 16)
        );

        row.add(details);
        row.add(Box.createVerticalStrut(8));
        row.add(progress);

        return row;
    }
}
