package ui;

import javax.swing.*;
import java.awt.*;

public class RegisterPanel extends JPanel{
    public RegisterPanel(MainFrame mainFrame) {

        /*  //main window
        setTitle("Yesan");  //sets title of the window CHANGE FONTS!!!!!!
        setSize(900, 600); //size of window

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //CLoses window

        setLocationRelativeTo(null);*/


        //main panel
        setLayout(new BorderLayout());
        setBackground(ColorPalette.LILAC);

//header for logo
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER)); //creates a new panel using flow layout
        header.setBackground(ColorPalette.BLUSH);

        JLabel logo = new JLabel("Yesan");
        logo.setFont(new Font("Arial", Font.BOLD, 40));  //Font family, style and size CHNAGE FONTDD!!!!

        logo.setForeground(ColorPalette.SAGE);

        header.add(logo); //INSERT YESAN LOGO ‼️‼️‼️‼️‼️

// SIN IN form

        JPanel formPanel = new JPanel(new GridLayout(0, 1, 10, 10));
        formPanel.setPreferredSize(new Dimension(350, 420));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel createNewAccount = new JLabel("Create New Account");
        createNewAccount.setFont(new Font("Fredoka", Font.ITALIC, 25));  //CHANGE FONTSSS!!!!!

        JLabel nameLabel = new JLabel("Full Name: ");
        JTextField nameField = new JTextField();


        JLabel emailLabel = new JLabel("Email Address: ");
        JTextField emailField = new JTextField();  // accepts user input


        JLabel passwordLabel = new JLabel("Password: ");  // accepts user input
        JPasswordField passwordField = new JPasswordField();  // accepts user password

        JLabel confirmLabel = new JLabel("Confirm Your Password");
        JPasswordField confirmField = new JPasswordField();


        JButton registerBTN = new JButton("Sign-Up");
        registerBTN.setBackground(ColorPalette.SAGE);

        JLabel loginLabel = new JLabel("Already Have an Account? Log-In");
        loginLabel.setHorizontalAlignment(JLabel.CENTER);

        //add components to the form

        formPanel.add(createNewAccount);
        formPanel.add(nameLabel);
        formPanel.add(nameField);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(registerBTN);
        formPanel.add(loginLabel);

        //put the whole form in the center of the window

        JPanel centerPlane = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
        centerPlane.setBackground(ColorPalette.LILAC);
        centerPlane.add(formPanel);


        add(header, BorderLayout.NORTH);
        add(centerPlane, BorderLayout.CENTER);

        //action
        loginLabel.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR) //changes cursor to a hand
        );
        loginLabel.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){
                mainFrame.showScreen("LOG-IN");
            }

        });
    }
}
