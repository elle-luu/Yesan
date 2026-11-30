package ui;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;

    public MainFrame(){
        setTitle("Yesan");
        setSize(900, 600);;
        setMinimumSize(new Dimension(700, 500));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(new LoginPanel(), "LOG-IN");
        mainPanel.add(new RegisterPanel(), "SIGN-IN");

        add(mainPanel);
        cardLayout.show(mainPanel, "LOG-IN");
        setVisible(true);

    }

    public void showScreen(String screenName){
        cardLayout.show(mainPanel, screenName);
    }
}
