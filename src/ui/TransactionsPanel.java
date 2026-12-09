
package ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import components.SidebarPanel;

public class TransactionsPanel extends JPanel {

    public TransactionsPanel() {

        setLayout(new BorderLayout(20, 20));

        setBackground(ColorPalette.BACKGROUND);

        setBorder(new EmptyBorder(25, 25, 25, 25));

        add(new SidebarPanel(), BorderLayout.WEST);
        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
    }

    private JPanel createHeader() {

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = new JLabel("Transactions");
        title.setFont(new Font("Fredoka", Font.BOLD, 28));

        JLabel subtitle = new JLabel("Keep track of where your money goes.");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 15));

        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);

        return header;
    }

    private JPanel createMainContent() {

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        JLabel placeholder = new JLabel("Your transactions will appear here.");

        //  transaction
        content.add(createTransactionCard(
                "Food",
                "Girl dinner",
                "Today",
                "GHS 60.00",
                ColorPalette.SAGE
        ));

        content.add(Box.createVerticalStrut(15));

        // another transaction(Placeholders)
        content.add(createTransactionCard(
                "Transport",
                "Uber",
                "Today",
                "GHS 40.00",
                ColorPalette.SAGE
        ));
        content.add(Box.createVerticalStrut(15));


        // another transaction(Placeholders)
        content.add(createTransactionCard(
                "Allowance",
                "Birthday gift",
                "Today",
                "GHS 200.00",
                ColorPalette.SAGE
        ));

//NEW TRANSACTION BTN
        JButton addTransactionBTN = new JButton("New Transaction");
        addTransactionBTN.setFont(new Font("Press Start 2P", Font.BOLD, 14));
        addTransactionBTN.setFocusPainted(false);

        content.add(Box.createVerticalStrut(10));
        content.add(addTransactionBTN);

        addTransactionBTN.addActionListener(e -> showTransactionForm());
        return content;
    }


    //SUMMARY CARDS

    private JPanel createSummaryCard(String title, String amount, Color color) {

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(color);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.PLAIN, 15));

        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(new Font("Serif", Font.BOLD, 24));

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(amountLabel);

        return card;
    }


    //DETAILS PANEL
    private JPanel createTransactionCard(String category, String description, String date, String amount, Color color)
    {
        JPanel card = new JPanel(new BorderLayout(15, 5));

        card.setBackground(ColorPalette.BLUSH);
        card.setBorder(new EmptyBorder(15, 20, 15, 20));

//DETAILS: category and description
        JPanel details = new JPanel();
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));
        details.setOpaque(false);

        JLabel categoryLabel = new JLabel(category);
        categoryLabel.setFont(new Font("SanSerif", Font.BOLD, 15));

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(new Font("SanSerif", Font.PLAIN, 12));

        JLabel dateLabel = new JLabel(date);
        dateLabel.setFont(new Font("SanSerif", Font.PLAIN, 11));

        details.add(categoryLabel);
        details.add(Box.createVerticalStrut(4));
        details.add(descriptionLabel);
        details.add(Box.createVerticalStrut(4));
        details.add(dateLabel);



        // DETAILS: Transaction amount
        JLabel amountLabel = new JLabel(amount);
        amountLabel.setFont(new Font("SanSerif", Font.BOLD, 15));

        card.add(details, BorderLayout.WEST);
        card.add(amountLabel, BorderLayout.EAST);

        return card;

    }

    //TRANSACTION FORM
    private void showTransactionForm(){
        JTextField descriptionField = new JTextField(15);
        JTextField amountField = new JTextField(15);

        String[] types = {"Expense", "Income"};

        JComboBox<String> typeBox = new JComboBox<>(types);  //JComboBoc Creates a dropdown menu containing Strngs with options expense & income

        String[] categories ={"Food", "Transport", "Education", "Entertainment","Shopping", "Other"};

        JComboBox<String> categoryBox = new JComboBox<>(categories);

        JPanel form = new JPanel(new GridLayout(0, 2, 10, 10));

        form.add(new JLabel("Transaction Type: "));
        form.add(typeBox);

        form.add(new JLabel("Category: "));
        form.add(categoryBox);

        form.add(new JLabel("Description: "));
        form.add(descriptionField);

        form.add(new JLabel("Amount(GHS): "));
        form.add(amountField);

        int result = JOptionPane.showConfirmDialog(  //JOptionPane Displays ready-made dialog windows
                this,
                form,
                "Add Neww Transaction",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
                );

        if(result == JOptionPane.OK_OPTION){
            JOptionPane.showMessageDialog(
                    this,
                    "Transaction form submitted! Saving will be implemented later."
                   );
        }
    }
}
