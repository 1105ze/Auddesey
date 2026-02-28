/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

/**
 *
 * @author ACER
 */

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.*;
import javax.swing.*;


/**
 *
 * @author saman
 */
public class WelcomePage extends JFrame implements ActionListener {
    // Variables for admin login
    JFrame adminLoginFrame;
    JButton adminButton;
    JButton guestButton;
    
    JButton adminEnterButton;
    JButton adminBackButton;
    
    JLabel welcomeLabel;
    JLabel userLabel;
    JLabel passwordLabel;
    
    JTextField adminUsernameField;
    JPasswordField adminPasswordField; 
 
    // Variables for guest login
    JTextField guestUsernameField;
    JPasswordField guestPasswordField; 
    
    JFrame guestLoginFrame;
    JButton guestEnterButton;
    JButton guestBackButton;
    JButton guestCreateButton;
    
    JRadioButton adminShowPassword;
    JRadioButton guestShowPassword;
    JRadioButton guestCreateShowPassword;
    
    JLabel guestWelcomeLabel;
    JLabel guestUserLabel;
    JLabel guestPasswordLabel;
    
    // Correct usernames and passwords
    String correctAdminUsername = "admin";
    String correctAdminPassword = "admin123";
    String correctGuestUsername = "guest";
    String correctGuestPassword = "guest123";
    
    // Variables for creating a new account
    JFrame createLoginFrame;
    JButton createEnterButton;
    JButton createBackButton;
    JButton createResetButton;
    
    JLabel createUserLabel;
    JLabel createPasswordLabel;
    JLabel createConfirmPasswordLabel;
    JLabel createWelcomeLabel;
    
    // Variables for user data
    static JTextField createUsernameField;
    static JPasswordField createPasswordField; 
    static JPasswordField createConfirmPasswordField;
    
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<String> passwords = new ArrayList<>();
    
    static String password;
    static String loginName="";
    
    ImageIcon showimage = new ImageIcon("show.jpg");
    Image showimage1 = showimage.getImage().getScaledInstance(30,25,Image.SCALE_SMOOTH);

    ImageIcon donshowimage = new ImageIcon("donshow.jpg");
    Image donshowimage1 = donshowimage.getImage().getScaledInstance(30,25,Image.SCALE_SMOOTH);
    
    WelcomePage(){
    // Setting up the welcome page
    ImageIcon image = new ImageIcon("welcomebackground.jpg");
    JLabel welcomeLabel= new JLabel();
    welcomeLabel.setIcon(image);
    welcomeLabel.setIconTextGap(-105);
    welcomeLabel.setHorizontalTextPosition(JLabel.CENTER);
    welcomeLabel.setVerticalTextPosition(JLabel.TOP);
    welcomeLabel.setBounds(0, 0, 900,600 );
    
    welcomeLabel.setText(" W E L C O M E ! ");
    welcomeLabel.setForeground(Color.WHITE);
    welcomeLabel.setFont(new Font("Jokerman",Font.BOLD, 60));
    
    JLabel titleLabel2 = new JLabel(" -Protecting Our Planet, Preserving Our Future: SDG 13- ");  
    titleLabel2.setFont(new Font("MV Boli",Font.PLAIN,20) );
    titleLabel2.setForeground(Color.WHITE);
    titleLabel2.setBounds(120,100,900,60);
    
    titleLabel2.setVisible(true);
    
    // Initializing buttons and their actions
    adminButton = new JButton("Admin");
    adminButton.setBounds(500, 400, 100, 40);
    adminButton.setFocusable(false);
    adminButton.addActionListener(this);
    
    guestButton = new JButton("Guest");
    guestButton.setBounds(200, 400, 100, 40);
    guestButton.setFocusable(false);
    guestButton.addActionListener(this);
    
    this.setTitle("Welcome Page");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setResizable(false);
    this.setLayout(null);
    this.setVisible(true);
    //this.setIconImage(image.getImage());
    this.add(welcomeLabel);
    this.setLocationRelativeTo(null);
    welcomeLabel.add(titleLabel2);
  
    welcomeLabel.add(adminButton);
    welcomeLabel.add(guestButton);  
    adminButton.setFont(new Font("Italic",Font.BOLD,15));
    adminButton.setBackground(Color.white);
    guestButton.setBackground(Color.white);
    guestButton.setFont(new Font("Italic",Font.BOLD,15)); 
    }

