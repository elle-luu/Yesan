package ui;
import javax.swing.*;
import java.awt.*;

//color palette



public class LoginPanel extends JPanel {

    public LoginPanel(MainFrame mainframe){
//main window
       /* setTitle("Yesan");  //sets title of the window CHANGE FONTS!!!!!!
        setSize(900, 600); //size of window
        setMinimumSize(new Dimension(900, 600));
        setResizable(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //CLoses window

        setLocationRelativeTo(null);*/


//main panel
        setLayout(new BorderLayout());
        setBackground(ColorPalette.LILAC);


        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER)); //creates a new panel using flow layout
             header.setBackground(ColorPalette.BLUSH);

        JLabel logo = new JLabel("Yesan");
        logo.setFont(new Font("Arial", Font.BOLD, 40));  //Font family, style and size CHNAGE FONTDD!!!!

        logo.setForeground(ColorPalette.SAGE);

        header.add(logo); //INSERT YESAN LOGO ‼️‼️‼️‼️‼️

// LOGIN/SIN IN form

         JPanel formPanel = new JPanel(new GridLayout(0, 1, 10, 10));

        // formPanel.setPreferredSize(new Dimension(350, 420));

        formPanel.setBackground(Color.WHITE);
         formPanel.setBorder(BorderFactory.createEmptyBorder(20,25,20,25));

         JLabel welcome = new JLabel("Welcome to Yesan Budgeting App!!");
         welcome.setFont(new Font("Fredoka", Font.ITALIC, 25));  //CHANGE FONTSSS!!!!!

         JLabel emailLabel = new JLabel ("Email Address: ");
         JTextField emailField = new JTextField();  // accepts user input

         JLabel passwordLabel = new JLabel("Password: ");  // accepts user input
         JPasswordField passwordField = new JPasswordField();  // accepts user password

        JLabel forgotPasswordLabel = new JLabel("Forgot Password? click here");
        forgotPasswordLabel.setHorizontalAlignment(JLabel.CENTER);
        // click listener for forgot password

        forgotPasswordLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgotPasswordLabel.addMouseListener(new java.awt.event.MouseAdapter(){
            public void mouseClicked(java.awt.event.MouseEvent e){
                mainframe.showScreen("FORGOT PASSWORD");
            }

        });

        JButton loginBTN = new JButton("Log In");
        loginBTN.setBackground(ColorPalette.SAGE);

        JLabel registerLabel = new JLabel("No account? Create new account");
        registerLabel.setHorizontalAlignment(JLabel.CENTER);
        //click listener for register label

        registerLabel.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        registerLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) {
                mainframe.showScreen("SIGN-IN");
            }
        });

        //add components to the form

        formPanel.add(welcome);
        formPanel.add(emailLabel);
        formPanel.add(emailField);
        formPanel.add(passwordLabel);
        formPanel.add(passwordField);
        formPanel.add(forgotPasswordLabel);
        formPanel.add(loginBTN);
        formPanel.add(registerLabel);

        //put the whole form in the center of the window

        JPanel centerPlane = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
                 centerPlane.setBackground(ColorPalette.LILAC);
                 centerPlane.add(formPanel);


                 add(header, BorderLayout.NORTH);
                 add(centerPlane, BorderLayout.CENTER);

    }
}
