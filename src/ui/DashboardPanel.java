
package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import components.BackgroundPanel;
import components.SidebarPanel;

public class DashboardPanel extends JPanel {



    public DashboardPanel() {
//BACKGROUND
        BackgroundPanel bg = new BackgroundPanel("src/assets/sageBG.jpg");
        bg.setLayout(new BorderLayout(20, 20));
        bg.setBorder(new EmptyBorder(25, 25, 25, 25));


//DASHBORD PANEL
        setLayout(new BorderLayout(20, 20));

        add(bg, BorderLayout.CENTER);
        bg.add(new SidebarPanel(), BorderLayout.WEST);
       bg.add(createHeader(), BorderLayout.NORTH);
        bg.add(createMainContent(), BorderLayout.CENTER);
    }

    // HEADER
    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel welcome = new JLabel("Welcome to Yesan!!");
        welcome.setFont(new Font("Fredoka", Font.BOLD, 25));

        JLabel subtitle = new JLabel("Money goals");
        subtitle.setFont(new Font("Fredoka", Font.PLAIN, 14));

        JPanel textPanel = new JPanel();
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.setOpaque(false);

        textPanel.add(welcome);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(subtitle);

        header.add(textPanel, BorderLayout.WEST);

        return header;
    }

    // MAIN DASHBOARD CONTENT
    private JScrollPane createMainContent() {

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        // Financial summary cards
        JPanel summaryCards = new JPanel(new GridLayout(2, 2, 15, 15));
        summaryCards.setOpaque(false);

        summaryCards.add(createCard("Current Balance", "GHS 0.00", ColorPalette.SAGE));
        summaryCards.add(createCard("Total Income", "GHS 0.00", Color.YELLOW));
        summaryCards.add(createCard("Total Expenses", "GHS 0.00", ColorPalette.LILAC));
        summaryCards.add(createCard("Savings", "GHS 0.00", ColorPalette.BLUSH));

        content.add(summaryCards);
        content.add(Box.createVerticalStrut(20));

        // Weekly budget and savings goals
        JPanel overview = new JPanel(new GridLayout(1, 2, 15, 15));
        overview.setOpaque(false);

        overview.add(createWeeklyBudget());
        overview.add(createSavingsGoals());

        content.add(overview);
        content.add(Box.createVerticalStrut(20));

        // Recent transactions
        content.add(createRecentTransactions());

        JScrollPane scrollPane = new JScrollPane(content);

        scrollPane.setBorder(null);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        return scrollPane;
    }

    // FINANCIAL SUMMARY CARD
    private JPanel createCard(String title, String amount, Color color) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(color);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(new Font("Serif", Font.BOLD, 24));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(15));
        card.add(amountLabel);

        return card;
    }

    // WEEKLY BUDGET SECTION
    private JPanel createWeeklyBudget() {

        JPanel panel = createSectionPanel("Weekly Budget");

        JLabel budgetInfo = new JLabel("GHS 350.00 spent out of GHS 500.00");
        budgetInfo.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue(70);
        progress.setStringPainted(true);
        progress.setString("70% used");

        JLabel remaining = new JLabel("GHS 150.00 remaining");
        remaining.setFont(new Font("SansSerif", Font.PLAIN, 13));

        panel.add(budgetInfo, BorderLayout.CENTER);
        panel.add(progress, BorderLayout.SOUTH);

        JPanel details = new JPanel(new BorderLayout());
        details.setOpaque(false);
        details.add(remaining, BorderLayout.NORTH);

        panel.add(details, BorderLayout.EAST);

        return panel;
    }

    // SAVINGS GOALS SECTION
    private JPanel createSavingsGoals() {

        JPanel panel = createSectionPanel("Savings Goals");

        JLabel goalName = new JLabel("New Laptop");
        goalName.setFont(new Font("SansSerif", Font.BOLD, 14));

        JLabel goalAmount = new JLabel("GHS 1,200.00 / GHS 2,000.00");
        goalAmount.setFont(new Font("SansSerif", Font.PLAIN, 13));

        JProgressBar progress = new JProgressBar(0, 100);
        progress.setValue(60);
        progress.setStringPainted(true);
        progress.setString("60% complete");

        JPanel details = new JPanel();
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        details.setOpaque(false);

        details.add(goalName);
        details.add(Box.createVerticalStrut(10));
        details.add(goalAmount);
        details.add(Box.createVerticalStrut(10));
        details.add(progress);

        panel.add(details, BorderLayout.CENTER);

        return panel;
    }

    // RECENT TRANSACTIONS SECTION
    private JPanel createRecentTransactions() {

        JPanel panel = createSectionPanel("Recent Transactions");

        JPanel transactions = new JPanel();
        transactions.setLayout(new GridLayout(3, 1, 5, 5));
        transactions.setOpaque(false);

        transactions.add(new JLabel("Food                  - GHS 50.00"));
        transactions.add(new JLabel("Transport          - GHS 20.00"));
        transactions.add(new JLabel("Allowance         + GHS 200.00"));

        panel.add(transactions, BorderLayout.CENTER);

        return panel;
    }

    // REUSABLE SECTION PANEL
    private JPanel createSectionPanel(String title) {

        JPanel panel = new JPanel(new BorderLayout(10, 15));

        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 17));

        panel.add(heading, BorderLayout.NORTH);

        return panel;
    }
}