    void adminlogin(){
        // Setting up the admin login page
    ImageIcon image = new ImageIcon("welcomebackground.jpg");
    JLabel adminlogin= new JLabel();
    adminlogin.setIcon(image);
    adminlogin.setIconTextGap(-105);
    adminlogin.setHorizontalTextPosition(JLabel.CENTER);
    adminlogin.setVerticalTextPosition(JLabel.TOP);
    adminlogin.setBounds(0, 0, 900,600 );
  
    adminLoginFrame = new JFrame();
    
    adminShowPassword = new JRadioButton();
    adminShowPassword.addActionListener(this);
    adminShowPassword.setBounds(505,241,40,28);
    adminShowPassword.setIcon(new ImageIcon(donshowimage1));
    
    // Initializing buttons and their actions
    adminEnterButton = new JButton("Enter");
    adminEnterButton.setBounds(400, 350, 100, 30);
    adminEnterButton.setFocusable(false);
    adminEnterButton.addActionListener(this);
    adminEnterButton.setBackground(Color.white);
    
    adminBackButton = new JButton("Back");
    adminBackButton.setBackground(Color.white);
    adminBackButton.setBounds(120, 350, 100, 30);   
    adminBackButton.setFocusable(false);
    adminBackButton.addActionListener(this);
    
    welcomeLabel = new JLabel();
    welcomeLabel.setText("Sign in to your account :");
    welcomeLabel.setBounds(25, 60, 300, 70);
    welcomeLabel.setForeground(Color.WHITE);
    welcomeLabel.setFont(new Font("Italic",Font.BOLD, 25));
    
    userLabel = new JLabel();
    userLabel.setText("Username :");
    userLabel.setBounds(120, 160, 75, 50);
    userLabel.setForeground(Color.WHITE);
    userLabel.setFont(new Font("Italic",Font.BOLD, 13));
    
    passwordLabel = new JLabel();
    passwordLabel.setText("Password :");
    passwordLabel.setBounds(120, 230, 75, 50);
    passwordLabel.setForeground(Color.WHITE);
    passwordLabel.setFont(new Font("Italic",Font.BOLD, 13));
    
    adminUsernameField = new JTextField("");
    adminUsernameField.setBounds(200, 170,300, 30);
    
    adminPasswordField = new JPasswordField("");
    adminPasswordField.setBounds(200, 240,300, 30);
    //adminPasswordField.setEchoChar((char) 0);
     
    adminLoginFrame.setTitle("Admin Login Page");
    adminLoginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    adminLoginFrame.setSize(800,600);
    adminLoginFrame.setResizable(false);
    adminLoginFrame.setLayout(null);
    adminLoginFrame.setVisible(true);
    adminLoginFrame.add(adminEnterButton);
    adminLoginFrame.add(adminBackButton);
    adminLoginFrame.add(adminlogin);
    adminLoginFrame.setLocationRelativeTo(null);

    adminlogin.add(userLabel);
    adminlogin.add(passwordLabel);
    adminlogin.add(adminUsernameField);
    adminlogin.add(adminPasswordField);
    adminlogin.add(adminShowPassword);
    adminlogin.add(welcomeLabel); 
    }
    
