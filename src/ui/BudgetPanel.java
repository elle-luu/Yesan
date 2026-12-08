
package ui;

import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import components.SidebarPanel;

public class BudgetPanel extends JPanel {

    public BudgetPanel() {

        // Add main content to the centre
        setLayout(new BorderLayout(20, 20));

        setBackground(ColorPalette.BACKGROUND);

        setBorder(new EmptyBorder(25, 25, 25, 25));

        add(new SidebarPanel(), BorderLayout.WEST);
        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);

    }

    //header
    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.setOpaque(false);

        JLabel title = new JLabel("My Budgets");
        title.setFont(new Font("Fredoka", Font.BOLD, 28));
        add(title, BorderLayout.NORTH);

        JLabel subtitle = new JLabel("Budget wisely, spend wisely");
        subtitle.setFont(new Font("SanSerif", Font.PLAIN, 15));

        header.add(title);
        header.add(Box.createVerticalStrut(10));
        header.add(subtitle);

        return header;
    }

    // Main content
    private JPanel createMainContent() {

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());



        return mainPanel;
    }



}