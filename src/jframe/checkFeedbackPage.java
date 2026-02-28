/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package jframe;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.*;

/**
 *
 * @author User
 */
public class checkFeedbackPage extends JFrame implements ActionListener{
    
    JMenuBar menuBar = new JMenuBar();
    JMenu homeMenu;
    JMenu logoutMenu;
    JMenuItem home;
    JMenuItem logout;
    
    JButton backButton;

    ArrayList<JPanel> panelList = new ArrayList<>();
    ArrayList<JButton> buttonList = new ArrayList<>();
    ArrayList<JLabel> feedbackLabel = new ArrayList<>();
    ArrayList<JTextField> feedbackTextField = new ArrayList<>();
    ArrayList<ArrayList <JTextField>> finalfeedbackTextField = new ArrayList<>();
    ArrayList<ArrayList <JLabel>> finalfeedbackLabel = new ArrayList<>();
    
    checkFeedbackPage(){
        
    home = new JMenuItem("Home");
    home.addActionListener(this);
    home.setFont(new Font("MV Boli",Font.PLAIN, 16));

    logout = new JMenuItem("Log Out");
    logout.addActionListener(this);
    logout.setFont(new Font("MV Boli",Font.PLAIN, 17));
    
    homeMenu= new JMenu("Home");
    homeMenu.add(home);
    homeMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));  
    
    logoutMenu = new JMenu("Log Out");
    logoutMenu.add(logout);
    logoutMenu.setFont(new Font("MV Boli",Font.PLAIN, 20));

    menuBar.setLayout(new FlowLayout());
    menuBar.add(homeMenu);
    menuBar.add(logoutMenu);
        
    JLabel titleLabel = new JLabel("Feedback Receive");
    titleLabel.setPreferredSize(new Dimension(330,50));
    titleLabel.setFont(new Font("MV Boli",Font.PLAIN, 40));
    
    JPanel framePanel = new JPanel();
    framePanel.setBounds(50,50,600,900);
    framePanel.setPreferredSize(new Dimension(600,900));
    framePanel.setLayout(new FlowLayout());

    backButton = new JButton("Back");
    backButton.setFocusable(false);
    backButton.setPreferredSize(new Dimension(80,30));
    backButton.addActionListener(this);
    backButton.setBackground(Color.white);
 
    for(int i=0; i<20; i++){
    if(feedbackPage.feedback3[i] != null || feedbackPage.feedback5[i] != null){
    JPanel feedbackPanel = new JPanel();
    panelList.add(feedbackPanel);
    
    JLabel feedbackLabel1 = new JLabel("1");
    JLabel feedbackLabel2 = new JLabel("2");
    JLabel feedbackLabel3 = new JLabel("3");
    JLabel feedbackLabel4 = new JLabel("4");
    JLabel feedbackLabel5 = new JLabel("5");
    JLabel feedbackLabel6 = new JLabel("6");
    
    feedbackLabel.add(feedbackLabel1);
    feedbackLabel.add(feedbackLabel2);
    feedbackLabel.add(feedbackLabel3);
    feedbackLabel.add(feedbackLabel4);
    feedbackLabel.add(feedbackLabel5);
    feedbackLabel.add(feedbackLabel6);
    
    finalfeedbackLabel.add(feedbackLabel);
    for(int j=0; j<feedbackLabel.size(); j++){
        finalfeedbackLabel.get(i).get(j).setBounds(20,0+j*60, 700, 30);
        panelList.get(i).add(finalfeedbackLabel.get(i).get(j)); 
        if(editFeedbackPage.type[i] == null){
            feedbackLabel.get(j).setText(editFeedbackPage.beginfeedbackquestion[j]);
        } else {
            feedbackLabel.get(j).setText(editFeedbackPage.finalfeedbackquestion[j]);
        }
    }

    JTextField textField1 = new JTextField();
    JTextField textField2 = new JTextField();
    JTextField textField3 = new JTextField();
    JTextField textField4 = new JTextField();
    JTextField textField5 = new JTextField();
    JTextField textField6 = new JTextField();
    
    feedbackTextField.add(textField1);
    feedbackTextField.add(textField2);
    feedbackTextField.add(textField3);
    feedbackTextField.add(textField4);
    feedbackTextField.add(textField5);
    feedbackTextField.add(textField6);
    
    finalfeedbackTextField.add(feedbackTextField);
    for(int j=0; j<feedbackTextField.size(); j++){
        finalfeedbackTextField.get(i).get(j).setBounds(20,30+j*60,700,30);
        finalfeedbackTextField.get(i).get(j).setEditable(false);
        panelList.get(i).add(finalfeedbackTextField.get(i).get(j));
    }
    
    if(editFeedbackPage.type[0] == null){
        feedbackTextField.get(0).setText(feedbackPage.feedback1[i]);
        feedbackTextField.get(1).setText(feedbackPage.feedback2[i]);
        feedbackTextField.get(2).setText(feedbackPage.feedback3[i]);
        feedbackTextField.get(3).setText(feedbackPage.feedback4[i]);
        feedbackTextField.get(4).setText(feedbackPage.feedback5[i]);
        feedbackTextField.get(5).setText(feedbackPage.feedback6[i]);
    }

    // Create JPanel for each feedback entry
    panelList.get(i).setLayout(null);
    panelList.get(i).setPreferredSize(new Dimension(700,400));
    panelList.get(i).repaint();
    // Add the feedbackPanel to the main frame
    framePanel.add(panelList.get(i));
    framePanel.repaint();
    feedbackLabel.clear();
    feedbackTextField.clear();
    }   
    }
 
    JScrollPane scrollPane = new JScrollPane(framePanel);
    scrollPane.setPreferredSize(new Dimension(700,400));
    
    this.setSize(800, 600);
    this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setLayout(new FlowLayout());
    this.setVisible(true);
    this.setResizable(false);
    this.setLocationRelativeTo(null);
    this.add(titleLabel);
    this.add(scrollPane);
    this.add(backButton);
    this.setJMenuBar(menuBar);
 
    for(int i=0; i<20; i++){
        if(i<panelList.size() && i<feedbackPage.feedback3.length){
        if(feedbackPage.feedback3[i] == null || feedbackPage.feedback5[i] == null){
            panelList.get(i).setVisible(false);
        } else {        
        panelList.get(i).setVisible(true);
        }
        }
    }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==backButton || e.getSource()==home){
           new HomePage();
           this.dispose();
       }
       if(e.getSource()==logout){
           new WelcomePage();
           this.dispose();
       }
    }
}