    void guestLogin(){
    // Setting up the guest login page
    ImageIcon image = new ImageIcon("welcomebackground.jpg");
    JLabel guestLogin= new JLabel();
    guestLogin.setIcon(image);
    guestLogin.setIconTextGap(-105);
    guestLogin.setHorizontalTextPosition(JLabel.CENTER);
    guestLogin.setVerticalTextPosition(JLabel.TOP);
    guestLogin.setBounds(0, 0, 900,600 );
    
    guestShowPassword = new JRadioButton();
    guestShowPassword.addActionListener(this);
    guestShowPassword.setBounds(505,241,40,28);
    guestShowPassword.setIcon(new ImageIcon(donshowimage1));
    
    guestLoginFrame = new JFrame();
    // Initializing buttons and their actions
    guestEnterButton = new JButton("Enter");
    guestEnterButton.setBackground(Color.white);
    guestEnterButton.setBounds(400, 350, 100, 30);
    guestEnterButton.setFocusable(false);
    guestEnterButton.addActionListener(this);
 
    guestBackButton = new JButton("Back");
    guestBackButton.setBackground(Color.white);
    guestBackButton.setBounds(120, 350, 100, 30);   
    guestBackButton.setFocusable(false);
    guestBackButton.addActionListener(this);
    
    guestCreateButton = new JButton("Create an account");
    guestCreateButton.setBackground(Color.white);
    guestCreateButton.setBounds(240, 350, 138, 30);   
    guestCreateButton.setFocusable(false);
    guestCreateButton.addActionListener(this);
    
    guestWelcomeLabel = new JLabel("Sign in to your account :");
    guestWelcomeLabel.setBounds(25, 60, 300, 70);
    guestWelcomeLabel.setForeground(Color.WHITE);
    guestWelcomeLabel.setFont(new Font("Italic",Font.BOLD, 25));
    
    guestUserLabel = new JLabel("Username :");
    guestUserLabel.setBounds(120, 160, 75, 50);
    guestUserLabel.setForeground(Color.WHITE);
    guestUserLabel.setFont(new Font("Italic",Font.BOLD, 13));

    guestPasswordLabel = new JLabel("Password :");
    guestPasswordLabel.setBounds(120, 230, 75, 50);
    guestPasswordLabel.setForeground(Color.WHITE);
    guestPasswordLabel.setFont(new Font("Italic",Font.BOLD, 13));
    
    guestUsernameField = new JTextField("");
    guestUsernameField.setBounds(200, 170,300, 30);
    
    guestPasswordField = new JPasswordField("");
    guestPasswordField.setBounds(200, 240,300, 30);
    
    guestLoginFrame.setTitle("User Login Page");
    guestLoginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    guestLoginFrame.setSize(800,600);
    guestLoginFrame.setResizable(false);
    guestLoginFrame.setLayout(null);
    guestLoginFrame.setVisible(true);
    guestLoginFrame.setLocationRelativeTo(null);
 
    guestLoginFrame.add(guestEnterButton);
    guestLoginFrame.add(guestBackButton);
    guestLoginFrame.add(guestCreateButton);
    guestLoginFrame.add(guestWelcomeLabel);
    guestLoginFrame.add(guestUserLabel);
    guestLoginFrame.add(guestPasswordLabel);
    guestLoginFrame.add(guestUsernameField);
    guestLoginFrame.add(guestPasswordField); 
    guestLoginFrame.add(guestShowPassword);
    guestLoginFrame.add(guestLogin);  
    }
    
