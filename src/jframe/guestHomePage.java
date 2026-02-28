/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

public class guestHomePage extends JFrame implements ActionListener {
    JButton logoutButton;
    JLabel label1;
    JRadioButton articlePageButton;
    JRadioButton newsPageButton;
    JRadioButton policyUpdateButton;
    JRadioButton quizPageButton;
    JRadioButton feedbackPageButton;
    JRadioButton shareInfoButton;
    
    ArrayList<JRadioButton> radioButton = new ArrayList<>();
    
    JLabel homeLabel = new JLabel();
    
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenu searchimage;
    JMenuItem home;
    JMenuItem aboutUs;
    JMenuItem LogOut;
    
    JTextField searchBar;
    JPanel searchPanel;

    ArrayList<JButton> buttonList;
    
    JButton button1;
    JButton button2;
    JButton button3;
    JButton button4;
    JButton button5;
    JButton button6;
    
    guestHomePage(){
      
    ImageIcon image = new ImageIcon("background.jpg");
    homeLabel.setIcon(image);
    homeLabel.setVisible(true);
    homeLabel.setIconTextGap(-105);    
    homeLabel.setHorizontalTextPosition(JLabel.CENTER);
    homeLabel.setVerticalTextPosition(JLabel.TOP);
    homeLabel.setBounds(0,-50,800,600);
     
    // Creating menu bar
    JMenuBar menuBar = new JMenuBar();
    menuBar.setBackground(Color.white);
     
    JMenu homeMenu= new JMenu("Home");
    homeMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));
     
    JMenu aboutusMenu = new JMenu("About Us");
    aboutusMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));
    
    JMenu logoutMenu = new JMenu("LogOut");
    logoutMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));
    
    JMenu searchimage = new JMenu();
    ImageIcon searchicon = new ImageIcon("searchicon.jpg");
    Image searchicon1 = searchicon.getImage();
    Image searchicon2 =  searchicon1.getScaledInstance(20, 20,Image.SCALE_SMOOTH);
    searchimage.setIcon(new ImageIcon(searchicon2));
     
    searchBar = new JTextField();
    searchBar.setPreferredSize(new Dimension(300,30));
     
    menuBar.setLayout(new FlowLayout());
    menuBar.add(homeMenu);
    menuBar.add(aboutusMenu);
    menuBar.add(logoutMenu);
    menuBar.add(searchimage);
    menuBar.add(searchBar);
 
    // Initializing menu items
    home = new JMenuItem("Home");
    home.addActionListener(this);
    home.setFont(new Font("MV Boli",Font.PLAIN, 16));
    homeMenu.add(home);
     
    aboutUs = new JMenuItem("About Us");
    aboutUs.addActionListener(this);
    aboutUs.setFont(new Font("MV Boli",Font.PLAIN, 17));
    aboutusMenu.add(aboutUs);
     
    LogOut = new JMenuItem("Log Out");
    LogOut.addActionListener(this);
    LogOut.setFont(new Font("MV Boli",Font.PLAIN, 15));
    logoutMenu.add(LogOut);
    
    // Initializing UI components
    label1 = new JLabel();
    label1.setText("WELCOME, " + WelcomePage.loginName + "!");
    label1.setForeground(Color.white);
    label1.setFont(new Font("MV Boli",Font.BOLD, 40));
    label1.setBounds(200, 20, 400, 100);
     
    logoutButton = new JButton();
    logoutButton.setText("Log Out");
    logoutButton.setFocusable(false);
    logoutButton.setBounds(370, 450, 80, 25);
    logoutButton.setBackground(Color.WHITE);
    logoutButton.setOpaque(true);
    logoutButton.addActionListener(this);
     
    articlePageButton = new JRadioButton("Articles about");
    newsPageButton = new JRadioButton("Latest news");
    policyUpdateButton = new JRadioButton("Government policies updates");
    quizPageButton = new JRadioButton("Quiz");
    feedbackPageButton = new JRadioButton("Feedbacks");
    shareInfoButton = new JRadioButton("Comment");
    
    radioButton.add(articlePageButton);
    radioButton.add(newsPageButton);
    radioButton.add(policyUpdateButton);
    radioButton.add(quizPageButton);
    radioButton.add(feedbackPageButton);
    radioButton.add(shareInfoButton);
    
    for(int i=0; i<radioButton.size(); i++){
        radioButton.get(i).setForeground(Color.white);
        radioButton.get(i).setFont(new Font("MV Boli",Font.PLAIN, 25));
        radioButton.get(i).setBounds(250, 130 + i*50, 400, 30);
        radioButton.get(i).setFocusable(false);
        radioButton.get(i).addActionListener(this);
        radioButton.get(i).setContentAreaFilled(false);
        radioButton.get(i).setForeground(Color.white);
    }
    
    searchPanel = new JPanel(new GridLayout(6,0));
    searchPanel.setBackground(Color.WHITE);
    searchPanel.setBounds(420, 0, 300, 300);
    searchPanel.setVisible(false);
   
    buttonList = new ArrayList<>();
    button1 = new JButton("Article");
    button2 = new JButton("News");
    button3 = new JButton("Government Policies");
    button4 = new JButton("Quiz");
    button5 = new JButton("Feedback");
    button6 = new JButton("Log Out");
    
    button1.setBackground(Color.white);
    button2.setBackground(new Color(0xD6, 0xF5, 0xD6));
    button3.setBackground(Color.white);
    button4.setBackground(new Color(0xD6, 0xF5, 0xD6));
    button5.setBackground(Color.white);
    button6.setBackground(new Color(0xD6, 0xF5, 0xD6));
    
    buttonList.add(button1);
    buttonList.add(button2);
    buttonList.add(button3);
    buttonList.add(button4);
    buttonList.add(button5);
    buttonList.add(button6);
    
    for(int i=0; i<buttonList.size(); i++){
    buttonList.get(i).addActionListener(this);
    searchPanel.add(buttonList.get(i));
    searchPanel.repaint();
    }
    searchEngine();
            
    this.setTitle("Home Page");
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setSize(800,600);
    this.setResizable(false);
    this.setLayout(null);
    this.setVisible(true);
    this.setLocationRelativeTo(null);
    this.setJMenuBar(menuBar);
    this.add(label1);
    for(JRadioButton radiobutton : radioButton){
        this.add(radiobutton);
    }
    this.add(searchPanel);
    this.add(homeLabel); 
    this.add(logoutButton);
    }
    
    void searchEngine(){
        searchBar.addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {
            searchPanel.setVisible(true);
            guestHomePage.this.repaint();
            }

            @Override
            public void keyPressed(KeyEvent e) {  
            }

            @Override
            public void keyReleased(KeyEvent e) {
            searchPanel.setVisible(true);
            guestHomePage.this.repaint();
            if(searchBar.getText().isEmpty()){
                searchPanel.setVisible(false);  
                    for(int i=0; i<buttonList.size(); i++){
                        searchPanel.add(buttonList.get(i));
                        searchPanel.repaint();
                    }
            }
            String searchText = searchBar.getText();
            updateSearchResults(searchText);
            }
        });
    }
    
    void updateSearchResults(String searchText) {
    for(int i = 0; i<buttonList.size(); i++){
        if (buttonList.get(i).getText().toLowerCase().contains(searchText)){
            searchPanel.add(buttonList.get(i));
            searchPanel.revalidate();
            searchPanel.repaint();
        }else{
            searchPanel.remove(buttonList.get(i));
            searchPanel.repaint();
        }
    }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==articlePageButton || e.getSource()==button1){
            new articlePage();
            this.dispose();
        }
        if(e.getSource()==newsPageButton || e.getSource()==button2){
            new NewsPage();
          this.dispose();
        };
        if(e.getSource()==policyUpdateButton || e.getSource()==button3){
            new governmentPoliciesUpdatePage();
            this.dispose();
        }
        if(e.getSource()==quizPageButton || e.getSource()==button4){
            new QuizPage();
            this.dispose();
        }
        if(e.getSource()==feedbackPageButton || e.getSource()==button5){
            new feedbackPage();
            this.dispose();
        }
        if(e.getSource()==shareInfoButton){
            try {
                new shareInfo();
            } catch (IOException ex) {
                Logger.getLogger(guestHomePage.class.getName()).log(Level.SEVERE, null, ex);
            }
            this.dispose();
        }
        if(e.getSource()==logoutButton){
            WelcomePage welcomePage = new WelcomePage();
            this.dispose();
        }
        if(e.getSource()==home){
           new guestHomePage();
           this.dispose();
        }
        if(e.getSource()==aboutUs){
           aboutus();
           this.dispose();
        }
        if(e.getSource()==LogOut || e.getSource()==button6){
           new WelcomePage();
           this.dispose();
        }
    }

    void aboutus(){
        JFrame aboutus = new JFrame("About Us");
        
        ImageIcon icon = new ImageIcon("");
        JTextArea textArea = new JTextArea();
        textArea.setText("    Our mission is to enhance education, awareness and capacity building in the critical areas of climate change."
                + "This platform aims to provide accessible and user-friendly resources, empowering individuals and communities with the knowledge"
                + " and skills necessary for active participation in climate change.");
        textArea.setFont(new Font("MV Boli",Font.PLAIN,16));
        textArea.setBounds(200,250,400,300);
        textArea.setEditable(false);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(new Color(0, 0, 0, 0));
        textArea.setForeground(Color.white);
        
        JLabel titleLabel = new JLabel("About Us");
        titleLabel.setFont(new Font("MV Boli", Font.PLAIN, 30));
        titleLabel.setBounds(350,150,500,50);
        titleLabel.setForeground(Color.white);
  
        ImageIcon image = new ImageIcon("earth.png");
        JLabel earthLabel = new JLabel();
        earthLabel.setIcon(image);
        earthLabel.setBounds(150,0,600,600);
        
        JButton closeButton = new JButton("Close");
        closeButton.setForeground(Color.white);
        closeButton.setBounds(370,500,80,30);
        closeButton.setBackground(new Color(0x00, 0x6b, 0x23));
        closeButton.setFocusable(false);
        closeButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                if(e.getSource()== closeButton){
                   aboutus.dispose();
                   new guestHomePage();
                }
            } 
        });

        aboutus.setSize(800,600);
        aboutus.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        aboutus.setLayout(null);
        aboutus.setResizable(false);
        aboutus.setVisible(true);
        aboutus.setLocationRelativeTo(null);
        aboutus.add(titleLabel);
        aboutus.add(closeButton);
        aboutus.add(textArea);
        aboutus.add(earthLabel);
    }
}
        

