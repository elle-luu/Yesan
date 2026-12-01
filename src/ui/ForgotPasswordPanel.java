package ui;
import javax.swing.*;
import java.awt.*;

public class ForgotPasswordPanel extends JPanel {
      public ForgotPasswordPanel(MainFrame mainFrame){

          setLayout(new BorderLayout());
          setBackground(ColorPalette.LILAC);
//header

          JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER));
          header.setBackground(ColorPalette.BLUSH);

          JLabel logo = new JLabel("Yesan");
          logo.setFont(new Font("Fredoka", Font.BOLD, 40));
          logo.setForeground(ColorPalette.SAGE);

          header.add(logo);

//form

          JPanel formPanel = new JPanel(new GridLayout(0, 1, 10,10));
          formPanel.setBackground(Color.white);
          formPanel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

          JLabel title = new JLabel("Forgot Password?");
          title.setFont(new Font("Fredoka", Font.BOLD, 24));

          JLabel instruction = new JLabel("Enter your email to reset your password.");

          JLabel emailLabel = new JLabel("Email Address: ");
          JTextField emailField = new JTextField();

          JButton resetBTN = new JButton("Reset Password");
          resetBTN.setBackground(ColorPalette.SAGE);

          JLabel loginLabel = new JLabel("Back to Log-In");
          loginLabel.setHorizontalAlignment(JLabel.CENTER);

          formPanel.add(title);
          formPanel.add(instruction);
          formPanel.add(emailLabel);
          formPanel.add(emailField);
          formPanel.add(resetBTN);
          formPanel.add(loginLabel);
// Center everything

          JPanel centerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 30));
          centerPanel.setBackground(ColorPalette.LILAC);
          centerPanel.add(formPanel);

          add(header, BorderLayout.NORTH);
          add(centerPanel, BorderLayout.CENTER);

          loginLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
          loginLabel.addMouseListener(new java.awt.event.MouseAdapter(){
              public void mouseClicked(java.awt.event.MouseEvent e){
                  mainFrame.showScreen("LOG-IN");
              }

          });









      }


}