    void createLogin(){
    // Setting up the create account page
    ImageIcon image = new ImageIcon("welcomebackground.jpg");
    JLabel createLogin= new JLabel();
    createLogin.setIcon(image);
    createLogin.setIconTextGap(-105);
    createLogin.setHorizontalTextPosition(JLabel.CENTER);
    createLogin.setVerticalTextPosition(JLabel.TOP);
    createLogin.setBounds(0, 0, 800,600 );
    createLoginFrame = new JFrame("Create Account");
    
    guestCreateShowPassword = new JRadioButton();
    guestCreateShowPassword.addActionListener(this);
    guestCreateShowPassword.setBounds(505,250,40,28);
    guestCreateShowPassword.setIcon(new ImageIcon(donshowimage1));
    
    // Initializing buttons and their actions
    createBackButton = new JButton("Back"); 
    createBackButton.setBackground(Color.white);
    createBackButton.setBounds(120, 350, 100, 30);   
    createBackButton.setFocusable(false);
    createBackButton.addActionListener(this);
    
    createEnterButton = new JButton("Enter"); 
    createEnterButton.setBackground(Color.white);
    createEnterButton.setBounds(400, 350, 100, 30);
    createEnterButton.setFocusable(false);
    createEnterButton.addActionListener(this);
    
    createResetButton = new JButton("Reset");
    createResetButton.setBackground(Color.white);
    createResetButton.setBounds(260, 350, 100, 30);
    createResetButton.setFocusable(false);
    createResetButton.addActionListener(this);
    
    createWelcomeLabel = new JLabel("Create New Account :");
    createWelcomeLabel.setBounds(25, 60, 300, 70);
    createWelcomeLabel.setForeground(Color.WHITE);
    createWelcomeLabel.setFont(new Font("Italic",Font.BOLD, 25));
    
    createUserLabel = new JLabel();
    createUserLabel.setText("Username :");
    createUserLabel.setBounds(100, 140, 75, 50);
    createUserLabel.setForeground(Color.WHITE);
    createUserLabel.setFont(new Font("Italic",Font.BOLD, 13));
    
    createPasswordLabel = new JLabel();
    createPasswordLabel.setText("Password :");
    createPasswordLabel.setBounds(100, 190, 75, 50);
    createPasswordLabel.setForeground(Color.WHITE);
    createPasswordLabel.setFont(new Font("Italic",Font.BOLD, 13));
    
    createConfirmPasswordLabel = new JLabel();
    createConfirmPasswordLabel.setText("Confirm Password :");
    createConfirmPasswordLabel.setBounds(75, 240, 150, 50);
    createConfirmPasswordLabel.setForeground(Color.WHITE);
    createConfirmPasswordLabel.setFont(new Font("Italic",Font.BOLD, 13));
        
    createUsernameField = new JTextField();
    createUsernameField.setBounds(200, 150,300, 30);
    
    createPasswordField = new JPasswordField();
    createPasswordField.setBounds(200, 200,300, 30);
    
    createConfirmPasswordField = new JPasswordField();
    createConfirmPasswordField.setBounds(200, 250,300, 30);
    
    createLoginFrame.setTitle("Create Login Page");
    
    createLoginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    createLoginFrame.setSize(800,600);
    createLoginFrame.setResizable(false);
    createLoginFrame.setLayout(null);
    createLoginFrame.setVisible(true);
    createLoginFrame.setLocationRelativeTo(null);

    createLoginFrame.add(createBackButton);
    createLoginFrame.add(createEnterButton);
    createLoginFrame.add(createUsernameField);
    createLoginFrame.add(createPasswordField);
    createLoginFrame.add(createConfirmPasswordField);
    createLoginFrame.add(createWelcomeLabel);
    createLoginFrame.add(createUserLabel);
    createLoginFrame.add(createPasswordLabel);
    createLoginFrame.add(createConfirmPasswordLabel);
    createLoginFrame.add(createResetButton);
    createLoginFrame.add(guestCreateShowPassword);
    createLoginFrame.add(createLogin);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        // Handling button actions
        if(e.getSource()== adminButton){
           // Admin button clicked, show admin login page
           adminlogin();
           this.dispose(); // Close the current welcome page
        }
        
        if(e.getSource()==adminEnterButton){
             // Admin login button clicked, validate and proceed
            if(adminUsernameField.getText().isBlank() || adminPasswordField.getText().isBlank()){
                JOptionPane.showMessageDialog(null, "Username and password cannot be blank. Please enter again.", "Error ", JOptionPane.ERROR_MESSAGE);
            } else if (!adminUsernameField.getText().equals(correctAdminUsername) || !adminPasswordField.getText().equals(correctAdminPassword)){
                JOptionPane.showMessageDialog(null, "Incorrect username or password. Please enter again.", "Error ", JOptionPane.ERROR_MESSAGE);
            } else {
            adminLoginFrame.dispose();
            new HomePage();
            }
            adminUsernameField.setText("");
            adminPasswordField.setText("");
        }
        
        if(e.getSource()==adminBackButton){
            // Back button in admin login page clicked, go back to welcome page
            new WelcomePage();
            adminLoginFrame.dispose();
        }
        if (e.getSource() == adminShowPassword) {
            if (adminShowPassword.isSelected()) {
            // If the checkbox is selected, show the password
            adminPasswordField.setEchoChar((char) 0);
            adminShowPassword.setIcon(new ImageIcon(showimage1));
            } else {
            // If the checkbox is not selected, hide the password with an echo character (e.g., '*')
            adminPasswordField.setEchoChar('*');
            adminShowPassword.setIcon(new ImageIcon(donshowimage1));
            }
        }
        
        if(e.getSource()== guestButton){
            // Guest button clicked, show guest login page
            guestLogin();
            this.dispose();// Close the current welcome page
        }
        
        if(e.getSource()==guestCreateButton){
            // Create account button in guest login page clicked, show create account page
            createLogin();
            guestLoginFrame.dispose();
        }
        
        if(e.getSource()==createBackButton){
            // Back button in create account page clicked, go back to guest login page
            guestLogin();
            createLoginFrame.dispose();
        }
        
        if(e.getSource()==createEnterButton){
            char[] passwordChar = createPasswordField.getPassword();
            char[] passwordChar2 = createConfirmPasswordField.getPassword();
            password = new String(passwordChar);
            String password2 = new String(passwordChar2);
            if(password.isBlank() || createUsernameField.getText().isBlank() || password.isBlank()){
            JOptionPane.showMessageDialog(null, "Username and password cannot be blank. Please enter again.", "Error ", JOptionPane.ERROR_MESSAGE);
            } else if (!password.equals(password2)){
            JOptionPane.showMessageDialog(null, "Password is not equal to the comfirm password. Please enter again.", "Error ", JOptionPane.ERROR_MESSAGE);
            } else if(names.contains(createUsernameField.getText()) && passwords.contains(password)){
            JOptionPane.showMessageDialog(null, "Account is already create. Please enter again.", "Error ", JOptionPane.ERROR_MESSAGE);     
            }
            else {
            createLoginFrame.dispose();
            guestLogin(); 
            names.add(createUsernameField.getText());
            passwords.add(password);
            }
            guestUsernameField.setText("");
            guestPasswordField.setText("");
        }
        
        if(e.getSource()==createResetButton){
            //Clear up all the fields
            createUsernameField.setText("");
            createPasswordField.setText("");
            createConfirmPasswordField.setText("");
        }
        
        if (e.getSource() == guestCreateShowPassword) {
            if (guestCreateShowPassword.isSelected()) {
            // If the checkbox is selected, show the password
            createPasswordField.setEchoChar((char) 0);
            createConfirmPasswordField.setEchoChar((char) 0);
            guestCreateShowPassword.setIcon(new ImageIcon(showimage1));
            } else {
            // If the checkbox is not selected, hide the password with an echo character (e.g., '*')
            createPasswordField.setEchoChar('*');
            createConfirmPasswordField.setEchoChar('*');
            guestCreateShowPassword.setIcon(new ImageIcon(donshowimage1));
            }
        }
                
        if(e.getSource()==guestEnterButton){
        loginName = guestUsernameField.getText();
        char[] passwordChar = guestPasswordField.getPassword();
        password = new String(passwordChar);
            // Error for invalid Usernames or Passwords
        if(names.contains(guestUsernameField.getText()) && passwords.contains(password)){
            boolean abc = false;
            for(int i=0; i<names.size();i++){
                if(password.equals(passwords.get(i)) && guestUsernameField.getText().equals(names.get(i))){
                    guestLoginFrame.dispose();
                    new guestHomePage(); 
                    abc = true;
                }
            }
            if(!(abc)){
                    JOptionPane.showMessageDialog(null, "Incorrect username or password. Please enter again.", "Error ", JOptionPane.ERROR_MESSAGE);       
            }
        }
        else if(guestUsernameField.getText().equals(correctGuestUsername) &&password.equals(correctGuestPassword)){
                guestLoginFrame.dispose();
                new guestHomePage();  
        }else{
            JOptionPane.showMessageDialog(null, "Incorrect username or password. Please enter again.", "Error ", JOptionPane.ERROR_MESSAGE);
            guestUsernameField.setText("");
            guestPasswordField.setText("");
        }
        }
        if(e.getSource()==guestBackButton){
           new WelcomePage();
           guestLoginFrame.dispose();
        }
        if (e.getSource() == guestShowPassword) {
            if (guestShowPassword.isSelected()) {
            // If the checkbox is selected, show the password
            guestPasswordField.setEchoChar((char) 0);
            guestShowPassword.setIcon(new ImageIcon(showimage1));
            } else {
            // If the checkbox is not selected, hide the password with an echo character (e.g., '*')
            guestPasswordField.setEchoChar('*');
            guestShowPassword.setIcon(new ImageIcon(donshowimage1));
            }
        }
    }
}