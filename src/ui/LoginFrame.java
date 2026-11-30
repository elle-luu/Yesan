package ui;
import javax.swing.*;
import java.awt.*;

//color palette



public class LoginFrame extends JFrame {

    public LoginFrame (){
//main window
        setTitle("Yesan");  //sets title of the window
        setSize(900, 600); //size of window

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //CLoses window

        setLocationRelativeTo(null);
//main panel
        JPanel mainPanel = new JPanel(new BorderLayout()); //creates a new panel using border layout
        mainPanel.setBackground(ColorPalette.LILAC);


        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER)); //creates a new panel using flow layout
             header.setBackground(ColorPalette.BLUSH);

        JLabel logo = new JLabel("Yesan");
        logo.setFont(new Font("Arial", Font.BOLD, 40));  //Font family, style and size

        logo.setForeground(ColorPalette.SAGE);

        header.add(logo); //INSERT YESAN LOGO ‼️‼️‼️‼️‼️

// LOGIN/SIN IN form

         JPanel formPanel = new JPanel(new GridLayout(0,1,10,10));
         formPanel.setPreferredSize(new Dimension(350, 300));
         formPanel.setBackground(Color.WHITE);
         formPanel.setBorder(BorderFactory.createEmptyBorder(25,30,25,30));

         JLabel welcome = new JLabel("Welcome to Yesan Budgeting App!!");
         welcome.setFont(new Font("Fredoka", Font.ITALIC, 25));

         JLabel emailLabel = new JLabel ("Email Address: ");
         JTextField emailField = new JTextField();  // accepts user input

         JLabel passwordLabel = new JLabel("Password: ");  // accepts user input
         JPasswordField passwordField = new JPasswordField();  // accepts user password

        JButton loginBTN = new JButton("Log In");
        loginBTN.setBackground(ColorPalette.SAGE);

        JLabel registerLabel = new JLabel("No account? Create new account");
        registerLabel.setHorizontalAlignment(JLabel.CENTER);

        //add components to the form

        formPanel.add(welcome);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(loginBTN);
        formPanel.add(registerLabel);

        //put the whole form in the center of the window

        JPanel centerPlane = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 50));
                 centerPlane.setBackground(ColorPalette.LILAC);
                 centerPlane.add(formPanel);


                 mainPanel.add(header, BorderLayout.NORTH);
                 mainPanel.add(centerPlane, BorderLayout.CENTER);

                 add(mainPanel);

setVisible(true);

    }
}
